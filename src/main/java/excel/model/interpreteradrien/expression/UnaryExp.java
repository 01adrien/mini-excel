package excel.model.interpreteradrien.expression;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.function.Function;

import excel.exceptions.EvaluationErrorException;
import excel.exceptions.SyntaxErrorException;
import excel.model.interpreteradrien.value.BooleanVal;
import excel.model.interpreteradrien.value.NumberVal;
import excel.model.interpreteradrien.value.Value;

public class UnaryExp extends ExpressionAdrien {

    private final String operator;
    private final ExpressionAdrien exp;

    public UnaryExp(String operator, ExpressionAdrien exp) {
        this.exp = exp;
        this.operator = operator.toLowerCase();
        this.checkSyntax();
    }

    private static final Map<String, Function<Value, Value>> operations = Map.of(
            "-", (v) -> new NumberVal(v.getValue(Double.class) * -1),
            "!", (v) -> new BooleanVal(!v.getValue(Boolean.class)),
            "not", (v) -> new BooleanVal(!v.getValue(Boolean.class)));

    @Override
    public Value interpret() {
        if (isError) {
            throw new EvaluationErrorException();
        }
        return operations.getOrDefault(operator, v -> {
            throw new EvaluationErrorException();
        }).apply(exp.interpret());
    }

    @Override
    public String toString() {
        return String.format("%s%s", operator, exp);
    }

    @Override
    public boolean hasCycle(String cell, HashSet<String> visited) {
        return exp.hasCycle(cell, visited);
    }

    @Override
    public ExpressionType checkSyntax() {
        if (exp.isTerminal()) {
            if ((operator.equals("-")
                    && !exp.getType().equals(ExpressionType.NUMBER))
                    || (Arrays.asList("!", "not").contains(operator)
                            && !exp.getType().equals(ExpressionType.BOOLEAN))) {
                throw new SyntaxErrorException();
            }
            return exp.getType();
        }
        return exp.checkSyntax();
    }

    @Override
    public ExpressionType getType() {
        return ExpressionType.UNARY;
    }

    @Override
    public void setError(boolean b) {
        isError = b;
        exp.setError(b);
    }

    @Override
    public boolean isTerminal() {
        return false;
    }

}
