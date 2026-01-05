package excel.model.sheetscript.value;

public class StringVal extends Value {

    public StringVal(String value) {
        this.value = value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof StringVal other))
            return false;
        return this.get(String.class).equals(other.get(String.class));
    }

}
