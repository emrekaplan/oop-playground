package calculator.core;

import java.math.BigDecimal;

/** A node in the expression tree. Every node knows how to evaluate itself. */
public interface Expression {
    BigDecimal evaluate();
}
