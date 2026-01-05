package excel.model.sheetscript.expression;

import excel.model.sheetscript.env.Env;
import excel.model.sheetscript.value.Value;

public class IfExp extends Expression {

    private final Expression condition;
    private final Expression consequent;
    private final Expression alternative;

    public IfExp(Expression condition, Expression consequent, Expression alternative) {
        this.condition = condition;
        this.consequent = consequent;
        this.alternative = alternative;
    }

    @Override
    public String toString() {
        return alternative != null
                ? String.format("(if %s %s %s)", condition, consequent, alternative)
                : String.format("(if %s %s)", condition, consequent);
    }

    @Override
    public Value interpret(Env env) {
        return (boolean) condition.interpret(env).get(Boolean.class)
                ? consequent.interpret(env)
                : alternative.interpret(env);
    }

}
