package excel.model.interpreteradrien.parser;

import org.junit.jupiter.api.Test;

import excel.model.interpreteradrien.lexer.ExcelLexerBuilder;
import excel.model.interpreteradrien.lexer.Lexer;

import static org.junit.jupiter.api.Assertions.*;

public class ParserTest {
        private Parser parser = new Parser(null, null);
        Lexer lexer = new ExcelLexerBuilder().build();

        @Test
        public void testParser() {

                assertTrue((parser.parse(lexer.tokenize(
                                "100,589 + 6 * 3 + 2 / 1"))
                                .interpret()
                                .getValue(Double.class)).equals(120.589));

                assertTrue((parser.parse(lexer.tokenize(
                                "3 + 2 == 5"))
                                .interpret()
                                .getValue(Boolean.class)).equals(true));

                assertTrue((parser.parse(lexer.tokenize(
                                "8 <= 10 && 3 > 1"))
                                .interpret()
                                .getValue(Boolean.class)).equals(true));

                assertTrue((parser.parse(lexer.tokenize("""
                                3 + 5 * 2 > 10 && "hello" == "hello" """))
                                .interpret()
                                .getValue(Boolean.class)).equals(true));

                assertTrue((parser.parse(lexer.tokenize(
                                "\"hello\" + \" world\" + \" !!\" "))
                                .interpret()
                                .getValue(String.class)).equals("hello world !!"));

                assertTrue((parser.parse(lexer.tokenize(
                                "5 + 5 + -2.898"))
                                .interpret()
                                .getValue(Double.class)).equals(7.102));

                assertTrue((parser.parse(lexer.tokenize(
                                "89 == 89 && !false == !true"))
                                .interpret()
                                .getValue(Boolean.class)).equals(false));

                assertTrue((parser.parse(lexer.tokenize("""
                                (5 * (3 - 2)) == 5 && !("aaa" == "bbb")"""))
                                .interpret()
                                .getValue(Boolean.class)).equals(true));

                assertTrue((parser.parse(lexer.tokenize(
                                "((5 + 3) * 2) - (4 / (1 + 1))"))
                                .interpret()
                                .getValue(Double.class)).equals(14.0));

                assertTrue((parser.parse(lexer.tokenize("""
                                true
                                && !!false
                                || !(5.2 <= -2.3)
                                == ("Hello World" != "Test")"""))
                                .interpret()
                                .getValue(Boolean.class)).equals(true));

        }

        @Test
        public void testCompare() {
                // Comparaisons basiques
                assertTrue(parser.parse(lexer.tokenize("5 > 4")).interpret().getValue(Boolean.class).equals(true));
                assertTrue(parser.parse(lexer.tokenize("5 <= 5")).interpret().getValue(Boolean.class).equals(true));
                assertTrue(parser.parse(lexer.tokenize("5 <= 10")).interpret().getValue(Boolean.class).equals(true));
                assertTrue(parser.parse(lexer.tokenize("5 >= 5")).interpret().getValue(Boolean.class).equals(true));
                assertTrue(parser.parse(lexer.tokenize("5 < 10")).interpret().getValue(Boolean.class).equals(true));
                assertTrue(parser.parse(lexer.tokenize("5 < 2")).interpret().getValue(Boolean.class).equals(false));
                assertTrue(parser.parse(lexer.tokenize("5 <= 2")).interpret().getValue(Boolean.class).equals(false));
                assertTrue(parser.parse(lexer.tokenize("5 > 10")).interpret().getValue(Boolean.class).equals(false));
                assertTrue(parser.parse(lexer.tokenize("5 > 2")).interpret().getValue(Boolean.class).equals(true));
                assertTrue(parser.parse(lexer.tokenize("5 >= 2")).interpret().getValue(Boolean.class).equals(true));
                assertTrue(parser.parse(lexer.tokenize("5 > 5")).interpret().getValue(Boolean.class).equals(false));

                // Comparaison avec des nombres négatifs
                assertTrue(parser.parse(lexer.tokenize("-5 > -4")).interpret().getValue(Boolean.class).equals(false));
                assertTrue(parser.parse(lexer.tokenize("-5 < -4")).interpret().getValue(Boolean.class).equals(true));
                assertTrue(parser.parse(lexer.tokenize("-5 <= -5")).interpret().getValue(Boolean.class).equals(true));
                assertTrue(parser.parse(lexer.tokenize("-5 >= -6")).interpret().getValue(Boolean.class).equals(true));

                // Comparaison avec des flottants
                assertTrue(parser.parse(lexer.tokenize("5.5 > 5.4")).interpret().getValue(Boolean.class).equals(true));
                assertTrue(parser.parse(lexer.tokenize("5.5 <= 5.5")).interpret().getValue(Boolean.class).equals(true));
                assertTrue(parser.parse(lexer.tokenize("5.5 < 6")).interpret().getValue(Boolean.class).equals(true));

                // Cas d'égalité
                assertTrue(parser.parse(lexer.tokenize("5 == 5")).interpret().getValue(Boolean.class).equals(true));
                assertTrue(parser.parse(lexer.tokenize("5 != 5")).interpret().getValue(Boolean.class).equals(false));

        }
}
