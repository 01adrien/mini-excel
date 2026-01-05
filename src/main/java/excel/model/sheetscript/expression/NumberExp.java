package excel.model.sheetscript.expression;

import excel.model.sheetscript.env.Env;
import excel.model.sheetscript.value.NumberVal;
import excel.model.sheetscript.value.Value;

public class NumberExp extends Expression {

    private final Double value;

    public NumberExp(String value) {
        this.value = Double.valueOf(value);
    }

    @Override
    public String toString() {
        return value.toString();
    }

    @Override
    public Value interpret(Env env) {
        return new NumberVal(value);
    }
}
