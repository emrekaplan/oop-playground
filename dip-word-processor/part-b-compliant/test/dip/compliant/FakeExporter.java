package dip.compliant;

import java.util.ArrayList;
import java.util.List;

/** Test double: records every export call and prints nothing. */
public class FakeExporter implements Exporter {
    private final List<String> exported = new ArrayList<>();

    @Override
    public void export(String content) {
        exported.add(content);
    }

    public List<String> exported() {
        return exported;
    }
}
