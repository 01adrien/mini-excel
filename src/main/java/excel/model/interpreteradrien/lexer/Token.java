package excel.model.interpreteradrien.lexer;

import static excel.model.interpreteradrien.lexer.TokenType.*;
import java.util.Arrays;

public class Token {

    private final TokenType type;
    private final String value;

    public Token(TokenType type, String value) {
        this.type = type;
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public TokenType getType() {
        return type;
    }

    public boolean isAdditive() {
        return Arrays.asList(ADD, SUB).contains(type);
    }

    public boolean isMultiplicative() {
        return Arrays.asList(MULT, DIV).contains(type);
    }

    public boolean isOr() {
        return type.equals(OR);
    }

    public boolean isAnd() {
        return type.equals(AND);
    }

    public boolean isComparison() {
        return Arrays.asList(
                LOWER, GREATER, EQ_EQ,
                GREATER_EQ, LOWER_EQ, NOT_EQ).contains(type);
    }

    public boolean isUnarySub() {
        return type.equals(SUB);
    }

    public boolean isUnaryNot() {
        return type.equals(NOT);
    }

    public boolean isUnary() {
        return Arrays.asList(NOT, SUB).contains(type);
    }

    public boolean isOpenParenthesis() {
        return type.equals(LEFT_PAREN);
    }

    public boolean isCloseParenthesis() {
        return type.equals(RIGHT_PAREN);
    }

    public boolean isFunction() {
        return type.equals(FUNCTION);
    }

    public boolean isId() {
        return type.equals(ID);
    }

    public Boolean isSeparator() {
        return type.equals(SEPARATOR);
    }

    // SHEET SCRIPT

    public boolean isBinary() {
        return Arrays.asList(
                SUB, ADD, MULT, DIV, LOWER_EQ, GREATER_EQ,
                LOWER, GREATER, OR, EQ_EQ, AND).contains(type);
    }

    public boolean isNumber() {
        return type.equals(NUMBER);
    }

    public boolean isBoolean() {
        return type.equals(BOOLEAN);
    }

    public boolean isString() {
        return type.equals(STRING);
    }

    public boolean isTerminal() {
        return isNumber() || isString() || isBoolean();
    }

    public boolean isOpenSep() {
        return Arrays.asList(LEFT_BRACKET, LEFT_PAREN).contains(type);
    }

    public boolean isCloseSep() {
        return Arrays.asList(RIGHT_BRACKET, RIGHT_PAREN).contains(type);
    }

    public boolean isIf() {
        return type.equals(IF);
    }

    @Override
    public String toString() {
        return String.format("%s %s", type, value);
    }
}
