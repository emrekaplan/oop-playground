package calculator.core;

import java.math.BigDecimal;

public final class Add implements Operator {
    @Override
    public char symbol() {
        return '+';
    }

    @Override
    public int precedence() {
        return 1;
    }

    @Override
    public BigDecimal apply(BigDecimal left, BigDecimal right) {
        return left.add(right);
    }
}
