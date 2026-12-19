# Part A: DIP violation

`WordProcessor` (high-level policy) creates `PdfExport` (low-level detail) itself with `new`.

```
WordProcessor ──new──▶ PdfExport
```

Why this violates the Dependency Inversion Principle:
- The high-level class depends on a concrete low-level class, not on an abstraction.
- The dependency is fixed at compile time. Tests cannot swap in a fake, so
  `WordProcessorTest` can only check console output of the real `PdfExport`.
- Adding another format (e.g. DOCX) means editing `WordProcessor`.

## Run (from this folder, JDK 17+)

```
javac -d out src/dip/violation/*.java test/dip/violation/*.java
java -cp out dip.violation.Main
java -cp out dip.violation.TestRunner
```

Expected demo output:

```
WordProcessor: exporting document
Exporting to PDF: Hello, DIP!
```
