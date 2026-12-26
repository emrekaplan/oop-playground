package calculator.ui;

import static calculator.Assert.assertEquals;

import calculator.core.CalculatorTest;

public final class CalculatorPresenterTest {
    private final FakeView view = new FakeView();
    private final CalculatorPresenter presenter =
            new CalculatorPresenter(CalculatorTest.standardCalculator(), view);

    public void typeAppends() {
        type("12+3");
        assertEquals("12+3", view.input);
    }

    public void evaluateShowsResultAndExpression() {
        type("2+3");
        presenter.evaluate();
        assertEquals("5", view.input);
        assertEquals("2+3 =", view.status);
    }

    public void evaluateKeepsInputOnError() {
        type("2/0");
        presenter.evaluate();
        assertEquals("2/0", view.input);
        assertEquals("Cannot divide by zero", view.error);
        presenter.backspace();
        type("4");
        assertEquals("", view.error);
        presenter.evaluate();
        assertEquals("0.5", view.input);
    }

    public void evaluateIgnoresEmptyInputAndRepeats() {
        presenter.evaluate();
        assertEquals("", view.error);
        type("2+3");
        presenter.evaluate();
        presenter.evaluate();
        assertEquals("2+3 =", view.status);
    }

    public void digitAfterResultStartsOver() {
        type("2+3");
        presenter.evaluate();
        type("7");
        assertEquals("7", view.input);
    }

    public void operatorAfterResultContinues() {
        type("2+3");
        presenter.evaluate();
        type("*4");
        presenter.evaluate();
        assertEquals("20", view.input);
    }

    public void backspaceRemovesLastCharacter() {
        presenter.backspace();
        assertEquals("", view.input);
        type("12");
        presenter.backspace();
        assertEquals("1", view.input);
    }

    public void backspaceAfterResultClears() {
        type("12*12");
        presenter.evaluate();
        presenter.backspace();
        assertEquals("", view.input);
    }

    public void clearResetsEverything() {
        type("2+3");
        presenter.evaluate();
        presenter.clear();
        assertEquals("", view.input);
        assertEquals("", view.status);
    }

    public void memoryAddStoresTheResult() {
        type("2+3");
        presenter.memoryAdd();
        assertEquals("5", view.input);
        assertEquals("5", view.memory);
        presenter.memoryAdd();
        assertEquals("10", view.memory);
    }

    public void memorySubtractLowersTheMemory() {
        type("4");
        presenter.memorySubtract();
        assertEquals("-4", view.memory);
    }

    public void memoryIsUnchangedByErrorsAndEmptyInput() {
        presenter.memoryAdd();
        assertEquals("", view.memory);
        store("5");
        type("1/0");
        presenter.memoryAdd();
        assertEquals("Cannot divide by zero", view.error);
        assertEquals("5", view.memory);
    }

    public void memorySurvivesClear() {
        store("5");
        presenter.clear();
        assertEquals("5", view.memory);
        presenter.memoryRecall();
        assertEquals("5", view.input);
    }

    public void memoryRecallReplacesOnlyTheLastNumber() {
        store("5");
        type("2*");
        presenter.memoryRecall();
        assertEquals("2*5", view.input);
        presenter.memoryRecall();
        assertEquals("2*5", view.input);
        presenter.clear();
        type("10-31");
        presenter.memoryRecall();
        assertEquals("10-5", view.input);
    }

    public void memoryRecallHandlesNegativeNumbers() {
        store("0-5");
        type("2-");
        presenter.memoryRecall();
        presenter.memoryRecall();
        assertEquals("2--5", view.input);
        presenter.evaluate();
        assertEquals("7", view.input);
        presenter.clear();
        presenter.memoryRecall();
        presenter.memoryRecall();
        assertEquals("-5", view.input);
    }

    public void memoryRecallAfterResultStartsOver() {
        store("5");
        type("1+1");
        presenter.evaluate();
        presenter.memoryRecall();
        assertEquals("5", view.input);
    }

    public void memoryClearEmptiesTheMemory() {
        store("5");
        presenter.memoryClear();
        assertEquals("", view.memory);
        presenter.memoryRecall();
        assertEquals("0", view.input);
    }

    /** Leaves the input empty and only this number in memory. */
    private void store(String expression) {
        presenter.clear();
        type(expression);
        presenter.memoryAdd();
        presenter.clear();
    }

    private void type(String keys) {
        for (char key : keys.toCharArray()) {
            presenter.type(key);
        }
    }
}
