package calculator;

import calculator.core.CalculatorTest;
import calculator.core.ExpressionParserTest;
import calculator.core.ExpressionTest;
import calculator.core.MemoryTest;
import calculator.core.OperatorTest;
import calculator.ui.CalculatorPanelTest;
import calculator.ui.CalculatorPresenterTest;
import java.awt.GraphicsEnvironment;
import java.lang.reflect.InvocationTargetException;
import javax.swing.SwingUtilities;

/** Runs every test, prints PASS/FAIL and a summary. Exit code 1 on failure. */
public final class TestRunner {
    private static int passed;
    private static int failed;

    private TestRunner() {
    }

    public static void main(String[] args) {
        run("OperatorTest.symbols", OperatorTest::symbols);
        run("OperatorTest.precedences", OperatorTest::precedences);
        run("OperatorTest.apply", OperatorTest::apply);
        run("OperatorTest.divideRoundsOnlyEndlessResults", OperatorTest::divideRoundsOnlyEndlessResults);
        run("OperatorTest.divideRejectsZero", OperatorTest::divideRejectsZero);
        run("ExpressionTest.numberEvaluatesToItself", ExpressionTest::numberEvaluatesToItself);
        run("ExpressionTest.negateFlipsTheSign", ExpressionTest::negateFlipsTheSign);
        run("ExpressionTest.binaryAppliesOperatorInOrder", ExpressionTest::binaryAppliesOperatorInOrder);
        run("ExpressionParserTest.constructorRejectsDuplicateSymbols", ExpressionParserTest::constructorRejectsDuplicateSymbols);
        run("ExpressionParserTest.parseBuildsATree", ExpressionParserTest::parseBuildsATree);
        run("ExpressionParserTest.parseUsesOnlyTheGivenOperators", ExpressionParserTest::parseUsesOnlyTheGivenOperators);
        run("ExpressionParserTest.parseAcceptsANewOperator", ExpressionParserTest::parseAcceptsANewOperator);
        run("CalculatorTest.followsPrecedence", CalculatorTest::followsPrecedence);
        run("CalculatorTest.groupsFromTheLeft", CalculatorTest::groupsFromTheLeft);
        run("CalculatorTest.handlesNegativeNumbers", CalculatorTest::handlesNegativeNumbers);
        run("CalculatorTest.handlesDecimalsExactly", CalculatorTest::handlesDecimalsExactly);
        run("CalculatorTest.formatsPlainNumbers", CalculatorTest::formatsPlainNumbers);
        run("CalculatorTest.formatDropsTrailingZeros", CalculatorTest::formatDropsTrailingZeros);
        run("CalculatorTest.reportsClearErrors", CalculatorTest::reportsClearErrors);
        run("CalculatorTest.limitsLengthInsteadOfOverflowing", CalculatorTest::limitsLengthInsteadOfOverflowing);
        run("MemoryTest.valueStartsAtZero", () -> new MemoryTest().valueStartsAtZero());
        run("MemoryTest.addAccumulates", () -> new MemoryTest().addAccumulates());
        run("MemoryTest.subtractCanGoNegative", () -> new MemoryTest().subtractCanGoNegative());
        run("MemoryTest.clearResetsToZero", () -> new MemoryTest().clearResetsToZero());
        run("CalculatorPresenterTest.typeAppends", () -> new CalculatorPresenterTest().typeAppends());
        run("CalculatorPresenterTest.evaluateShowsResultAndExpression", () -> new CalculatorPresenterTest().evaluateShowsResultAndExpression());
        run("CalculatorPresenterTest.evaluateKeepsInputOnError", () -> new CalculatorPresenterTest().evaluateKeepsInputOnError());
        run("CalculatorPresenterTest.evaluateIgnoresEmptyInputAndRepeats", () -> new CalculatorPresenterTest().evaluateIgnoresEmptyInputAndRepeats());
        run("CalculatorPresenterTest.digitAfterResultStartsOver", () -> new CalculatorPresenterTest().digitAfterResultStartsOver());
        run("CalculatorPresenterTest.operatorAfterResultContinues", () -> new CalculatorPresenterTest().operatorAfterResultContinues());
        run("CalculatorPresenterTest.backspaceRemovesLastCharacter", () -> new CalculatorPresenterTest().backspaceRemovesLastCharacter());
        run("CalculatorPresenterTest.backspaceAfterResultClears", () -> new CalculatorPresenterTest().backspaceAfterResultClears());
        run("CalculatorPresenterTest.clearResetsEverything", () -> new CalculatorPresenterTest().clearResetsEverything());
        run("CalculatorPresenterTest.memoryAddStoresTheResult", () -> new CalculatorPresenterTest().memoryAddStoresTheResult());
        run("CalculatorPresenterTest.memorySubtractLowersTheMemory", () -> new CalculatorPresenterTest().memorySubtractLowersTheMemory());
        run("CalculatorPresenterTest.memoryIsUnchangedByErrorsAndEmptyInput", () -> new CalculatorPresenterTest().memoryIsUnchangedByErrorsAndEmptyInput());
        run("CalculatorPresenterTest.memorySurvivesClear", () -> new CalculatorPresenterTest().memorySurvivesClear());
        run("CalculatorPresenterTest.memoryRecallReplacesOnlyTheLastNumber", () -> new CalculatorPresenterTest().memoryRecallReplacesOnlyTheLastNumber());
        run("CalculatorPresenterTest.memoryRecallHandlesNegativeNumbers", () -> new CalculatorPresenterTest().memoryRecallHandlesNegativeNumbers());
        run("CalculatorPresenterTest.memoryRecallAfterResultStartsOver", () -> new CalculatorPresenterTest().memoryRecallAfterResultStartsOver());
        run("CalculatorPresenterTest.memoryClearEmptiesTheMemory", () -> new CalculatorPresenterTest().memoryClearEmptiesTheMemory());
        run("CalculatorPanelTest.connectWiresEveryButton", () -> new CalculatorPanelTest().connectWiresEveryButton());
        run("CalculatorPanelTest.connectWiresTheKeyboard", () -> new CalculatorPanelTest().connectWiresTheKeyboard());
        run("CalculatorPanelTest.showInputShowsZeroWhenEmpty", () -> new CalculatorPanelTest().showInputShowsZeroWhenEmpty());
        run("CalculatorPanelTest.showInputNeverHidesDigitsSilently", () -> new CalculatorPanelTest().showInputNeverHidesDigitsSilently());
        run("CalculatorPanelTest.connectWiresTheMemoryButtons", () -> new CalculatorPanelTest().connectWiresTheMemoryButtons());
        run("CalculatorPanelTest.showMemoryShowsOnlyAStoredNumber", () -> new CalculatorPanelTest().showMemoryShowsOnlyAStoredNumber());
        run("CalculatorPanelTest.buttonLabelsFitWhateverTheThemeBorder", () -> new CalculatorPanelTest().buttonLabelsFitWhateverTheThemeBorder());
        run("CalculatorPanelTest.showStatusShowsText", () -> new CalculatorPanelTest().showStatusShowsText());
        run("CalculatorPanelTest.showErrorUsesAnotherColor", () -> new CalculatorPanelTest().showErrorUsesAnotherColor());
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("SKIP MainTest: needs a screen");
        } else {
            run("MainTest.openWindow", MainTest::openWindow);
            run("MainTest.windowIsOpen", MainTest::windowIsOpen);
        }

        System.out.println();
        System.out.println(passed + " passed, " + failed + " failed");
        System.exit(failed > 0 ? 1 : 0);
    }

    /** Swing components must only be used on the Swing thread, so every test runs there. */
    private static void run(String name, Runnable test) {
        try {
            SwingUtilities.invokeAndWait(test);
            passed++;
            System.out.println("PASS " + name);
        } catch (InvocationTargetException e) {
            failed++;
            System.out.println("FAIL " + name + ": " + e.getCause());
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        }
    }
}
