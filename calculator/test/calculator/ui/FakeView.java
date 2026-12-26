package calculator.ui;

/** Test double: remembers what the presenter last asked it to show. */
final class FakeView implements CalculatorView {
    String input = "";
    String status = "";
    String error = "";
    String memory = "";

    @Override
    public void showInput(String input) {
        this.input = input;
    }

    @Override
    public void showStatus(String status) {
        this.status = status;
        this.error = "";
    }

    @Override
    public void showError(String message) {
        this.error = message;
    }

    @Override
    public void showMemory(String memory) {
        this.memory = memory;
    }
}
