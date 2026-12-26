package calculator.core;

import static calculator.Assert.assertEquals;

import java.math.BigDecimal;

public final class MemoryTest {
    private final Memory memory = new Memory();

    public void valueStartsAtZero() {
        assertEquals(BigDecimal.ZERO, memory.value());
    }

    public void addAccumulates() {
        memory.add(new BigDecimal("5"));
        memory.add(new BigDecimal("3"));
        assertEquals(new BigDecimal("8"), memory.value());
    }

    public void subtractCanGoNegative() {
        memory.subtract(new BigDecimal("2.5"));
        assertEquals(new BigDecimal("-2.5"), memory.value());
    }

    public void clearResetsToZero() {
        memory.add(new BigDecimal("5"));
        memory.clear();
        assertEquals(BigDecimal.ZERO, memory.value());
    }
}
