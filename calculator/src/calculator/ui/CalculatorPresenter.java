package calculator.ui;

import calculator.core.Calculator;
import calculator.core.CalculatorException;
import calculator.core.Memory;
import java.math.BigDecimal;
import java.util.regex.Pattern;

/** Decides what each key press does. Contains no Swing code. */
public final class CalculatorPresenter {
    /** The number being typed, with its sign. A minus after a number or ")" is a subtraction, not a sign. */
    private static final Pattern LAST_NUMBER = Pattern.compile("((?<![0-9.)])-)?[0-9.]+$");

    private final Calculator calculator;
    private final CalculatorView view;
    private final Memory memory = new Memory();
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
        finishCalculation();
    }

    /** M+: calculates the input and adds the result to the memory. */
    public void memoryAdd() {
        if (finishCalculation()) {
            memory.add(new BigDecimal(input));
            showMemory();
        }
    }

    /** M-: calculates the input and subtracts the result from the memory. */
    public void memorySubtract() {
        if (finishCalculation()) {
            memory.subtract(new BigDecimal(input));
            showMemory();
        }
    }

    /** MR: inserts the stored number, replacing the number being typed. */
    public void memoryRecall() {
        String kept = showingResult ? "" : LAST_NUMBER.matcher(input).replaceFirst("");
        update(kept + Calculator.format(memory.value()));
    }

    /** MC */
    public void memoryClear() {
        memory.clear();
        showMemory();
    }

    private void showMemory() {
        boolean empty = memory.value().signum() == 0;
        view.showMemory(empty ? "" : Calculator.format(memory.value()));
    }

    /** Returns true when the input is a finished result. */
    private boolean finishCalculation() {
        if (input.isEmpty() || showingResult) {
            return showingResult;
        }
        try {
            String result = calculator.calculate(input);
            view.showStatus(input + " =");
            input = result;
            showingResult = true;
            view.showInput(input);
            return true;
        } catch (CalculatorException e) {
            view.showError(e.getMessage());
            return false;
        }
    }

    private void update(String newInput) {
        input = newInput;
        showingResult = false;
        view.showStatus("");
        view.showInput(input);
    }
}
