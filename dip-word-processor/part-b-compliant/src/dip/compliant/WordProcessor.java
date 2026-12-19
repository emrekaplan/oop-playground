package dip.compliant;

/**
 * High-level policy. Depends only on the Exporter abstraction;
 * the concrete exporter is injected through the constructor.
 */
public class WordProcessor {
    private final Exporter exporter;

    public WordProcessor(Exporter exporter) {
        if (exporter == null) {
            throw new IllegalArgumentException("exporter must not be null");
        }
        this.exporter = exporter;
    }

    public void exportDocument(String content) {
        System.out.println("WordProcessor: exporting document");
        exporter.export(content);
    }
}
