package calculator.core;

import java.math.BigDecimal;

/** The number behind the memory keys. It is zero until something is stored. */
public final class Memory {
    private BigDecimal value = BigDecimal.ZERO;

    public BigDecimal value() {
        return value;
    }

    public void add(BigDecimal amount) {
        value = value.add(amount);
    }

    public void subtract(BigDecimal amount) {
        value = value.subtract(amount);
    }

    public void clear() {
        value = BigDecimal.ZERO;
    }
}
