package excel.model.sheetscript.expression;

import excel.model.sheetscript.env.Env;
import excel.model.sheetscript.value.Value;

public class VarExp extends Expression {

    private final String id;

    public VarExp(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return id;
    }

    @Override
    public Value interpret(Env env) {
        return env.lookup(id);
    }

}
