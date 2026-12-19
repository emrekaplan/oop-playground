package dip.violation;

public final class PdfExportTest {

    private PdfExportTest() {
    }

    public static void exportPrintsContent() {
        String output = ConsoleCapture.run(() -> new PdfExport().export("hello"));

        Assert.assertEquals("Exporting to PDF: hello\n", output);
    }
}
