package excel.model.sheetscript.expression;

import excel.model.sheetscript.env.Env;
import excel.model.sheetscript.value.StringVal;
import excel.model.sheetscript.value.Value;

public class StringExp extends Expression {

    private final String value;

    public StringExp(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return value;
    }

    @Override
    public Value interpret(Env env) {
        return new StringVal(value);
    }
}
