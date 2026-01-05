package excel.model.interpreteradrien.sheetscript;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import excel.model.interpreteradrien.lexer.Lexer;
import excel.model.sheetscript.SheetScriptLexerBuilder;
import excel.model.sheetscript.SheetScriptParser;
import excel.model.sheetscript.StdLib;
import excel.model.sheetscript.env.Env;
import excel.model.sheetscript.expression.Expression;
import excel.model.sheetscript.value.BooleanVal;
import excel.model.sheetscript.value.NumberVal;
import excel.model.sheetscript.value.StringVal;
import excel.model.sheetscript.value.Value;

public class SheetScriptTest {

    private Env env = new StdLib().load();

    private Value valueOf(String literal) {
        if (literal.equals("true") || literal.equals("false")) {
            return new BooleanVal(Boolean.parseBoolean(literal));
        }
        try {
            return new NumberVal(Double.parseDouble(literal));
        } catch (NumberFormatException e) {
            return new StringVal(literal);
        }
    }

    private Expression parseOne(String code) {
        SheetScriptParser parser = new SheetScriptParser();
        Lexer lexer = new SheetScriptLexerBuilder().build();
        return parser.run(lexer.tokenize(code)).get(0);
    }

    private List<Expression> parseMore(String code) {
        SheetScriptParser parser = new SheetScriptParser();
        Lexer lexer = new SheetScriptLexerBuilder().build();
        return parser.run(lexer.tokenize(code));
    }

    @Test
    void testAllOperators() {
        // Arithmétiques
        assertEquals(valueOf("11"), parseOne("(+ 2 (+ 3 6))").interpret(env));
        assertEquals(valueOf("1"), parseOne("(- 5 4)").interpret(env));
        assertEquals(valueOf("20"), parseOne("(* 4 5)").interpret(env));
        assertEquals(valueOf("2"), parseOne("(/ 8 4)").interpret(env));
        assertEquals(valueOf("-6"), parseOne("(neg 6 )").interpret(env));

        // Comparateurs
        assertEquals(valueOf("true"), parseOne("(< 2 3)").interpret(env));
        assertEquals(valueOf("true"), parseOne("(<= 3 3)").interpret(env));
        assertEquals(valueOf("true"), parseOne("(> 5 2)").interpret(env));
        assertEquals(valueOf("true"), parseOne("(>= 5 5)").interpret(env));
        assertEquals(valueOf("true"), parseOne("(eq 42 42)").interpret(env));

        // Logiques
        assertEquals(valueOf("true"), parseOne("(and true true)").interpret(env));
        assertEquals(valueOf("false"), parseOne("(and true false)").interpret(env));
        assertEquals(valueOf("true"), parseOne("(or true false)").interpret(env));
        assertEquals(valueOf("false"), parseOne("(or false false)").interpret(env));
        assertEquals(valueOf("false"), parseOne("(not true)").interpret(env));
    }

    @Test
    void testEquality() {
        assertEquals(valueOf("true"), parseOne("(eq 42 42)").interpret(env));
        assertEquals(valueOf("true"), parseOne("(eq true true)").interpret(env));
        assertEquals(valueOf("true"), parseOne("(eq \"hello\" \"hello\")").interpret(env));
    }

    @Test
    void testStringLiteral() {
        assertEquals(valueOf("\"hello\""), parseOne("\"hello\"").interpret(env));
    }

    // @Test
    void testLambdaApplication() {
        String src = """
                    ((lambda (x) (+ x 2)) 5)
                """;
        assertEquals(valueOf("7"), parseOne(src));
    }

    @Test
    void testDefineAndApply() {
        String def = "(define ADD2 (lambda (x) (+ x 2)))";
        String apply = "(ADD2 5)";
        parseOne(def).interpret(env);
        assertEquals(valueOf("7"), parseOne(apply).interpret(env));
    }

    @Test
    void testFactorial() {
        String def = """
                (define FACT
                  (lambda (n)
                    (if (<= n 1)
                        1
                        (* n (FACT (- n 1))))))
                        """;
        String apply = "(FACT 5)";
        parseOne(def).interpret(env);
        assertEquals(valueOf("120"), parseOne(apply).interpret(env));
    }

    @Test
    void testIfWithExpressionCondition() {
        String src = "(if (> 5 3) \"yes\" \"no\")";
        assertEquals(valueOf("\"yes\""), parseOne(src).interpret(env));
    }

    @Test
    void testLetBinding() {
        String src = """
                    (let ((x 10) (y 5))
                      (+ x y))
                """;
        assertEquals(valueOf("15"), parseOne(src).interpret(env));
    }

    @Test
    void parseMultipleDefine() {
        String defs = """
                (define SQUARE
                    (lambda (x) (* x x)))

                (define CUBE
                    (lambda (x) (* x (* x x))))
                                    """;
        String apply = "(SQUARE (CUBE 5))";

        parseMore(defs).forEach((e) -> e.interpret(env));

        assertEquals(valueOf("15625"), parseOne(apply).interpret(env));

    }

}
