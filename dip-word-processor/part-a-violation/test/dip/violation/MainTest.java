package dip.violation;

public final class MainTest {

    private MainTest() {
    }

    public static void mainRunsDemo() {
        String output = ConsoleCapture.run(() -> Main.main(new String[0]));

        Assert.assertTrue(output.contains("Exporting to PDF:"),
                "demo output should contain 'Exporting to PDF:' but was: " + output);
    }
}
