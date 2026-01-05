package excel.model.interpreteradrien.expression;

import static excel.model.interpreteradrien.ExceptionUtils.tryCatchOptional;

import java.util.HashSet;
import java.util.Optional;

import excel.model.interpreteradrien.value.Value;

public abstract class ExpressionAdrien {

    protected boolean isError = false;

    public abstract Value interpret();

    public abstract boolean hasCycle(String cell, HashSet<String> visited);

    public abstract ExpressionType checkSyntax();

    public abstract ExpressionType getType();

    public abstract void setError(boolean b);

    public abstract boolean isTerminal();

    public boolean hasError() {
        return isError;
    }

    public static ExpressionAdrien tryFrom(String input) {
        return parseNumberExp(input)
                .or(() -> parseBooleanExp(input))
                .orElse(new StringExp(input));
    }

    private static Optional<ExpressionAdrien> parseNumberExp(String input) {
        return tryCatchOptional(() -> new NumberExp(Double.parseDouble(input)));
    }

    private static Optional<ExpressionAdrien> parseBooleanExp(String input) {
        return "true".equalsIgnoreCase(input)
                ? Optional.of(new BooleanExp(true))
                : "false".equalsIgnoreCase(input)
                        ? Optional.of(new BooleanExp(false))
                        : Optional.empty();
    }

}
