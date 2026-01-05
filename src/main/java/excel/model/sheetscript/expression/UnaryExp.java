package excel.model.sheetscript.expression;

import java.util.Map;
import java.util.function.Function;

import excel.model.sheetscript.env.Env;
import excel.model.sheetscript.value.BooleanVal;
import excel.model.sheetscript.value.LambdaVal;
import excel.model.sheetscript.value.NumberVal;
import excel.model.sheetscript.value.Value;

public class UnaryExp extends Expression {

    private final Expression exp;
    private final String operator;

    public UnaryExp(String operator, Expression exp) {
        this.exp = exp;
        this.operator = operator;
    }

    private static final Map<String, Function<Value, Value>> operators = Map.ofEntries(
            Map.entry("neg", v -> new NumberVal(-num(v))),
            Map.entry("not", v -> new BooleanVal(!bool(v))),
            Map.entry("is-number", v -> new BooleanVal(v instanceof NumberVal)),
            Map.entry("is-boolean", v -> new BooleanVal(v instanceof BooleanVal)),
            Map.entry("is-lambda", v -> new BooleanVal(v instanceof LambdaVal)));

    @Override
    public String toString() {
        return String.format("(%s %s)", operator, exp);
    }

    @Override
    public Value interpret(Env env) {
        return operators.getOrDefault(operator, (a) -> {
            throw new RuntimeException();
        }).apply(exp.interpret(env));
    }

}
