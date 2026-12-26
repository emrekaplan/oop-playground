package calculator.core;

import java.math.BigDecimal;

/** A leaf of the expression tree. */
public record NumberExpression(BigDecimal value) implements Expression {
    @Override
    public BigDecimal evaluate() {
        return value;
    }
}
