package excel.model.interpreteradrien.value;

import java.util.Optional;

import excel.exceptions.EvaluationErrorException;

public abstract class Value {

    protected ValueType type;

    protected Object value;

    public Value(Object value) {
        this.value = value;
    }

    public <T> T getValue(Class<T> type) {
        return Optional.of(value)
                .filter(type::isInstance)
                .map(type::cast)
                .orElseThrow(EvaluationErrorException::new);
    }

    public ValueType getType() {
        return type;
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
