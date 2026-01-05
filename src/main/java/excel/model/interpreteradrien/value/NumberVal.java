package excel.model.interpreteradrien.value;

public class NumberVal extends Value {

    public NumberVal(Double value) {
        super(value);
        type = ValueType.NUMBER;
    }

    public NumberVal(int value) {
        this((double) value);
    }

    @Override
    public String toString() {
        return getValue(Double.class).toString();

    }

}
