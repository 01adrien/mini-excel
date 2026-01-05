package excel.model.interpreteradrien.lexer;

import static excel.model.interpreteradrien.lexer.RegexGroup.*;
import static excel.model.interpreteradrien.lexer.TokenType.*;

public class ExcelLexerBuilder extends LexerBuilder {

    public ExcelLexerBuilder() {

        this
                .addRule(NUMBER, "\\d+(\\.\\d+|,\\d+)|\\d+", ONE)
                .addRule(BOOLEAN, "true|false|TRUE|FALSE", TWO)
                .addRule(OR, "OR|or", TWO)
                .addRule(AND, "AND|and", TWO)
                .addRule(NOT, "NOT|not", TWO)
                .addRule(NOT_EQ, "!=", THREE)
                .addRule(NOT, "!", THREE)
                .addRule(AND, "&&", THREE)
                .addRule(OR, "\\|\\|", THREE)
                .addRule(SUB, "-", THREE)
                .addRule(ADD, "\\+", THREE)
                .addRule(MULT, "\\*", THREE)
                .addRule(LOWER_EQ, "<=", THREE)
                .addRule(GREATER_EQ, ">=", THREE)
                .addRule(DIV, "/", THREE)
                .addRule(LOWER, "<", THREE)
                .addRule(GREATER, ">", THREE)
                .addRule(EQ_EQ, "==", THREE)
                .addRule(LEFT_PAREN, "\\(", THREE)
                .addRule(RIGHT_PAREN, "\\)", THREE)
                .addRule(STRING, "\"(.*?)\"", FOUR)
                .addRule(CELL_REF, "([A-Za-z])(\\d+)", FIVE)
                .addRule(ID, "[a-zA-Z_][a-zA-Z0-9_]+", FIVE)
                .addRule(SEPARATOR, ",|:", FIVE);
    }

    @Override
    public Lexer build() {
        return super.build();
    }
}
