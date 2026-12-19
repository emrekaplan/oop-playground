package dip.violation;

/** Demo: WordProcessor exports a document using the hard-wired PdfExport. */
public class Main {

    public static void main(String[] args) {
        WordProcessor wordProcessor = new WordProcessor();
        wordProcessor.exportDocument("Hello, DIP!");
    }
}
