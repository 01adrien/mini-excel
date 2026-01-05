package excel.model.interpreteradrien.value;

public class BooleanVal extends Value {

    public BooleanVal(Boolean value) {
        super(value);
        type = ValueType.BOOLEAN;
    }

}
