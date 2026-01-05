package excel.model.interpreteradrien.expression.binaryoperation;

import java.util.function.BiFunction;

import excel.model.interpreteradrien.expression.syntaxcheck.Checker;
import excel.model.interpreteradrien.expression.syntaxcheck.SyntaxChecker;
import excel.model.interpreteradrien.value.BooleanVal;

public class LogicOperation {

    public static BinaryOperation apply(BiFunction<Boolean, Boolean, Boolean> op) {
        return (l, r) -> {
            Boolean a = l.getValue(Boolean.class);
            Boolean b = r.getValue(Boolean.class);
            return new BooleanVal(op.apply(a, b));
        };
    }

    public static BinaryOperation or() {
        return apply((a, b) -> a || b);
    }

    public static BinaryOperation and() {
        return apply((a, b) -> a && b);
    }

    public static SyntaxChecker checkSyntax(String op) {
        return (l, r) -> Checker.checkBoolean(l, r);

    }
}
