package excel.model.sheetscript;

import static excel.model.interpreteradrien.lexer.RegexGroup.*;
import static excel.model.interpreteradrien.lexer.TokenType.*;

import excel.model.interpreteradrien.lexer.Lexer;
import excel.model.interpreteradrien.lexer.LexerBuilder;

public class SheetScriptLexerBuilder extends LexerBuilder {

    public SheetScriptLexerBuilder() {
        this
                .addRule(NUMBER, "\\d+(\\.\\d+|,\\d+)|\\d+", ONE)
                .addRule(BOOLEAN, "true|false", TWO)
                .addRule(STRING, "\"(.*?)\"", THREE)
                .addRule(LAMBDA, "lambda", FOUR)
                .addRule(IF, "if", FOUR)
                .addRule(LET, "let", FOUR)
                .addRule(DEFINE, "define", THREE)
                .addRule(SYMBOL, "[!$%&*/:<=>?@^_~a-zA-Z+-][!$%&*/:<=>?@^_~a-zA-Z0-9+-]*", SEVEN)
                .addRule(LEFT_PAREN, "\\(", EIGHT)
                .addRule(RIGHT_PAREN, "\\)", EIGHT)
                .addRule(LEFT_BRACKET, "\\[", EIGHT)
                .addRule(RIGHT_BRACKET, "\\]", EIGHT);

    }

    @Override
    public Lexer build() {
        return super.build();
    }
}
