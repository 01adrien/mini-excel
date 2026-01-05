package excel.model.sheetscript.expression;

import java.util.Objects;

import excel.model.sheetscript.env.Env;
import excel.model.sheetscript.value.Value;

public abstract class Expression {

    public abstract Value interpret(Env env);

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        return Objects.equals(this.toString(), obj.toString());
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.toString());
    }

    public static Double num(Value v) {
        return (Double) v.get(Double.class);
    }

    public static Boolean bool(Value v) {
        return (Boolean) v.get(Boolean.class);
    }

    public static String string(Value v) {
        return (String) v.get(String.class);
    }

}
