# Part B: DIP compliant

`WordProcessor` (high-level policy) and `PdfExport` (low-level detail) both depend on the
`Exporter` interface. The exporter is injected through the constructor, and `Main` is the
only place that picks the concrete class.

```
src/dip/compliant/   Exporter, PdfExport, WordProcessor, Main
test/dip/compliant/  Assert, ConsoleCapture, FakeExporter, *Test, TestRunner
```

## Run (from this folder, JDK 17+)

```
javac -d out src/dip/compliant/*.java test/dip/compliant/*.java
java -cp out dip.compliant.Main
java -cp out dip.compliant.TestRunner
```

## Why this follows DIP

- `WordProcessor` never calls `new PdfExport()`, so tests pass a `FakeExporter` and check the
  interaction in isolation, without real export output.
- A new format (for example `DocxExport implements Exporter`) needs no change to
  `WordProcessor` (also Open/Closed).
