package dip.violation;

public final class WordProcessorTest {

    private WordProcessorTest() {
    }

    /**
     * Only console output can be checked: WordProcessor creates the real
     * PdfExport itself, so it cannot be replaced with a test double.
     * This is really an integration test of WordProcessor + PdfExport.
     */
    public static void exportDocumentPrintsPdfOutput() {
        String output = ConsoleCapture.run(() -> new WordProcessor().exportDocument("report"));

        Assert.assertEquals(
                "WordProcessor: exporting document\n"
                        + "Exporting to PDF: report\n",
                output);
    }
}
