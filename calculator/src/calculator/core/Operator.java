package calculator.core;

import java.math.BigDecimal;

/** Strategy for one binary operation. New operations are added by implementing this interface. */
public interface Operator {
    char symbol();

    /** Operators with a higher precedence are applied first. */
    int precedence();

    BigDecimal apply(BigDecimal left, BigDecimal right);
}
