package excel.model.interpreteradrien.expression;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ExpressionTest {

        @Test
        public void testLongMixedOperations() {

                // 8 * 9 + (5 / 3 - 4) * (6 + 2)
                ExpressionAdrien exp1Left = new NumberExp(8.0);
                ExpressionAdrien exp1Right = new NumberExp(9.0);
                BinaryExp exp1 = new BinaryExp(exp1Left, "*", exp1Right); // 8 * 9

                ExpressionAdrien exp2Left = new NumberExp(5.0);
                ExpressionAdrien exp2Right = new NumberExp(3.0);
                BinaryExp exp2 = new BinaryExp(exp2Left, "/", exp2Right); // 5 / 3

                ExpressionAdrien exp3 = new NumberExp(4.0); // 4
                BinaryExp exp4 = new BinaryExp(exp2, "-", exp3); // (5 / 3) - 4

                ExpressionAdrien exp5Left = new NumberExp(6.0);
                ExpressionAdrien exp5Right = new NumberExp(2.0);
                BinaryExp exp5 = new BinaryExp(exp5Left, "+", exp5Right); // 6 + 2

                BinaryExp finalExp1 = new BinaryExp(exp4, "*", exp5); // (5 / 3 - 4) * (6 + 2)
                BinaryExp finalExp2 = new BinaryExp(exp1, "+", finalExp1); // 8 * 9 + ((5 / 3 - 4) * (6 + 2))
                assertEquals(72.0 + ((5.0 / 3.0 - 4.0) * (6.0 + 2.0)), finalExp2.interpret().getValue(Double.class),
                                0.01);

                // 6 == 6 || (8 > 5 && !false)
                ExpressionAdrien exp6Left = new NumberExp(6.0);
                ExpressionAdrien exp6Right = new NumberExp(6.0);
                BinaryExp exp6 = new BinaryExp(exp6Left, "==", exp6Right); // 6 == 6

                ExpressionAdrien exp7Left = new NumberExp(8.0);
                ExpressionAdrien exp7Right = new NumberExp(5.0);
                BinaryExp exp7 = new BinaryExp(exp7Left, ">", exp7Right); // 8 > 5

                ExpressionAdrien exp8 = new UnaryExp("!", new BooleanExp(false)); // !false

                BinaryExp finalExp3 = new BinaryExp(exp7, "&&", exp8); // (8 > 5 && !false)
                BinaryExp finalExp4 = new BinaryExp(exp6, "||", finalExp3); // 6 == 6 || (8 > 5 && !false)
                assertEquals(true, finalExp4.interpret().getValue(Boolean.class));

                // (3 * (4 + 5) - (7 / 2)) != 5 || !true
                ExpressionAdrien exp9Left = new NumberExp(3.0);
                ExpressionAdrien exp9Right = new BinaryExp(new NumberExp(4.0), "+", new NumberExp(5.0)); // 3 * (4 + 5)
                BinaryExp exp9 = new BinaryExp(exp9Left, "*", exp9Right); // 3 * (4 + 5)

                ExpressionAdrien exp10Left = new NumberExp(7.0);
                ExpressionAdrien exp10Right = new NumberExp(2.0);
                BinaryExp exp10 = new BinaryExp(exp10Left, "/", exp10Right); // 7 / 2

                BinaryExp exp11 = new BinaryExp(exp9, "-", exp10); // (3 * (4 + 5) - (7 / 2))

                ExpressionAdrien exp12 = new NumberExp(5.0); // 5
                BinaryExp exp12_2 = new BinaryExp(exp11, "!=", exp12); // (3 * (4 + 5) - (7 / 2)) != 5

                ExpressionAdrien exp13 = new UnaryExp("!", new BooleanExp(true)); // !true

                BinaryExp finalExp5 = new BinaryExp(exp12_2, "||", exp13); // ((3 * (4 + 5) - (7 / 2)) != 5) || !true
                assertEquals(true, finalExp5.interpret().getValue(Boolean.class));

        }

        @Test
        public void testStringOperations() {

                // !("True" == "True")
                ExpressionAdrien exp3Left = new StringExp("True");
                ExpressionAdrien exp3Right = new StringExp("True");
                BinaryExp exp3 = new BinaryExp(exp3Left, "==", exp3Right); // "True" == "True"
                UnaryExp exp3_2 = new UnaryExp("!", exp3); // !("True" == "True")
                assertEquals(false, exp3_2.interpret().getValue(Boolean.class));

                // ("apple" != "orange") && ("a" + "b" == "ab")
                ExpressionAdrien exp4Left = new StringExp("apple");
                ExpressionAdrien exp4Right = new StringExp("orange");
                BinaryExp exp4 = new BinaryExp(exp4Left, "!=", exp4Right); // "apple" != "orange"

                ExpressionAdrien exp5Left = new StringExp("a");
                ExpressionAdrien exp5Right = new StringExp("b");
                BinaryExp exp5 = new BinaryExp(exp5Left, "+", exp5Right); // "a" + "b"
                ExpressionAdrien exp5_2 = new StringExp("ab"); // Expected result for comparison
                BinaryExp exp5_3 = new BinaryExp(exp5, "==", exp5_2); // "a" + "b" == "ab"

                BinaryExp finalExp = new BinaryExp(exp4, "&&", exp5_3); // ("apple" != "orange") && ("a" + "b" == "ab")
                assertEquals(true, finalExp.interpret().getValue(Boolean.class));

        }

}
