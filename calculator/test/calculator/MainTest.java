package calculator;

import static calculator.Assert.assertEquals;

import java.awt.Frame;
import java.util.Arrays;
import java.util.List;
import javax.swing.UIManager;

public final class MainTest {
    private MainTest() {
    }

    /** Runs on the Swing thread, where main() only queues the window. */
    public static void openWindow() {
        Main.main(new String[0]);
    }

    public static void windowIsOpen() {
        List<Frame> open = Arrays.stream(Frame.getFrames()).filter(Frame::isVisible).toList();
        open.forEach(Frame::dispose);
        assertEquals(List.of("Calculator"), open.stream().map(Frame::getTitle).toList());
        assertEquals(UIManager.getCrossPlatformLookAndFeelClassName(), UIManager.getLookAndFeel().getClass().getName());
    }
}
