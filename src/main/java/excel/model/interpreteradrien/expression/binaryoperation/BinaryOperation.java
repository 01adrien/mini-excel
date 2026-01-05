package excel.model.interpreteradrien.expression.binaryoperation;

import excel.model.interpreteradrien.value.Value;

@FunctionalInterface
public interface BinaryOperation {
    Value apply(Value left, Value right);
}
