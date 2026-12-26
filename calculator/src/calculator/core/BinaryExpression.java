package calculator.core;

import java.math.BigDecimal;

/** Combines two sub-expressions with an operator. It does not know which operator it holds. */
public record BinaryExpression(Expression left, Operator operator, Expression right) implements Expression {
    @Override
    public BigDecimal evaluate() {
        return operator.apply(left.evaluate(), right.evaluate());
    }
}
