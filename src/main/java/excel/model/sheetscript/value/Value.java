package excel.model.sheetscript.value;

import java.util.Optional;

import excel.exceptions.EvaluationErrorException;

public abstract class Value {

    protected Object value;

    public <T> Object get(Class<T> type) {
        return Optional.of(value)
                .filter(type::isInstance)
                .map(type::cast)
                .orElseThrow(EvaluationErrorException::new);
    }

    @Override
    public String toString() {
        return value.toString();
    }

}
