package excel.model.interpreteradrien.expression.syntaxcheck;

import excel.model.interpreteradrien.expression.ExpressionAdrien;
import excel.model.interpreteradrien.expression.ExpressionType;

@FunctionalInterface
public interface SyntaxChecker {
    ExpressionType checkSyntax(ExpressionAdrien left, ExpressionAdrien right);
}
