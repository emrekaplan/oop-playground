package calculator.core;

import java.math.BigDecimal;

/** Evaluates text and formats the result. It knows nothing about the user interface. */
public final class Calculator {
    private final ExpressionParser parser;

    public Calculator(ExpressionParser parser) {
        this.parser = parser;
    }

    /** Throws CalculatorException when the expression is invalid or cannot be calculated. */
    public String calculate(String expression) {
        BigDecimal result = parser.parse(expression).evaluate();
        return result.stripTrailingZeros().toPlainString();
    }
}
