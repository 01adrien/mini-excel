package excel.model.interpreteradrien.expression.binaryoperation;

import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;

import excel.exceptions.EvaluationErrorException;
import excel.model.interpreteradrien.expression.syntaxcheck.Checker;
import excel.model.interpreteradrien.expression.syntaxcheck.SyntaxChecker;
import excel.model.interpreteradrien.value.NumberVal;
import excel.model.interpreteradrien.value.StringVal;
import excel.model.interpreteradrien.value.Value;
import excel.model.interpreteradrien.value.ValueType;

public class MathOperation {

    public static BinaryOperation apply(BiFunction<Double, Double, Double> op) {
        return (l, r) -> {
            Double a = l.getValue(Double.class);
            Double b = r.getValue(Double.class);
            return new NumberVal(op.apply(a, b));
        };
    }

    public static BinaryOperation mult() {
        return apply((a, b) -> a * b);
    }

    public static BinaryOperation sub() {
        return apply((a, b) -> a - b);
    }

    public static BinaryOperation add() {
        Map<ValueType, BiFunction<Value, Value, Value>> adders = Map.of(
                ValueType.NUMBER, (l, r) -> new NumberVal(l.getValue(Double.class) + r.getValue(Double.class)),
                ValueType.STRING, (l, r) -> new StringVal(l.getValue(String.class).concat(r.getValue(String.class))));

        return (l, r) -> adders.getOrDefault(l.getType(), (left, right) -> {
            throw new EvaluationErrorException();
        }).apply(l, r);
    }

    public static BinaryOperation div() {
        return (l, r) -> Optional
                .of(r.getValue(Double.class))
                .filter(divisor -> divisor != 0)
                .map(divisor -> new NumberVal(l.getValue(Double.class) / divisor))
                .orElseThrow(EvaluationErrorException::new);
    }

    public static SyntaxChecker checkSyntax(String op) {
        return (l, r) -> {
            return switch (op) {
                case "+" -> Checker.any(l, r,
                        Checker::checkString,
                        Checker::checkNumber);
                default -> Checker.checkNumber(l, r);
            };
        };
    }

}
