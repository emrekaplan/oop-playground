# DIP word processor

Dependency Inversion Principle: high-level modules should not depend on low-level
modules; both should depend on abstractions.

| Part | Folder | Shows |
|---|---|---|
| A | [part-a-violation](part-a-violation/) | `WordProcessor` hard-wires `new PdfExport()` (violates DIP) |
| B | [part-b-compliant](part-b-compliant/) | `WordProcessor` depends on an `Exporter` interface (follows DIP) |

Plain Java, no dependencies, no build tools. See each part's README for how to run it.
