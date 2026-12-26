package calculator.core;

/** A problem with the user's expression. The message is meant to be shown to the user. */
public class CalculatorException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public CalculatorException(String message) {
        super(message);
    }
}
