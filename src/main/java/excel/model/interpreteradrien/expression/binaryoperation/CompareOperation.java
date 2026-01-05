package excel.model.interpreteradrien.expression.binaryoperation;

import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;

import excel.exceptions.SyntaxErrorException;
import excel.model.interpreteradrien.expression.ExpressionType;
import excel.model.interpreteradrien.expression.syntaxcheck.Checker;
import excel.model.interpreteradrien.expression.syntaxcheck.SyntaxChecker;
import excel.model.interpreteradrien.value.BooleanVal;
import excel.model.interpreteradrien.value.Value;
import excel.model.interpreteradrien.value.ValueType;

public class CompareOperation {

    public static BinaryOperation apply(BiFunction<Double, Double, Boolean> op) {
        return (l, r) -> {
            Double a = l.getValue(Double.class);
            Double b = r.getValue(Double.class);
            return new BooleanVal(op.apply(a, b));
        };
    }

    public static BinaryOperation greater() {
        return apply((a, b) -> a > b);
    }

    public static BinaryOperation greaterEqual() {
        return apply((a, b) -> a >= b);
    }

    public static BinaryOperation lower() {
        return apply((a, b) -> a < b);
    }

    public static BinaryOperation lowerEqual() {
        return apply((a, b) -> a <= b);
    }

    public static BinaryOperation equalEqual() {
        Map<ValueType, BiFunction<Value, Value, Value>> comparators = Map.of(
                ValueType.NUMBER, (l, r) -> new BooleanVal(l.getValue(Double.class).equals(r.getValue(Double.class))),
                ValueType.STRING, (l, r) -> new BooleanVal(l.getValue(String.class).equals(r.getValue(String.class))),
                ValueType.BOOLEAN,
                (l, r) -> new BooleanVal(l.getValue(Boolean.class).equals(r.getValue(Boolean.class))));

        return (l, r) -> comparators.getOrDefault(l.getType(), (left, right) -> {
            throw new SyntaxErrorException();
        }).apply(l, r);
    }

    public static BinaryOperation notEqual() {
        return (l, r) -> {
            Value eq = equalEqual().apply(l, r);
            return new BooleanVal(!eq.getValue(Boolean.class));
        };
    }

    public static SyntaxChecker checkSyntax(String op) {
        return (l, r) -> {
            return switch (op) {
                case "==", "!=" -> Optional
                        .of(Checker.any(l, r,
                                Checker::checkBoolean,
                                Checker::checkString,
                                Checker::checkNumber))
                        .map(t -> ExpressionType.BOOLEAN)
                        .orElseThrow(SyntaxErrorException::new);
                default -> Optional
                        .of(Checker.checkNumber(l, r))
                        .map(t -> ExpressionType.BOOLEAN)
                        .orElseThrow(SyntaxErrorException::new);
            };
        };
    }

}
