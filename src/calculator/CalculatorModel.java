package calculator;

public class CalculatorModel {
    private double firstOperand = 0;
    private String operator = "";
    private boolean startNewNumber = true;
    private String currentText = "0";
    private String lastCalculation;

    public String pressButton(String input) {
        lastCalculation = null;
        if (input.matches("[0-9]")) {
            if (startNewNumber || currentText.equals("0")) {
                currentText = input;
                startNewNumber = false;
            } else {
                currentText += input;
            }
            return currentText;
        }

        switch (input) {
            case "C" -> {
                currentText = "0";
                firstOperand = 0;
                operator = "";
                startNewNumber = true;
            }
            case "+", "-", "*", "/" -> {
                firstOperand = Double.parseDouble(currentText);
                operator = input;
                startNewNumber = true;
            }
            case "=" -> {
                if (!operator.isEmpty()) {
                    double secondOperand = Double.parseDouble(currentText);
                    String result = calculate(firstOperand, secondOperand, operator);
                    if (!result.equals("Error")) {
                        lastCalculation = format(firstOperand) + " " + operator + " "
                                + format(secondOperand) + " = " + result;
                    }
                    currentText = result;
                    operator = "";
                    startNewNumber = true;
                }
            }
        }
        return currentText;
    }

    public String getLastCalculation() {
        return lastCalculation;
    }

    private String calculate(double a, double b, String op) {
        double result;
        switch (op) {
            case "+" -> result = a + b;
            case "-" -> result = a - b;
            case "*" -> result = a * b;
            case "/" -> {
                if (b == 0) return "Error";
                result = a / b;
            }
            default -> { return currentText; }
        }
        return format(result);
    }

    private String format(double value) {
        return (value == (long) value)
                ? String.valueOf((long) value)
                : String.valueOf(value);
    }
}
