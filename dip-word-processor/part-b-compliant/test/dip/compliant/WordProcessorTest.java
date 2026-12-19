package dip.compliant;

import java.util.List;

public final class WordProcessorTest {
    private WordProcessorTest() {
    }

    public static void constructorRejectsNull() {
        Assert.assertThrows(IllegalArgumentException.class, () -> new WordProcessor(null));
    }

    public static void exportDocumentDelegatesToExporter() {
        FakeExporter fake = new FakeExporter();
        WordProcessor processor = new WordProcessor(fake);

        String out = ConsoleCapture.run(() -> processor.exportDocument("report"));

        Assert.assertEquals(List.of("report"), fake.exported());
        Assert.assertEquals("WordProcessor: exporting document\n", out);
        Assert.assertTrue(!out.contains("Exporting to PDF"), "real PdfExport must not run");
    }

    public static void exportDocumentPassesEmptyContent() {
        FakeExporter fake = new FakeExporter();
        WordProcessor processor = new WordProcessor(fake);

        ConsoleCapture.run(() -> processor.exportDocument(""));

        Assert.assertEquals(List.of(""), fake.exported());
    }
}
