package dip.violation;

/**
 * Low-level detail: knows how to export content to PDF.
 * Work is simulated with console output.
 */
public class PdfExport {

    public void export(String content) {
        System.out.println("Exporting to PDF: " + content);
    }
}
