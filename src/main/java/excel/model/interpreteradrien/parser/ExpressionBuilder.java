package excel.model.interpreteradrien.parser;

import java.util.List;
import java.util.Map;
import java.util.function.Function;

import excel.exceptions.SyntaxErrorException;
import excel.model.SpreadsheetCellModel;
import excel.model.SpreadsheetModel;
import excel.model.interpreteradrien.expression.*;
import excel.model.interpreteradrien.lexer.Token;
import excel.model.interpreteradrien.lexer.TokenType;

public class ExpressionBuilder {

    private ExpressionAdrien expression;

    private SpreadsheetCellModel cell;
    private SpreadsheetModel sheet;

    public ExpressionBuilder set(ExpressionAdrien expression) {
        this.expression = expression;
        return this;
    }

    private final Map<TokenType, Function<String, ExpressionAdrien>> literals = Map.of(
            TokenType.NUMBER, s -> new NumberExp(Double.parseDouble(s.replace(",", "."))),
            TokenType.BOOLEAN, s -> new BooleanExp(Boolean.parseBoolean(s)),
            TokenType.STRING, s -> new StringExp(s.replaceAll("^\"|\"$", "")),
            TokenType.CELL_REF, s -> new CellRefExp(s, cell, sheet));

    public ExpressionBuilder terminal(Token token, SpreadsheetCellModel cell, SpreadsheetModel sheet) {
        this.cell = cell;
        this.sheet = sheet;
        Function<String, ExpressionAdrien> func = literals.getOrDefault(token.getType(), t -> {
            throw new SyntaxErrorException();
        });
        return new ExpressionBuilder().set(func.apply(token.getValue()));
    }

    public ExpressionBuilder binaryOp(String op, ExpressionAdrien right) {
        ExpressionAdrien exp = new BinaryExp(expression, op, right);
        return new ExpressionBuilder().set(exp);
    }

    public ExpressionBuilder unaryOp(String op) {
        ExpressionAdrien exp = new UnaryExp(op, expression);
        return new ExpressionBuilder().set(exp);
    }

    public ExpressionBuilder function(String name, List<ExpressionAdrien> args, SpreadsheetCellModel cell,
            SpreadsheetModel sheet) {
        ExpressionAdrien exp = new FunctionExp(name, args, cell, sheet);
        return new ExpressionBuilder().set(exp);
    }

    public ExpressionAdrien getExpression() {
        return expression;
    }
}
