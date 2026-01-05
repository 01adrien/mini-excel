package excel.model.sheetscript.env;

import excel.model.sheetscript.value.Value;

public record EnvBinding(String id, Value val) {

    @Override
    public final String toString() {
        return String.format("(%s %s)", id, val.toString());
    }
}