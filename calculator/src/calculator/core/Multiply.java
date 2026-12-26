package calculator.core;

import java.math.BigDecimal;

public final class Multiply implements Operator {
    @Override
    public char symbol() {
        return '*';
    }

    @Override
    public int precedence() {
        return 2;
    }

    @Override
    public BigDecimal apply(BigDecimal left, BigDecimal right) {
        return left.multiply(right);
    }
}
