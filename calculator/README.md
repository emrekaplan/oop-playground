# Calculator

A desktop calculator in plain Java (Swing). It needs JDK 17 or later and nothing else.

It supports `+ - * /`, parentheses, decimals and negative numbers, with normal precedence.

## Run

From this folder:

```
javac -d out src/calculator/*.java src/calculator/core/*.java src/calculator/ui/*.java
java -cp out calculator.Main
```

Use the buttons or the keyboard: Enter or `=` calculates, Backspace deletes one character, and Esc, Delete or `c` clears.

The memory keys are buttons only:

| Key | What it does |
|---|---|
| `M+`, `M−` | Calculates the input, then adds the result to the memory or subtracts it |
| `MR` | Inserts the stored number, replacing the number being typed |
| `MC` | Empties the memory |

The stored number is shown at the top. `C` does not change it, and it is lost when the window closes.

## Test

```
javac -d out src/calculator/*.java src/calculator/core/*.java src/calculator/ui/*.java test/calculator/*.java test/calculator/core/*.java test/calculator/ui/*.java
java -cp out calculator.TestRunner
```

The exit code is 1 if a test fails. On a machine without a screen, only the test that opens the window is skipped.

## Design

| Type | Job | OOP idea |
|---|---|---|
| `Operator`: `Add`, `Subtract`, `Multiply`, `Divide` | One class per operation | Strategy, open/closed |
| `Expression`: `NumberExpression`, `NegateExpression`, `BinaryExpression` | A tree that evaluates itself | Composite, polymorphism |
| `ExpressionParser` | Turns text into the tree, using the operators it is given | Dependency injection |
| `Calculator` | Takes text, returns the result | Encapsulation |
| `Memory` | Holds the number behind the memory keys | Encapsulation |
| `CalculatorPresenter` | Decides what each key does, without Swing code | Model-View-Presenter |
| `CalculatorView`, `CalculatorPanel` | The display interface and its Swing version | Dependency inversion |
| `Main` | Chooses the concrete classes and opens the window | Composition root |

`calculator.core` does not depend on `calculator.ui`. To add an operation, implement `Operator` and pass it to the parser in `Main`; add a button for it in `CalculatorPanel`.

## Limits

- Numbers are exact (`0.1 + 0.2` is `0.3`), except that a division with endless decimals is rounded to 16 significant digits. So `1 / 3 * 3` gives `0.9999999999999999`.
- Multiplication must be written out: `2 * (3)`, not `2(3)`.
- An expression can have at most 1000 characters.
