package excel.model.interpreteradrien.expression.function;

import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;

import excel.exceptions.EvaluationErrorException;
import excel.exceptions.SyntaxErrorException;
import excel.model.interpreteradrien.expression.ExpressionAdrien;
import excel.model.interpreteradrien.expression.binaryoperation.CompareOperation;
import excel.model.interpreteradrien.expression.binaryoperation.MathOperation;
import excel.model.interpreteradrien.value.*;
import excel.tools.ListUtils;

public class ExcelLib {

    private static ExcelFunction operation(BiFunction<Value, Value, Value> function) {
        return (args) -> args
                .stream()
                .skip(1)
                .map(ExcelLib::interpretArg)
                .reduce(ListUtils.first(args).interpret(),
                        (cur, acc) -> function.apply(cur, acc));
    }

    public static ExcelFunction sum() {
        return operation((cur, acc) -> MathOperation
                .add()
                .apply(cur, acc));
    }

    public static ExcelFunction average() {
        return (args) -> MathOperation
                .div()
                .apply(sum().call(args), new NumberVal((double) args.size()));
    }

    public static ExcelFunction max() {
        return operation((cur, acc) -> CompareOperation
                .greater()
                .apply(cur, acc)
                .getValue(Boolean.class) ? cur : acc);
    }

    public static ExcelFunction min() {
        return operation((cur, acc) -> CompareOperation
                .lower()
                .apply(cur, acc)
                .getValue(Boolean.class) ? cur : acc);
    }

    public static ExcelFunction product() {
        return operation((cur, acc) -> MathOperation
                .mult()
                .apply(cur, acc));
    }

    public static ExcelFunction unaryFunction(Function<Value, Value> function) {
        return (args) -> args
                .stream()
                .filter(arg -> args.size() == 1)
                .map(ExcelLib::interpretArg)
                .map(v -> function.apply(v))
                .findFirst()
                .orElseThrow(SyntaxErrorException::new);
    }

    public static ExcelFunction isNumber() {
        return unaryFunction(
                v -> new BooleanVal(v.getType().equals(ValueType.NUMBER)));
    }

    public static ExcelFunction abs() {
        return unaryFunction(
                v -> new NumberVal(Math.abs(v.getValue(Double.class))));
    }

    public static ExcelFunction sqrt() {
        return unaryFunction(
                v -> new NumberVal(Math.sqrt(v.getValue(Double.class))));
    }

    public static ExcelFunction len() {
        return unaryFunction(
                v -> new NumberVal(v.getValue(String.class).length()));
    }

    public static ExcelFunction upper() {
        return unaryFunction(
                v -> new StringVal(v.getValue(String.class).toUpperCase()));
    }

    public static ExcelFunction lower() {
        return unaryFunction(
                v -> new StringVal(v.getValue(String.class).toLowerCase()));
    }

    public static ExcelFunction type() {
        return unaryFunction(
                v -> new StringVal(v.getType().name()));
    }

    public static ExcelFunction cond() {
        return (args) -> {
            if (args.size() != 3) {
                throw new SyntaxErrorException();
            }

            Boolean condition = interpretArg(args.get(0)).getValue(Boolean.class);
            return condition
                    ? interpretArg(args.get(1))
                    : interpretArg(args.get(2));
        };
    }

    private static Value interpretArg(ExpressionAdrien arg) {
        return Optional
                .ofNullable(arg)
                .map(ExpressionAdrien::interpret)
                .orElseThrow(EvaluationErrorException::new);
    }
}
