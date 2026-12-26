package calculator.core;

import static calculator.Assert.assertEquals;

import java.math.BigDecimal;

public final class ExpressionTest {
    private static final Expression TWO = new NumberExpression(new BigDecimal("2"));
    private static final Expression FIVE = new NumberExpression(new BigDecimal("5"));

    private ExpressionTest() {
    }

    public static void numberEvaluatesToItself() {
        assertEquals(new BigDecimal("2"), TWO.evaluate());
    }

    public static void negateFlipsTheSign() {
        assertEquals(new BigDecimal("-2"), new NegateExpression(TWO).evaluate());
    }

    public static void binaryAppliesOperatorInOrder() {
        assertEquals(new BigDecimal("3"), new BinaryExpression(FIVE, new Subtract(), TWO).evaluate());
    }
}
