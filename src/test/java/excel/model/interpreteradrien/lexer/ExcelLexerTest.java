package excel.model.interpreteradrien.lexer;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

public class ExcelLexerTest {

    Lexer lexer = new ExcelLexerBuilder().build();

    @Test
    public void testTokenizeAddition() {
        List<Token> tokens = lexer.tokenize("+");
        assertEquals(1, tokens.size());
        assertEquals(TokenType.ADD, tokens.get(0).getType());
    }

    @Test
    public void testTokenizeSubtraction() {
        List<Token> tokens = lexer.tokenize("-");
        assertEquals(1, tokens.size());
        assertEquals(TokenType.SUB, tokens.get(0).getType());
    }

    @Test
    public void testTokenizeMultiplication() {
        List<Token> tokens = lexer.tokenize("*");
        assertEquals(1, tokens.size());
        assertEquals(TokenType.MULT, tokens.get(0).getType());
    }

    @Test
    public void testTokenizeDivision() {
        List<Token> tokens = lexer.tokenize("/");
        assertEquals(1, tokens.size());
        assertEquals(TokenType.DIV, tokens.get(0).getType());
    }

    @Test
    public void testTokenizeInteger() {
        List<Token> tokens = lexer.tokenize("123");
        assertEquals(1, tokens.size());
        assertEquals(TokenType.NUMBER, tokens.get(0).getType());
        assertEquals("123", tokens.get(0).getValue());
    }

    @Test
    public void testTokenizeFloat() {
        List<Token> tokens = lexer.tokenize("1.23 1,23");
        assertEquals(2, tokens.size());
        assertEquals(TokenType.NUMBER, tokens.get(0).getType());
        assertEquals("1.23", tokens.get(0).getValue());
        assertEquals(TokenType.NUMBER, tokens.get(1).getType());
        assertEquals("1.23", tokens.get(0).getValue());
    }

    @Test
    public void testTokenizeBoolean() {
        List<Token> tokens = lexer.tokenize("true false TRUE FALSE");
        assertEquals(4, tokens.size());
        assertEquals(TokenType.BOOLEAN, tokens.get(0).getType());
        assertEquals("true", tokens.get(0).getValue());
        assertEquals(TokenType.BOOLEAN, tokens.get(1).getType());
        assertEquals("false", tokens.get(1).getValue());
        assertEquals(TokenType.BOOLEAN, tokens.get(2).getType());
        assertEquals("TRUE", tokens.get(2).getValue());
        assertEquals(TokenType.BOOLEAN, tokens.get(3).getType());
        assertEquals("FALSE", tokens.get(3).getValue());
    }

    @Test
    public void testTokenizeCellRef() {
        List<Token> tokens = lexer.tokenize("A1 C89 F8");
        assertEquals(3, tokens.size());
        assertEquals(TokenType.CELL_REF, tokens.get(0).getType());
        assertEquals("A1", tokens.get(0).getValue());
        assertEquals(TokenType.CELL_REF, tokens.get(1).getType());
        assertEquals("C89", tokens.get(1).getValue());
        assertEquals(TokenType.CELL_REF, tokens.get(2).getType());
        assertEquals("F8", tokens.get(2).getValue());

    }

    @Test
    public void testTokenizeComparisonLower() {
        List<Token> tokens = lexer.tokenize("<");
        assertEquals(1, tokens.size());
        assertEquals(TokenType.LOWER, tokens.get(0).getType());
    }

    @Test
    public void testTokenizeComparisonGreater() {
        List<Token> tokens = lexer.tokenize(">");
        assertEquals(1, tokens.size());
        assertEquals(TokenType.GREATER, tokens.get(0).getType());
    }

    @Test
    public void testTokenizeLogicalOr() {
        List<Token> tokens = lexer.tokenize("|| or OR");
        assertEquals(3, tokens.size());
        assertEquals(TokenType.OR, tokens.get(0).getType());
        assertEquals(TokenType.OR, tokens.get(1).getType());
        assertEquals(TokenType.OR, tokens.get(2).getType());
    }

    @Test
    public void testTokenizeLogicalAnd() {
        List<Token> tokens = lexer.tokenize("&& and AND");
        assertEquals(3, tokens.size());
        assertEquals(TokenType.AND, tokens.get(0).getType());
        assertEquals(TokenType.AND, tokens.get(1).getType());
        assertEquals(TokenType.AND, tokens.get(2).getType());
    }

    @Test
    public void testTokenizeString() {
        List<Token> tokens = lexer.tokenize("\"hello\"");
        assertEquals(1, tokens.size());
        assertEquals(TokenType.STRING, tokens.get(0).getType());
        assertEquals("\"hello\"", tokens.get(0).getValue());
    }

