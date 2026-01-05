package excel.model.sheetscript.expression;

import excel.model.sheetscript.env.Env;
import excel.model.sheetscript.value.Value;

public class DefineExp extends Expression {

    private String id;
    private Expression exp;

    public DefineExp(String id, Expression exp) {
        this.id = id;
        this.exp = exp;
    }

    public String getId() {
        return id;
    }

    @Override
    public Value interpret(Env env) {
        Value value = exp.interpret(env);
        env.define(id, value);
        return value;
    }

    @Override
    public String toString() {
        return "(define ".concat(id).concat(exp.toString()).concat(")");
    }

}
