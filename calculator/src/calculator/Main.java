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

/** Composition root: the only place that chooses the concrete classes. */
public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::openWindow);
    }

    private static void openWindow() {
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
