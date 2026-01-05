package excel.model.sheetscript.value;

public class BooleanVal extends Value {

    public BooleanVal(Boolean value) {
        this.value = value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof BooleanVal other))
            return false;
        return this.get(Boolean.class).equals(other.get(Boolean.class));
    }

}
