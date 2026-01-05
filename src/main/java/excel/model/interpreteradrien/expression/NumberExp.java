package excel.model.interpreteradrien.expression;

import java.util.HashSet;

import excel.exceptions.EvaluationErrorException;
import excel.model.interpreteradrien.value.NumberVal;
import excel.model.interpreteradrien.value.Value;

public class NumberExp extends ExpressionAdrien {

    private final Double n;

    public NumberExp(Double n) {
        this.n = n;
    }

    @Override
    public Value interpret() {
        if (isError) {
            throw new EvaluationErrorException();
        }
        return new NumberVal(n);
    }

    @Override
    public String toString() {
        return n.toString();
    }

    @Override
    public boolean hasCycle(String cell, HashSet<String> visited) {
        return false;
    }

    @Override
    public ExpressionType getType() {
        return ExpressionType.NUMBER;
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