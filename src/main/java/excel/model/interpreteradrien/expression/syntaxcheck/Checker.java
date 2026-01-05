package excel.model.interpreteradrien.expression.syntaxcheck;

import excel.exceptions.SyntaxErrorException;
import excel.model.interpreteradrien.expression.ExpressionAdrien;
import excel.model.interpreteradrien.expression.ExpressionType;

import static excel.model.interpreteradrien.ExceptionUtils.tryCatchOptional;
import static excel.model.interpreteradrien.expression.ExpressionType.*;

import java.util.Arrays;
import java.util.Optional;

public class Checker {

    public static ExpressionType check(ExpressionAdrien left, ExpressionAdrien right, ExpressionType toCheck) {
        ExpressionType typeLeft = left.checkSyntax();
        ExpressionType typeRight = right.checkSyntax();

        if ((typeLeft == toCheck || typeLeft == CELL_REF) &&
                (typeRight == toCheck || typeRight == CELL_REF)) {
            return toCheck;
        }
        throw new SyntaxErrorException();
    }

    public static ExpressionType checkBoolean(ExpressionAdrien left, ExpressionAdrien right) {
        return check(left, right, BOOLEAN);
    }

    public static ExpressionType checkNumber(ExpressionAdrien left, ExpressionAdrien right) {
        return check(left, right, NUMBER);
    }

    public static ExpressionType checkString(ExpressionAdrien left, ExpressionAdrien right) {
        return check(left, right, STRING);
    }

    public static ExpressionType any(ExpressionAdrien left, ExpressionAdrien right, SyntaxChecker... checkers) {
        return (ExpressionType) Arrays.stream(checkers)
                .map(checker -> tryCatchOptional(() -> checker.checkSyntax(left, right)))
                .reduce(Optional.empty(), (acc, opt) -> acc.isPresent() ? acc : opt)
                .orElseThrow(SyntaxErrorException::new);
    }
}
