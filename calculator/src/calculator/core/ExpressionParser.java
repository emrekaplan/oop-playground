package calculator.core;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Turns text into an expression tree, using only the operators it is given.
 * A leading minus is always read as negation.
 */
public final class ExpressionParser {
    /** Keeps the recursion depth bounded, so that no input can overflow the stack. */
    static final int MAX_LENGTH = 1000;

    private final Map<Character, Operator> operators = new HashMap<>();

    public ExpressionParser(Collection<? extends Operator> operators) {
        for (Operator operator : operators) {
            if (this.operators.put(operator.symbol(), operator) != null) {
                throw new IllegalArgumentException("duplicate operator: " + operator.symbol());
            }
        }
    }

    public Expression parse(String text) {
        if (text.isBlank()) {
            throw new CalculatorException("Enter an expression");
        }
        if (text.length() > MAX_LENGTH) {
            throw new CalculatorException("Expression is too long");
        }
        return new Reader(text).readAll();
    }

    /** Holds the position within one text, so that the parser itself stays stateless. */
    private final class Reader {
        private static final char END = '\0';

        private final String text;
        private int position;

        Reader(String text) {
            this.text = text;
        }

        Expression readAll() {
            Expression expression = readBinary(Integer.MIN_VALUE);
            if (peek() != END) {
                throw unexpected();
            }
            return expression;
        }

        /** Precedence climbing: reads operators that bind at least as tightly as minPrecedence. */
        private Expression readBinary(int minPrecedence) {
            Expression left = readOperand();
            Operator operator = operators.get(peek());
            while (operator != null && operator.precedence() >= minPrecedence) {
                position++;
                Expression right = readBinary(operator.precedence() + 1);
                left = new BinaryExpression(left, operator, right);
                operator = operators.get(peek());
            }
            return left;
        }

        private Expression readOperand() {
            char next = peek();
            if (next == '-') {
                position++;
                return new NegateExpression(readOperand());
            }
            if (next == '(') {
                position++;
                Expression inner = readBinary(Integer.MIN_VALUE);
                if (peek() == END) {
                    throw new CalculatorException("Missing )");
                }
                if (peek() != ')') {
                    throw unexpected();
                }
                position++;
                return inner;
            }
            if (isNumberPart(next)) {
                return readNumber();
            }
            throw unexpected();
        }

        private Expression readNumber() {
            int start = position;
            while (position < text.length() && isNumberPart(text.charAt(position))) {
                position++;
            }
            String number = text.substring(start, position);
            try {
                return new NumberExpression(new BigDecimal(number));
            } catch (NumberFormatException e) {
                throw new CalculatorException("Invalid number: " + number);
            }
        }

        private boolean isNumberPart(char c) {
            return (c >= '0' && c <= '9') || c == '.';
        }

        /** Skips spaces and returns the next character without consuming it. */
        private char peek() {
            while (position < text.length() && Character.isWhitespace(text.charAt(position))) {
                position++;
            }
            return position < text.length() ? text.charAt(position) : END;
        }

        private CalculatorException unexpected() {
            char next = peek();
            return new CalculatorException(next == END ? "Expression is incomplete" : "Unexpected " + next);
        }
    }
}
