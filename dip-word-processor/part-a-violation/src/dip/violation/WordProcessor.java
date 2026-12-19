package dip.violation;

/**
 * High-level policy that VIOLATES the Dependency Inversion Principle.
 *
 * WordProcessor depends directly on the concrete PdfExport class and creates
 * it itself with "new". Consequences:
 * - The dependency is fixed at compile time and cannot be swapped.
 * - Tests cannot replace PdfExport with a test double.
 * - Supporting another format (e.g. DOCX) means editing this class.
 */
public class WordProcessor {

    public void exportDocument(String content) {
        System.out.println("WordProcessor: exporting document");
        PdfExport pdfExport = new PdfExport(); // hard-wired concrete dependency (the DIP violation)
        pdfExport.export(content);
    }
}
