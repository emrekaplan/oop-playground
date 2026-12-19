package dip.compliant;

/** Low-level detail: one concrete way to export. */
public class PdfExport implements Exporter {
    @Override
    public void export(String content) {
        System.out.println("Exporting to PDF: " + content);
    }
}
