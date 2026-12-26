package calculator;

import calculator.core.Add;
import calculator.core.Calculator;
import calculator.core.Divide;
import calculator.core.ExpressionParser;
import calculator.core.Multiply;
import calculator.core.Subtract;
import calculator.ui.CalculatorPanel;
import calculator.ui.CalculatorPresenter;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

/** Composition root: the only place that chooses the concrete classes. */
public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::openWindow);
    }

    /** Uses Java's own theme everywhere, so that the window looks the same on macOS, Windows and Linux. */
    private static void useSameThemeEverywhere() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (ReflectiveOperationException | UnsupportedLookAndFeelException e) {
            throw new IllegalStateException("Java's built-in theme is missing", e);
        }
    }

    private static void openWindow() {
        useSameThemeEverywhere();
        ExpressionParser parser = new ExpressionParser(
                List.of(new Add(), new Subtract(), new Multiply(), new Divide()));
        CalculatorPanel panel = new CalculatorPanel();
        panel.connect(new CalculatorPresenter(new Calculator(parser), panel));

        JFrame frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setContentPane(panel);
        frame.pack();
        frame.setMinimumSize(frame.getSize());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        panel.requestFocusInWindow();
    }
}