    @Test
    public void testTokenizeGreaterEqual() {
        List<Token> tokens = lexer.tokenize(">=");
        assertEquals(1, tokens.size());
        assertEquals(TokenType.GREATER_EQ, tokens.get(0).getType());
    }

    @Test
    public void testTokenizeLowerEqual() {
        List<Token> tokens = lexer.tokenize("<=");
        assertEquals(1, tokens.size());
        assertEquals(TokenType.LOWER_EQ, tokens.get(0).getType());
    }

    @Test
    public void testTokenizeEquality() {
        List<Token> tokens = lexer.tokenize("==");
        assertEquals(1, tokens.size());
        assertEquals(TokenType.EQ_EQ, tokens.get(0).getType());
    }

    @Test
    public void testTokenizeNotEquality() {
        List<Token> tokens = lexer.tokenize("!=");
        assertEquals(1, tokens.size());
        assertEquals(TokenType.NOT_EQ, tokens.get(0).getType());
    }

    @Test
    public void testTokenizeLeftParenthesis() {
        List<Token> tokens = lexer.tokenize("(");
        assertEquals(1, tokens.size());
        assertEquals(TokenType.LEFT_PAREN, tokens.get(0).getType());
    }

    @Test
    public void testTokenizeRightParenthesis() {
        List<Token> tokens = lexer.tokenize(")");
        assertEquals(1, tokens.size());
        assertEquals(TokenType.RIGHT_PAREN, tokens.get(0).getType());
    }

    @Test
    public void testTokenizeMultipleTokens() {
        List<Token> tokens = lexer.tokenize("1 + 2 * 3 > 5");
        assertEquals(7, tokens.size());
        assertEquals(TokenType.NUMBER, tokens.get(0).getType());
        assertEquals(TokenType.ADD, tokens.get(1).getType());
        assertEquals(TokenType.NUMBER, tokens.get(2).getType());
        assertEquals(TokenType.MULT, tokens.get(3).getType());
        assertEquals(TokenType.NUMBER, tokens.get(4).getType());
    }

    @Test
    public void testTokenizeComplexComparisonAndLogicalOperators() {
        List<Token> tokens = lexer.tokenize("10 >= 5 && 7 == 7");
        assertEquals(7, tokens.size());
        assertEquals(TokenType.NUMBER, tokens.get(0).getType());
        assertEquals(TokenType.GREATER_EQ, tokens.get(1).getType());
        assertEquals(TokenType.NUMBER, tokens.get(2).getType());
        assertEquals(TokenType.AND, tokens.get(3).getType());
        assertEquals(TokenType.NUMBER, tokens.get(4).getType());
        assertEquals(TokenType.EQ_EQ, tokens.get(5).getType());
        assertEquals(TokenType.NUMBER, tokens.get(6).getType());
    }

    @Test
    public void testTokenizeStringWithoutSpace() {
        String input = "123+456-789*truefalse!()";
        List<Token> tokens = lexer.tokenize(input);
        assertEquals(11, tokens.size());
        assertEquals(TokenType.NUMBER, tokens.get(0).getType());
        assertEquals("123", tokens.get(0).getValue());
        assertEquals(TokenType.ADD, tokens.get(1).getType());
        assertEquals("+", tokens.get(1).getValue());
        assertEquals(TokenType.NUMBER, tokens.get(2).getType());
        assertEquals("456", tokens.get(2).getValue());
        assertEquals(TokenType.SUB, tokens.get(3).getType());
        assertEquals("-", tokens.get(3).getValue());
        assertEquals(TokenType.NUMBER, tokens.get(4).getType());
        assertEquals("789", tokens.get(4).getValue());
        assertEquals(TokenType.MULT, tokens.get(5).getType());
        assertEquals("*", tokens.get(5).getValue());
        assertEquals(TokenType.BOOLEAN, tokens.get(6).getType());
        assertEquals("true", tokens.get(6).getValue());
        assertEquals(TokenType.BOOLEAN, tokens.get(7).getType());
        assertEquals("false", tokens.get(7).getValue());
        assertEquals(TokenType.NOT, tokens.get(8).getType());
        assertEquals("!", tokens.get(8).getValue());
        assertEquals(TokenType.LEFT_PAREN, tokens.get(9).getType());
        assertEquals("(", tokens.get(9).getValue());
        assertEquals(TokenType.RIGHT_PAREN, tokens.get(10).getType());
        assertEquals(")", tokens.get(10).getValue());
    }

}
