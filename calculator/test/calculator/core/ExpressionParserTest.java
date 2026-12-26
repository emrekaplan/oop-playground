package calculator.core;

import static calculator.Assert.assertEquals;
import static calculator.Assert.assertThrows;

import java.math.BigDecimal;
import java.util.List;

public final class ExpressionParserTest {
    private ExpressionParserTest() {
    }

    public static void constructorRejectsDuplicateSymbols() {
        assertThrows(IllegalArgumentException.class, () -> new ExpressionParser(List.of(new Add(), new Add())));
    }

    public static void parseBuildsATree() {
        Expression tree = new ExpressionParser(List.of(new Add())).parse("1 + 2");
        assertEquals("+", String.valueOf(((BinaryExpression) tree).operator().symbol()));
        assertEquals(new BigDecimal("3"), tree.evaluate());
    }

    public static void parseUsesOnlyTheGivenOperators() {
        ExpressionParser parser = new ExpressionParser(List.of(new Add()));
        assertThrows(CalculatorException.class, () -> parser.parse("1 * 2"));
    }

    /** Open/closed: a new operator works without changing the parser. */
    public static void parseAcceptsANewOperator() {
        Operator remainder = new Operator() {
            @Override
            public char symbol() {
                return '%';
            }

            @Override
            public int precedence() {
                return 2;
            }

            @Override
            public BigDecimal apply(BigDecimal left, BigDecimal right) {
                return left.remainder(right);
            }
        };
        ExpressionParser parser = new ExpressionParser(List.of(new Add(), remainder));
        assertEquals(new BigDecimal("2"), parser.parse("1 + 7 % 3").evaluate());
    }
}
