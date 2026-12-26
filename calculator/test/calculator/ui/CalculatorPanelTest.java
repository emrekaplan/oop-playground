package calculator.ui;

import static calculator.Assert.assertEquals;
import static calculator.Assert.assertTrue;

import calculator.core.CalculatorTest;
import java.awt.Component;
import java.awt.Container;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.UIManager;
import javax.swing.plaf.BorderUIResource;

/** Uses the real buttons and key bindings. A panel needs no screen, so this also runs headless. */
public final class CalculatorPanelTest {
    private final CalculatorPanel panel = new CalculatorPanel();

    public CalculatorPanelTest() {
        panel.connect(new CalculatorPresenter(CalculatorTest.standardCalculator(), panel));
    }

    public void connectWiresEveryButton() {
        click("C", "(", "1", "+", "2", ")", "\u00D7", "3", "\u2212", "4", "\u00F7", "5", "=");
        assertEquals("8.2", display());
        click("C", "6", "7", "8", "9", "0", ".", "DEL");
        assertEquals("67890", display());
    }

    public void connectWiresTheKeyboard() {
        press("typed (", "typed 1", "typed +", "typed 2", "typed )", "typed *", "typed 3", "ENTER");
        assertEquals("9", display());
        press("typed /", "typed 2", "typed =");
        assertEquals("4.5", display());
        press("ESCAPE");
        assertEquals("0", display());
        press("typed 7", "typed .", "typed 5", "typed -", "BACK_SPACE");
        assertEquals("7.5", display());
    }

    public void showInputShowsZeroWhenEmpty() {
        panel.showInput("42");
        assertEquals("42", display());
        panel.showInput("");
        assertEquals("0", display());
    }

    public void showInputNeverHidesDigitsSilently() {
        panel.showInput("4.166666666666667");
        assertEquals("4.166666666666667", display());
        assertInputFits();
        panel.showInput("1234567890".repeat(10));
        assertTrue(display().startsWith("\u2026"), "a hidden start must be marked");
        assertTrue(display().endsWith("7890"), "the end must stay visible");
        assertInputFits();
    }

    public void connectWiresTheMemoryButtons() {
        click("8", "M+", "3", "M\u2212", "C", "MR");
        assertEquals("5", display());
        click("MC", "MR");
        assertEquals("0", display());
    }

    public void showMemoryShowsOnlyAStoredNumber() {
        JLabel memory = (JLabel) find(panel, "memory");
        panel.showMemory("5");
        assertEquals("M = 5", memory.getText());
        panel.showMemory("");
        assertEquals(" ", memory.getText());
    }

    /** Some themes, such as the one on macOS, give buttons wide borders of their own. */
    public void buttonLabelsFitWhateverTheThemeBorder() {
        Object original = UIManager.get("Button.border");
        UIManager.put("Button.border", new BorderUIResource.EmptyBorderUIResource(0, 20, 0, 20));
        try {
            assertLabelsFit(new CalculatorPanelTest().panel);
        } finally {
            UIManager.put("Button.border", original);
        }
    }

    public void showStatusShowsText() {
        panel.showStatus("1+1 =");
        assertEquals("1+1 =", status().getText());
    }

    public void showErrorUsesAnotherColor() {
        panel.showStatus("ok");
        Object statusColor = status().getForeground();
        panel.showError("Missing )");
        assertEquals("Missing )", status().getText());
        assertTrue(!statusColor.equals(status().getForeground()), "an error must stand out");
    }

    private static void assertLabelsFit(Container parent) {
        for (Component child : parent.getComponents()) {
            if (child instanceof JButton button) {
                Insets insets = button.getInsets();
                int room = button.getPreferredSize().width - insets.left - insets.right;
                int needed = button.getFontMetrics(button.getFont()).stringWidth(button.getText());
                assertTrue(needed <= room, button.getText() + " needs " + needed + " but has " + room);
            } else if (child instanceof Container container) {
                assertLabelsFit(container);
            }
        }
    }

    private void click(String... names) {
        for (String name : names) {
            ((JButton) find(panel, name)).doClick(0);
        }
    }

    private void press(String... keyStrokes) {
        for (String keyStroke : keyStrokes) {
            Object key = panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).get(KeyStroke.getKeyStroke(keyStroke));
            assertTrue(key != null, "no binding for " + keyStroke);
            panel.getActionMap().get(key).actionPerformed(
                    new ActionEvent(panel, ActionEvent.ACTION_PERFORMED, keyStroke));
        }
    }

    private void assertInputFits() {
        JTextField field = (JTextField) find(panel, "display");
        int width = field.getFontMetrics(field.getFont()).stringWidth(field.getText());
        assertTrue(width <= field.getParent().getPreferredSize().width, "text is wider than the display");
    }

    private String display() {
        return ((JTextField) find(panel, "display")).getText();
    }

    private JLabel status() {
        return (JLabel) find(panel, "status");
    }

    private static Component find(Container parent, String name) {
        for (Component child : parent.getComponents()) {
            if (name.equals(child.getName())) {
                return child;
            }
            Component match = child instanceof Container container ? find(container, name) : null;
            if (match != null) {
                return match;
            }
        }
        return null;
    }
}
