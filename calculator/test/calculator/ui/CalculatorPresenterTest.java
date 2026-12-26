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

    private void type(String keys) {
        for (char key : keys.toCharArray()) {
            presenter.type(key);
        }
    }
}
