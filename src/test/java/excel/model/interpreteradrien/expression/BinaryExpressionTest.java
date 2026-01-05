package excel.model.interpreteradrien.expression;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import excel.model.interpreteradrien.value.Value;

public class BinaryExpressionTest {

        @Test
        public void testAddition() {
                ExpressionAdrien left = new NumberExp(5.0);
                ExpressionAdrien right = new NumberExp(3.0);
                BinaryExp exp = new BinaryExp(left, "+", right);
                Value result = exp.interpret();
                assertEquals(8.0, result.getValue(Double.class));
        }

        @Test
        public void testMultiplication() {
                ExpressionAdrien left = new NumberExp(6.0);
                ExpressionAdrien right = new NumberExp(2.0);
                BinaryExp exp = new BinaryExp(left, "*", right);
                Value result = exp.interpret();
                assertEquals(12.0, result.getValue(Double.class));
        }

        @Test
        public void testSubtraction() {
                ExpressionAdrien left = new NumberExp(10.0);
                ExpressionAdrien right = new NumberExp(4.0);
                BinaryExp exp = new BinaryExp(left, "-", right);
                Value result = exp.interpret();
                assertEquals(6.0, result.getValue(Double.class));
        }

        @Test
        public void testDivision() {
                ExpressionAdrien left = new NumberExp(9.0);
                ExpressionAdrien right = new NumberExp(3.0);
                BinaryExp exp = new BinaryExp(left, "/", right);
                Value result = exp.interpret();
                assertEquals(3.0, result.getValue(Double.class));
        }

        @Test
        public void testLogicAnd() {
                ExpressionAdrien left = new BooleanExp(true);
                ExpressionAdrien right = new BooleanExp(false);
                BinaryExp exp = new BinaryExp(left, "&&", right);
                Value result = exp.interpret();
                assertFalse(result.getValue(Boolean.class));
        }

        @Test
        public void testLogicOr() {
                ExpressionAdrien left = new BooleanExp(false);
                ExpressionAdrien right = new BooleanExp(true);
                BinaryExp exp = new BinaryExp(left, "||", right);
                Value result = exp.interpret();
                assertTrue(result.getValue(Boolean.class));
        }

        @Test
        public void testLower() {
                ExpressionAdrien left = new NumberExp(3.0);
                ExpressionAdrien right = new NumberExp(5.0);
                BinaryExp exp = new BinaryExp(left, "<", right);
                Value result = exp.interpret();
                assertTrue(result.getValue(Boolean.class));
        }

        @Test
        public void testGreater() {
                ExpressionAdrien left = new NumberExp(7.0);
                ExpressionAdrien right = new NumberExp(4.0);
                BinaryExp exp = new BinaryExp(left, ">", right);
                Value result = exp.interpret();
                assertTrue(result.getValue(Boolean.class));
        }

        @Test
        public void testEqualEqual() {
                ExpressionAdrien left = new NumberExp(10.0);
                ExpressionAdrien right = new NumberExp(10.0);
                BinaryExp exp = new BinaryExp(left, "==", right);
                Value result = exp.interpret();
                assertTrue(result.getValue(Boolean.class));
        }

        @Test
        public void testNotEqual() {
                ExpressionAdrien left = new NumberExp(10.0);
                ExpressionAdrien right = new NumberExp(5.0);
                BinaryExp exp = new BinaryExp(left, "!=", right);
                Value result = exp.interpret();
                assertTrue(result.getValue(Boolean.class));
        }

        @Test
        public void testLowerEqual() {
                ExpressionAdrien left = new NumberExp(3.0);
                ExpressionAdrien right = new NumberExp(3.0);
                BinaryExp exp = new BinaryExp(left, "<=", right);
                Value result = exp.interpret();
                assertTrue(result.getValue(Boolean.class));
        }

        @Test
        public void testGreaterEqual() {
                ExpressionAdrien left = new NumberExp(7.0);
                ExpressionAdrien right = new NumberExp(6.0);
                BinaryExp exp = new BinaryExp(left, ">=", right);
                Value result = exp.interpret();
                assertTrue(result.getValue(Boolean.class));
        }

        @Test
        public void testStringConcatenation() {
                ExpressionAdrien left = new StringExp("hello ");
                ExpressionAdrien right = new StringExp("world");
                BinaryExp exp = new BinaryExp(left, "+", right);
                Value result = exp.interpret();
                assertTrue(result.getValue(String.class).equals("hello world"));
        }

}
