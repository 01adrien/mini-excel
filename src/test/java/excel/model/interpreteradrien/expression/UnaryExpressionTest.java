package excel.model.interpreteradrien.expression;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import excel.exceptions.EvaluationErrorException;
import excel.model.interpreteradrien.value.Value;

public class UnaryExpressionTest {

        @Test
        public void testNegation() {
                ExpressionAdrien exp = new NumberExp(5.0);
                UnaryExp unaryExp = new UnaryExp("-", exp);
                Value result = unaryExp.interpret();
                assertEquals(-5.0, result.getValue(Double.class));
        }

        @Test
        public void testLogicalNotTrue() {
                ExpressionAdrien exp = new BooleanExp(true);
                UnaryExp unaryExp = new UnaryExp("!", exp);
                Value result = unaryExp.interpret();
                assertFalse(result.getValue(Boolean.class));
        }

        @Test
        public void testLogicalNotFalse() {
                ExpressionAdrien exp = new BooleanExp(false);
                UnaryExp unaryExp = new UnaryExp("!", exp);
                Value result = unaryExp.interpret();
                assertTrue(result.getValue(Boolean.class));
        }

        @Test
        public void testMultipleApplication() {

                UnaryExp exp1 = new UnaryExp("!",
                                new UnaryExp("!",
                                                new UnaryExp("!", new BooleanExp(true))));

                assertFalse(exp1.interpret().getValue(Boolean.class));

                UnaryExp exp2 = new UnaryExp("-",
                                new UnaryExp("-",
                                                new UnaryExp("-", new NumberExp(5.0))));

                assertEquals(exp2.interpret().getValue(Double.class), -5.0);
        }

        @Test
        public void testUnsupportedOperator() {
                ExpressionAdrien exp = new NumberExp(10.0);
                UnaryExp unaryExp = new UnaryExp("unsupported", exp);
                assertThrows(EvaluationErrorException.class, () -> unaryExp.interpret());
        }

}
