package excel.model.interpreteradrien.expression;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

import excel.exceptions.EvaluationErrorException;
import excel.exceptions.SyntaxErrorException;
import excel.model.interpreteradrien.expression.binaryoperation.*;
import excel.model.interpreteradrien.expression.syntaxcheck.SyntaxChecker;
import excel.model.interpreteradrien.value.Value;

public class BinaryExp extends ExpressionAdrien {

    private final ExpressionAdrien left, right;
    private final String operator;
    private ExpressionType checked;

    public BinaryExp(ExpressionAdrien left, String operator, ExpressionAdrien right) {
        this.left = left;
        this.right = right;
        this.operator = operator.toLowerCase();
        this.checkSyntax();
    }

    private static final Map<String, BinaryOperation> operations = new HashMap<>() {
        {
            put("+", MathOperation.add());
            put("*", MathOperation.mult());
            put("-", MathOperation.sub());
            put("/", MathOperation.div());
            put("<", CompareOperation.lower());
            put(">", CompareOperation.greater());
            put("<=", CompareOperation.lowerEqual());
            put(">=", CompareOperation.greaterEqual());
            put("==", CompareOperation.equalEqual());
            put("!=", CompareOperation.notEqual());
            put("&&", LogicOperation.and());
            put("||", LogicOperation.or());
            put("and", LogicOperation.and());
            put("or", LogicOperation.or());
        }
    };

    private static final Map<String, SyntaxChecker> checkers = new HashMap<>() {
        {
            put("+", MathOperation.checkSyntax("+"));
            put("*", MathOperation.checkSyntax("*"));
            put("-", MathOperation.checkSyntax("-"));
            put("/", MathOperation.checkSyntax("/"));
            put("<", CompareOperation.checkSyntax("<"));
            put(">", CompareOperation.checkSyntax(">"));
            put("<=", CompareOperation.checkSyntax("<="));
            put(">=", CompareOperation.checkSyntax(">="));
            put("==", CompareOperation.checkSyntax("=="));
            put("!=", CompareOperation.checkSyntax("!="));
            put("&&", LogicOperation.checkSyntax("&&"));
            put("||", LogicOperation.checkSyntax("||"));
            put("and", LogicOperation.checkSyntax("and"));
            put("or", LogicOperation.checkSyntax("or"));
        }
    };

    @Override
    public Value interpret() {
        if (isError) {
            throw new EvaluationErrorException();
        }
        return operations.getOrDefault(operator, (a, b) -> {
            throw new EvaluationErrorException();
        }).apply(left.interpret(), right.interpret());
    }

    @Override
    public String toString() {
        return String.format("%s %s %s", left.toString(), operator, right.toString());
    }

    @Override
    public boolean hasCycle(String cell, HashSet<String> visited) {
        return left.hasCycle(cell, visited) || right.hasCycle(cell, visited);
    }

    @Override
    public ExpressionType checkSyntax() {
        if (checked == null) {
            checked = checkers.getOrDefault(operator, (l, r) -> {
                throw new SyntaxErrorException();
            }).checkSyntax(left, right);
        }
        return checked;
    }

    @Override
    public void setError(boolean b) {
        isError = b;
        left.setError(b);
        right.setError(b);
    }

    @Override
    public ExpressionType getType() {
        return ExpressionType.BINARY;
    }

    @Override
    public boolean isTerminal() {
        return false;
    }
}
