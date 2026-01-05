package excel.model.sheetscript.expression;

import excel.model.sheetscript.value.*;

import java.util.Map;
import java.util.function.BiFunction;

import excel.model.sheetscript.env.Env;

public class BinaryExp extends Expression {

    private final Expression left;
    private final Expression right;
    private final String operator;

    public BinaryExp(String operator, Expression left, Expression right) {
        this.left = left;
        this.right = right;
        this.operator = operator;
    }

    private static final Map<String, BiFunction<Value, Value, Value>> operators = Map.ofEntries(
            Map.entry("+", (v1, v2) -> new NumberVal(num(v1) + num(v2))),
            Map.entry("-", (v1, v2) -> new NumberVal(num(v1) - num(v2))),
            Map.entry("*", (v1, v2) -> new NumberVal(num(v1) * num(v2))),
            Map.entry("/", (v1, v2) -> new NumberVal(num(v1) / num(v2))),
            Map.entry("<", (v1, v2) -> new BooleanVal(num(v1) < num(v2))),
            Map.entry("<=", (v1, v2) -> new BooleanVal(num(v1) <= num(v2))),
            Map.entry(">", (v1, v2) -> new BooleanVal(num(v1) > num(v2))),
            Map.entry("mod", (v1, v2) -> new NumberVal(num(v1) % num(v2))),
            Map.entry(">=", (v1, v2) -> new BooleanVal(num(v1) >= num(v2))),
            Map.entry("eq", (v1, v2) -> new BooleanVal(v1.get(Object.class).equals(v2.get(Object.class)))),
            Map.entry("and", (v1, v2) -> new BooleanVal(bool(v1) && bool(v2))),
            Map.entry("or", (v1, v2) -> new BooleanVal(bool(v1) || bool(v2))));

    @Override
    public String toString() {
        return String.format("(%s %s %s)", operator, left, right);
    }

    @Override
    public Value interpret(Env env) {
        return operators.getOrDefault(operator, (a, b) -> {
            throw new RuntimeException();
        }).apply(left.interpret(env), right.interpret(env));
    }

}
