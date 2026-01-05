package excel.model.interpreteradrien.expression;

import java.util.HashSet;

import excel.exceptions.EvaluationErrorException;
import excel.model.interpreteradrien.value.StringVal;
import excel.model.interpreteradrien.value.Value;

public class StringExp extends ExpressionAdrien {

    private final String s;

    public StringExp(String s) {
        this.s = s;
    }

    @Override
    public Value interpret() {
        if (isError) {
            throw new EvaluationErrorException();
        }
        return new StringVal(s);
    }

    @Override
    public String toString() {
        return s;
    }

    @Override
    public boolean hasCycle(String cell, HashSet<String> visited) {
        return false;
    }

    @Override
    public ExpressionType getType() {
        return ExpressionType.STRING;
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
