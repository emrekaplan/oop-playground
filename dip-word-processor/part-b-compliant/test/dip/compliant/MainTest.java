package dip.compliant;

public final class MainTest {
    private MainTest() {
    }

    public static void mainRunsDemo() {
        String out = ConsoleCapture.run(() -> Main.main(new String[0]));
        Assert.assertTrue(out.contains("WordProcessor: exporting document"), "missing WordProcessor line");
        Assert.assertTrue(out.contains("Exporting to PDF:"), "missing PDF export line");
    }
}
