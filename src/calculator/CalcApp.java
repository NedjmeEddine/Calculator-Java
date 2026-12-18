package calculator;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class CalcApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(CalcApp::show);
    }

    private static void show() {
        try {
            // Flat custom button colors need a consistent cross-platform look and feel.
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
            // Fall back to the current look and feel.
        }

        CalculatorModel model = new CalculatorModel();

        // Create view and pass the button-click handler
        CalculatorView[] viewHolder = new CalculatorView[1];
        viewHolder[0] = new CalculatorView(label -> {
            String updatedText = model.pressButton(label);
            viewHolder[0].setDisplayText(updatedText);
            if (model.getLastCalculation() != null) {
                viewHolder[0].addLogEntry(model.getLastCalculation());
            }
        });

        JFrame frame = new JFrame("Swing Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(viewHolder[0]);
        frame.setSize(540, 520);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
