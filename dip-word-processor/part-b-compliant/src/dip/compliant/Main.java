package dip.compliant;

/** Composition root: the only place that knows about concrete classes. */
public class Main {
    public static void main(String[] args) {
        WordProcessor processor = new WordProcessor(new PdfExport());
        processor.exportDocument("Hello, DIP!");
    }
}
