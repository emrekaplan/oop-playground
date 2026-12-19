package dip.violation;

/** Runs every test, prints PASS/FAIL per test and a summary. Exits with 1 if any test fails. */
public final class TestRunner {

    private static int passed;
    private static int failed;

    private TestRunner() {
    }

    public static void main(String[] args) {
        run("PdfExportTest.exportPrintsContent", PdfExportTest::exportPrintsContent);
        run("WordProcessorTest.exportDocumentPrintsPdfOutput", WordProcessorTest::exportDocumentPrintsPdfOutput);
        run("MainTest.mainRunsDemo", MainTest::mainRunsDemo);

        System.out.println();
        System.out.println("Tests: " + (passed + failed) + ", passed: " + passed + ", failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void run(String name, Runnable test) {
        try {
            test.run();
            passed++;
            System.out.println("PASS " + name);
        } catch (Throwable error) {
            failed++;
            System.out.println("FAIL " + name + ": " + error.getMessage());
        }
    }
}
