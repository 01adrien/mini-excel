package excel.model.sheetscript.value;

public class NumberVal extends Value {

    public NumberVal(Double value) {
        this.value = value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof NumberVal other))
            return false;
        return this.get(Double.class).equals(other.get(Double.class));
    }

}
