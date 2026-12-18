package calculator;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Insets;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.ButtonModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.plaf.basic.BasicButtonUI;

public class CalculatorView extends JPanel {
    private static final Color NAVY = new Color(0x1b1f3b);
    private static final Color CREAM = new Color(0xfffbe6);
    private static final Color YELLOW = new Color(0xffcb05);
    private static final Color RED = new Color(0xe3350d);
    private static final Color BLUE = new Color(0x2a75bb);

    private final JTextField display;
    private final DefaultListModel<String> logModel = new DefaultListModel<>();
    private final JList<String> log;

    public CalculatorView(Consumer<String> onButtonClick) {
        super(new BorderLayout(0, 12));
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        setBackground(NAVY);

        // Display
        display = new JTextField("0");
        display.setEditable(false);
        display.setFocusable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setPreferredSize(new Dimension(0, 96));
        display.setMargin(new Insets(18, 20, 18, 20));
        display.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 42));
        display.setBackground(CREAM);
        display.setForeground(NAVY);
        display.setBorder(BorderFactory.createLineBorder(RED, 3));

        // Button Grid
        JPanel grid = new JPanel(new GridLayout(4, 4, 10, 10));
        grid.setOpaque(false);

        String[][] buttons = {
                {"7", "8", "9", "/"},
                {"4", "5", "6", "*"},
                {"1", "2", "3", "-"},
                {"C", "0", "=", "+"}
        };

        for (String[] row : buttons) {
            for (String label : row) {
                JButton btn = new JButton(label);
                switch (label) {
                    case "+", "-", "*", "/" -> styleButton(btn,
                            RED, new Color(0x9e1c05),
                            new Color(0xff4d2e), new Color(0xb3260a), Color.WHITE);
                    case "=" -> styleButton(btn,
                            BLUE, new Color(0x164a78),
                            new Color(0x3f8fdb), new Color(0x1d5890), Color.WHITE);
                    case "C" -> styleButton(btn,
                            new Color(0x4a4e69), new Color(0x2e3047),
                            new Color(0x5d6286), new Color(0x353850), Color.WHITE);
                    default -> styleButton(btn,
                            YELLOW, new Color(0xc79a00),
                            new Color(0xffd633), new Color(0xd9a900), NAVY);
                }
                btn.addActionListener(e -> onButtonClick.accept(label));
                grid.add(btn);
            }
        }

        log = new JList<>(logModel) {
            @Override
            public void paint(Graphics g) {
                super.paint(g);
                if (logModel.isEmpty()) {
                    g.setColor(new Color(0x7a7f9a));
                    g.setFont(getFont());
                    g.drawString("No calculations yet", 12, 24);
                }
            }
        };
        log.setBackground(CREAM);
        log.setForeground(NAVY);
        log.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        log.setFocusable(false);
        log.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
        log.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel cell = (JLabel) super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);
                cell.setBorder(BorderFactory.createEmptyBorder(4, 6, 4, 6));
                cell.setBackground(isSelected ? new Color(0xfff3b0) : CREAM);
                cell.setForeground(NAVY);
                return cell;
            }
        });

        JScrollPane logScroll = new JScrollPane(log);
        logScroll.setBorder(BorderFactory.createLineBorder(BLUE, 2));
        logScroll.getViewport().setBackground(CREAM);

        JLabel logTitle = new JLabel("History");
        logTitle.setForeground(YELLOW);
        logTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));

        JPanel logPanel = new JPanel(new BorderLayout(0, 8));
        logPanel.setOpaque(false);
        logPanel.setPreferredSize(new Dimension(180, 0));
        logPanel.add(logTitle, BorderLayout.NORTH);
        logPanel.add(logScroll, BorderLayout.CENTER);

        JPanel body = new JPanel(new BorderLayout(12, 0));
        body.setOpaque(false);
        body.add(grid, BorderLayout.CENTER);
        body.add(logPanel, BorderLayout.EAST);

        add(display, BorderLayout.NORTH);
        add(body, BorderLayout.CENTER);
    }

    private static void styleButton(JButton btn, Color fill, Color border,
                                    Color hover, Color pressed, Color text) {
        btn.setUI(new BasicButtonUI());
        btn.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
        btn.setBackground(fill);
        btn.setForeground(text);
        btn.setBorder(BorderFactory.createLineBorder(border, 2));
        btn.setFocusPainted(false);
        btn.setRolloverEnabled(true);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.addChangeListener(e -> {
            ButtonModel model = btn.getModel();
            btn.setBackground(model.isPressed() ? pressed : model.isRollover() ? hover : fill);
        });
    }

    public void setDisplayText(String text) {
        display.setText(text);
    }

    public void addLogEntry(String entry) {
        logModel.addElement(entry);
        log.ensureIndexIsVisible(logModel.size() - 1);
    }
}
