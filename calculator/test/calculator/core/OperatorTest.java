package calculator.core;

import static calculator.Assert.assertEquals;
import static calculator.Assert.assertThrows;
import static calculator.Assert.assertTrue;

import java.math.BigDecimal;

public final class OperatorTest {
    private OperatorTest() {
    }

    public static void symbols() {
        assertEquals('+', new Add().symbol());
        assertEquals('-', new Subtract().symbol());
        assertEquals('*', new Multiply().symbol());
        assertEquals('/', new Divide().symbol());
    }

    public static void precedences() {
        assertEquals(new Add().precedence(), new Subtract().precedence());
        assertEquals(new Multiply().precedence(), new Divide().precedence());
        assertTrue(new Multiply().precedence() > new Add().precedence(), "* must bind tighter than +");
    }

    public static void apply() {
        assertEquals(new BigDecimal("8"), apply(new Add(), "6", "2"));
        assertEquals(new BigDecimal("4"), apply(new Subtract(), "6", "2"));
        assertEquals(new BigDecimal("12"), apply(new Multiply(), "6", "2"));
        assertEquals(new BigDecimal("3"), apply(new Divide(), "6", "2"));
    }

    public static void divideRoundsOnlyEndlessResults() {
        assertEquals(new BigDecimal("0.3333333333333333"), apply(new Divide(), "1", "3"));
        assertEquals(new BigDecimal("6172839450617283945"), apply(new Divide(), "12345678901234567890", "2"));
    }

    public static void divideRejectsZero() {
        assertThrows(CalculatorException.class, () -> apply(new Divide(), "1", "0.00"));
    }

    private static BigDecimal apply(Operator operator, String left, String right) {
        return operator.apply(new BigDecimal(left), new BigDecimal(right));
    }
}
