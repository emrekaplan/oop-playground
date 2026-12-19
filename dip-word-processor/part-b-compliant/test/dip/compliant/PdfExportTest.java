package dip.compliant;

public final class PdfExportTest {
    private PdfExportTest() {
    }

    public static void exportPrintsContent() {
        String out = ConsoleCapture.run(() -> new PdfExport().export("hello"));
        Assert.assertEquals("Exporting to PDF: hello\n", out);
    }

    public static void isAnExporter() {
        Object exporter = new PdfExport();
        Assert.assertTrue(exporter instanceof Exporter, "PdfExport should implement Exporter");
    }
}
