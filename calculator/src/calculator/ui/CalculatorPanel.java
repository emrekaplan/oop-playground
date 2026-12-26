package calculator.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;

/** The Swing display and buttons. It forwards every key press to the presenter. */
public final class CalculatorPanel extends JPanel implements CalculatorView {
    private static final long serialVersionUID = 1L;

    private static final Color BACKGROUND = new Color(0x20242B);
    private static final Color DIGIT_KEY = new Color(0x3A404B);
    private static final Color FUNCTION_KEY = new Color(0x2C313A);
    private static final Color EQUALS_KEY = new Color(0x2563EB);
    private static final Color TEXT = Color.WHITE;
    private static final Color STATUS_TEXT = new Color(0xAEB6C2);
    private static final Color ERROR_TEXT = new Color(0xFF9B9B);

    private static final int SCREEN_WIDTH = 296;
    private static final int MAX_FONT_SIZE = 34;
    private static final int MIN_FONT_SIZE = 16;

    private final JLabel status = new JLabel(" ", SwingConstants.RIGHT);
    private final JLabel memory = new JLabel(" ");
    private final JTextField display = new JTextField();
    private final JPanel keys = new JPanel(new GridLayout(6, 4, 8, 8));
    private String shownInput = "0";

    public CalculatorPanel() {
        super(new BorderLayout(0, 16));
        setBackground(BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        // The panel holds the focus, so that typing always reaches its key bindings.
        setFocusable(true);
        add(createScreen(), BorderLayout.NORTH);
        keys.setOpaque(false);
        add(keys, BorderLayout.CENTER);
    }

    /** Adds the buttons and keyboard shortcuts. Call once, before showing the panel. */
    public void connect(CalculatorPresenter presenter) {
        addKey("MC", FUNCTION_KEY, presenter::memoryClear);
        addKey("MR", FUNCTION_KEY, presenter::memoryRecall);
        addKey("M+", FUNCTION_KEY, presenter::memoryAdd);
        addKey("M\u2212", FUNCTION_KEY, presenter::memorySubtract);

        addKey("C", FUNCTION_KEY, presenter::clear, "ESCAPE", "DELETE", "typed c", "typed C");
        addCharacterKey("(", '(', FUNCTION_KEY, presenter);
        addCharacterKey(")", ')', FUNCTION_KEY, presenter);
        addKey("DEL", FUNCTION_KEY, presenter::backspace, "BACK_SPACE");

        addDigitKeys("789", presenter);
        addCharacterKey("\u00F7", '/', FUNCTION_KEY, presenter);
        addDigitKeys("456", presenter);
        addCharacterKey("\u00D7", '*', FUNCTION_KEY, presenter);
        addDigitKeys("123", presenter);
        addCharacterKey("\u2212", '-', FUNCTION_KEY, presenter);

        addDigitKeys("0.", presenter);
        addKey("=", EQUALS_KEY, presenter::evaluate, "ENTER", "typed =");
        addCharacterKey("+", '+', FUNCTION_KEY, presenter);
    }

    @Override
    public void showInput(String input) {
        shownInput = input.isEmpty() ? "0" : input;
        fitInput();
    }

    @Override
    public void showStatus(String text) {
        setStatus(text, STATUS_TEXT);
    }

    @Override
    public void showError(String message) {
        setStatus(message, ERROR_TEXT);
    }

    @Override
    public void showMemory(String value) {
        memory.setText(value.isEmpty() ? " " : "M = " + value);
    }

    /** Shrinks the font for long input. If that is not enough, an ellipsis marks the hidden start. */
    private void fitInput() {
        int width = display.getWidth() > 0 ? display.getWidth() : SCREEN_WIDTH;
        int size = MAX_FONT_SIZE;
        while (size > MIN_FONT_SIZE && !fits(shownInput, size, width)) {
            size--;
        }
        String text = shownInput;
        for (int start = 1; !fits(text, size, width) && start < shownInput.length(); start++) {
            text = "\u2026" + shownInput.substring(start);
        }
        display.setFont(displayFont(size));
        display.setText(text);
    }

    private boolean fits(String text, int fontSize, int width) {
        // Leaves room for the caret, which the text field reserves even when it is hidden.
        return display.getFontMetrics(displayFont(fontSize)).stringWidth(text) <= width - 4;
    }

    private static Font displayFont(int size) {
        return new Font(Font.SANS_SERIF, Font.PLAIN, size);
    }

    private void setStatus(String text, Color color) {
        status.setForeground(color);
        // A blank keeps the label's height, so that the layout does not jump.
        status.setText(text.isEmpty() ? " " : text);
    }

    private JPanel createScreen() {
        memory.setName("memory");
        memory.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        memory.setForeground(STATUS_TEXT);

        status.setName("status");
        status.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
        status.setForeground(STATUS_TEXT);

        display.setName("display");
        display.setText("0");
        display.setEditable(false);
        display.setFocusable(false);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setFont(displayFont(MAX_FONT_SIZE));
        display.setForeground(TEXT);
        display.setBackground(BACKGROUND);
        display.setBorder(null);
        display.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent event) {
                fitInput();
            }
        });

        JPanel labels = new JPanel(new GridLayout(2, 1));
        labels.setOpaque(false);
        labels.add(memory);
        labels.add(status);

        JPanel screen = new JPanel(new BorderLayout(0, 4));
        screen.setOpaque(false);
        // A fixed width stops long text from widening the window.
        screen.setPreferredSize(new Dimension(SCREEN_WIDTH, 92));
        screen.add(labels, BorderLayout.NORTH);
        screen.add(display, BorderLayout.CENTER);
        return screen;
    }

    private void addDigitKeys(String characters, CalculatorPresenter presenter) {
        for (char character : characters.toCharArray()) {
            addCharacterKey(String.valueOf(character), character, DIGIT_KEY, presenter);
        }
    }

    private void addCharacterKey(String label, char character, Color color, CalculatorPresenter presenter) {
        addKey(label, color, () -> presenter.type(character), "typed " + character);
    }

    private void addKey(String label, Color color, Runnable action, String... keyStrokes) {
        JButton button = new JButton(label);
        button.setName(label);
        button.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 20));
        button.setForeground(TEXT);
        button.setBackground(color);
        // No border at all: a theme's own border can leave too little room and cut the label to "...".
        button.setBorder(null);
        button.setFocusable(false);
        button.setPreferredSize(new Dimension(68, 52));
        button.addActionListener(event -> action.run());
        keys.add(button);

        getActionMap().put(label, new AbstractAction() {
            private static final long serialVersionUID = 1L;

            @Override
            public void actionPerformed(ActionEvent event) {
                action.run();
            }
        });
        for (String keyStroke : keyStrokes) {
            getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(keyStroke), label);
        }
    }
}
