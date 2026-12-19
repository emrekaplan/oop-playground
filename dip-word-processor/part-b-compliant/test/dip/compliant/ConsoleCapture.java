package dip.compliant;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/** Captures everything written to System.out while an action runs. */
public final class ConsoleCapture {
    private ConsoleCapture() {
    }

    public static String run(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer, true));
        try {
            action.run();
        } finally {
            System.setOut(original);
        }
        return buffer.toString().replace("\r\n", "\n");
    }
}
