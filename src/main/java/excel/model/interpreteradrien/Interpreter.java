package excel.model.interpreteradrien;

import java.util.List;

import excel.model.SpreadsheetCellModel;
import excel.model.SpreadsheetModel;
import excel.model.interpreteradrien.expression.ExpressionAdrien;
import excel.model.interpreteradrien.lexer.ExcelLexerBuilder;
import excel.model.interpreteradrien.lexer.Lexer;
import excel.model.interpreteradrien.lexer.Token;
import excel.model.interpreteradrien.parser.Parser;

public class Interpreter {

    private final Lexer lexer;
    private final Parser parser;

    public Interpreter(SpreadsheetModel sheet, SpreadsheetCellModel cell) {
        lexer = new ExcelLexerBuilder().build();
        parser = new Parser(sheet, cell);
    }

    public ExpressionAdrien makeExp(String input) {
        List<Token> tokens = lexer.tokenize(input);
        ExpressionAdrien exp = parser.parse(tokens);
        return exp;
    }

}
