package calculator.core;

import java.math.BigDecimal;
import java.math.MathContext;

public final class Divide implements Operator {
    @Override
    public char symbol() {
        return '/';
    }

    @Override
    public int precedence() {
        return 2;
    }

    /** Exact when the result has a finite number of decimals, otherwise rounded to 16 significant digits. */
    @Override
    public BigDecimal apply(BigDecimal left, BigDecimal right) {
        if (right.signum() == 0) {
            throw new CalculatorException("Cannot divide by zero");
        }
        try {
            return left.divide(right);
        } catch (ArithmeticException nonTerminating) {
            return left.divide(right, MathContext.DECIMAL64);
        }
    }
}
