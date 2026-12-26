package calculator.core;

import static calculator.Assert.assertEquals;

import java.math.BigDecimal;
import java.util.List;

public final class CalculatorTest {
    private CalculatorTest() {
    }

    public static Calculator standardCalculator() {
        return new Calculator(new ExpressionParser(
                List.of(new Add(), new Subtract(), new Multiply(), new Divide())));
    }

    public static void followsPrecedence() {
        assertResult("11", "2 + 3 * (4 - 1)");
        assertResult("20", "(2 + 3) * 4");
    }

    public static void groupsFromTheLeft() {
        assertResult("5", "10 - 3 - 2");
        assertResult("2", "16 / 4 / 2");
        assertResult("6", "12 / 4 * 2");
    }

    public static void handlesNegativeNumbers() {
        assertResult("-6", "2 * -3");
        assertResult("5", "2 - -3");
        assertResult("-5", "-(2 + 3)");
        assertResult("1", "-2 + 3");
    }

    public static void handlesDecimalsExactly() {
        assertResult("0.3", "0.1 + 0.2");
        assertResult("1", ".5 + .5");
    }

    public static void formatsPlainNumbers() {
        assertResult("1000", "10 * 100");
        assertResult("0", "0.00 * 5");
        assertResult("2.5", "2.50");
    }

    public static void formatDropsTrailingZeros() {
        assertEquals("100", Calculator.format(new BigDecimal("1E+2")));
        assertEquals("-2.5", Calculator.format(new BigDecimal("-2.50")));
    }

    public static void reportsClearErrors() {
        assertError("Cannot divide by zero", "1 / (2 - 2)");
        assertError("Expression is incomplete", "2 +");
        assertError("Missing )", "(2 + 3");
        assertError("Unexpected )", "2 + 3)");
        assertError("Unexpected *", "* 2");
        assertError("Unexpected 3", "2 3");
        assertError("Unexpected a", "2 + a");
        assertError("Unexpected )", "()");
        assertError("Invalid number: 1.2.3", "1.2.3");
        assertError("Invalid number: .", ".");
        assertError("Enter an expression", "  ");
    }

    public static void limitsLengthInsteadOfOverflowing() {
        assertError("Missing )", "(".repeat(999) + "1");
        assertError("Expression is too long", "(".repeat(100_000) + "1");
    }

    private static void assertResult(String expected, String expression) {
        assertEquals(expected, standardCalculator().calculate(expression));
    }

    private static void assertError(String expectedMessage, String expression) {
        try {
            standardCalculator().calculate(expression);
        } catch (CalculatorException e) {
            assertEquals(expectedMessage, e.getMessage());
            return;
        }
        throw new AssertionError("expected an error for: " + expression);
    }
}
