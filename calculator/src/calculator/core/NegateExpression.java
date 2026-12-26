package calculator.core;

import java.math.BigDecimal;

public record NegateExpression(Expression operand) implements Expression {
    @Override
    public BigDecimal evaluate() {
        return operand.evaluate().negate();
    }
}
