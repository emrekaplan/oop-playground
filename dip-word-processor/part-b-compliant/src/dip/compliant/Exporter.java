package dip.compliant;

/**
 * The abstraction that both the high-level WordProcessor and the
 * low-level exporters depend on (Dependency Inversion Principle).
 */
public interface Exporter {
    void export(String content);
}
