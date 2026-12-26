package calculator.ui;

/** What the presenter needs from a display. Tests use a fake instead of a real window. */
public interface CalculatorView {
    void showInput(String input);

    /** The line above the input: the last expression, or an empty string. */
    void showStatus(String status);

    void showError(String message);

    /** The stored number, or an empty string when the memory is empty. */
    void showMemory(String memory);
}
