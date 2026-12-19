package dip.compliant;

/** Runs every test, prints PASS/FAIL and a summary. Exit code 1 on failure. */
public final class TestRunner {
    private static int passed;
    private static int failed;

    private TestRunner() {
    }

    public static void main(String[] args) {
        run("PdfExportTest.exportPrintsContent", PdfExportTest::exportPrintsContent);
        run("PdfExportTest.isAnExporter", PdfExportTest::isAnExporter);
        run("WordProcessorTest.constructorRejectsNull", WordProcessorTest::constructorRejectsNull);
        run("WordProcessorTest.exportDocumentDelegatesToExporter", WordProcessorTest::exportDocumentDelegatesToExporter);
        run("WordProcessorTest.exportDocumentPassesEmptyContent", WordProcessorTest::exportDocumentPassesEmptyContent);
        run("MainTest.mainRunsDemo", MainTest::mainRunsDemo);

        System.out.println();
        System.out.println(passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void run(String name, Runnable test) {
        try {
            test.run();
            passed++;
            System.out.println("PASS " + name);
        } catch (Throwable t) {
            failed++;
            System.out.println("FAIL " + name + ": " + t.getMessage());
        }
    }
}
