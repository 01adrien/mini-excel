package excel.model.interpreteradrien.expression;

import java.util.HashSet;

import excel.exceptions.EvaluationErrorException;
import excel.model.interpreteradrien.value.BooleanVal;
import excel.model.interpreteradrien.value.Value;

public class BooleanExp extends ExpressionAdrien {

    private final boolean b;

    public BooleanExp(boolean b) {
        this.b = b;
    }

    @Override
    public Value interpret() {
        if (isError) {
            throw new EvaluationErrorException();
        }
        return new BooleanVal(b);
    }

    @Override
    public String toString() {
        return Boolean.toString(b);
    }

    @Override
    public boolean hasCycle(String cell, HashSet<String> visited) {
        return false;
    }

    @Override
    public ExpressionType getType() {
        return ExpressionType.BOOLEAN;
    }

    @Override
    public ExpressionType checkSyntax() {
        return getType();
    }

    @Override
    public void setError(boolean b) {
        isError = b;
    }

    @Override
    public boolean isTerminal() {
        return true;
    }

}
