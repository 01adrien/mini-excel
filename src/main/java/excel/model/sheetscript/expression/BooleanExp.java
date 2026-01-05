package excel.model.sheetscript.expression;

import excel.model.sheetscript.env.Env;
import excel.model.sheetscript.value.BooleanVal;
import excel.model.sheetscript.value.Value;

public class BooleanExp extends Expression {

    private final boolean value;

    public BooleanExp(String value) {

        this.value = parseBoolean(value);
    }

    public static boolean parseBoolean(String str) {
        return switch (str) {
            case "true" -> true;
            case "false" -> false;
            default -> throw new RuntimeException("Invalid boolean string: " + str);
        };
    }

    @Override
    public String toString() {
        return Boolean.toString(value);
    }

    @Override
    public Value interpret(Env env) {
        return new BooleanVal(value);
    }

}
