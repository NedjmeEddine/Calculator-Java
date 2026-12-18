# JavaFX Calculator

A simple calculator built with JavaFX, featuring a Pokédex-inspired color scheme and a calculation history panel.

## Preview

<video src="screenrecording-2026-12-18_10-43-29.mp4" controls width="600"></video>

If the video does not play above, [open it directly](screenrecording-2026-12-18_10-43-29.mp4).

## Manual

1. Run the app using the **MainApp (JavaFX)** run configuration in IntelliJ IDEA.
2. Type numbers using the **0–9** buttons.
3. Press **+**, **-**, **\*** or **/** to choose an operator.
4. Press **=** to calculate the result. Completed calculations appear in the **History** panel on the right.
5. Press **C** to clear the current input. History entries are kept.

On startup, the display shows `0`. Division by zero shows `Error` and is not added to history.

## Project Structure

```
calculator/
├── src/
│   └── calculator/
│       ├── CalcApp.java            # Application entry point and scene setup
│       ├── CalculatorModel.java    # Calculator logic and calculation history
│       ├── CalculatorView.java     # UI layout, display, keypad and history panel
│       └── style.css               # Pokédex-inspired JavaFX styles
├── calculator.iml                  # IntelliJ module configuration
└── README.md
```

## Requirements

- Java 27
- JavaFX 27.0.1.1 (configured via the JavaFX library in IntelliJ IDEA)
