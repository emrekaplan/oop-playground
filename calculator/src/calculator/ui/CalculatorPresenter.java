package calculator.ui;

import calculator.core.Calculator;
import calculator.core.CalculatorException;

/** Decides what each key press does. Contains no Swing code. */
public final class CalculatorPresenter {
    private final Calculator calculator;
    private final CalculatorView view;
    private String input = "";
    private boolean showingResult;

    public CalculatorPresenter(Calculator calculator, CalculatorView view) {
        this.calculator = calculator;
        this.view = view;
    }

    /** After a result, a new number starts over while an operator continues from the result. */
    public void type(char key) {
        boolean startsNewExpression = Character.isDigit(key) || key == '.' || key == '(';
        String previous = showingResult && startsNewExpression ? "" : input;
        update(previous + key);
    }

    public void backspace() {
        boolean nothingToKeep = showingResult || input.isEmpty();
        update(nothingToKeep ? "" : input.substring(0, input.length() - 1));
    }

    public void clear() {
        update("");
    }

    /** On an error the input is kept, so that the user can correct it. */
    public void evaluate() {
        if (input.isEmpty() || showingResult) {
            return;
        }
        try {
            String result = calculator.calculate(input);
            view.showStatus(input + " =");
            input = result;
            showingResult = true;
            view.showInput(input);
        } catch (CalculatorException e) {
            view.showError(e.getMessage());
        }
    }

    private void update(String newInput) {
        input = newInput;
        showingResult = false;
        view.showStatus("");
        view.showInput(input);
    }
}
