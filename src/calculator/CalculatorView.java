package calculator;

import java.util.function.Consumer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.VBox;

public class CalculatorView extends VBox {
    private final TextField display;
    private final ListView<String> log;

    public CalculatorView(Consumer<String> onButtonClick) {
        super(12);
        setPadding(new Insets(16));
        getStyleClass().add("calc-root");

        // Display
        display = new TextField("0");
        display.setEditable(false);
        display.setFocusTraversable(false); // Hides focus ring/caret
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setPrefHeight(96);
        display.setMinHeight(96);
        display.getStyleClass().add("display");

        // Button Grid
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        // Make all 4 columns and 4 rows equal size
        for (int i = 0; i < 4; i++) {
            ColumnConstraints colConst = new ColumnConstraints();
            colConst.setPercentWidth(25);
            grid.getColumnConstraints().add(colConst);

            RowConstraints rowConst = new RowConstraints();
            rowConst.setPercentHeight(25);
            grid.getRowConstraints().add(rowConst);
        }

        String[][] buttons = {
                {"7", "8", "9", "/"},
                {"4", "5", "6", "*"},
                {"1", "2", "3", "-"},
                {"C", "0", "=", "+"}
        };

        for (int row = 0; row < buttons.length; row++) {
            for (int col = 0; col < buttons[row].length; col++) {
                String label = buttons[row][col];
                Button btn = new Button(label);
                btn.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
                GridPane.setHgrow(btn, Priority.ALWAYS);
                GridPane.setVgrow(btn, Priority.ALWAYS);

                btn.getStyleClass().add("calc-btn");
                switch (label) {
                    case "+", "-", "*", "/" -> btn.getStyleClass().add("operator");
                    case "=" -> btn.getStyleClass().add("equals");
                    case "C" -> btn.getStyleClass().add("clear");
                    default -> btn.getStyleClass().add("digit");
                }

                btn.setOnAction(e -> onButtonClick.accept(label));
                grid.add(btn, col, row);
            }
        }

        log = new ListView<>();
        log.getStyleClass().add("log-list");
        log.setFocusTraversable(false);
        log.setPlaceholder(new Label("No calculations yet"));

        Label logTitle = new Label("History");
        logTitle.getStyleClass().add("log-title");

        VBox logPanel = new VBox(8, logTitle, log);
        VBox.setVgrow(log, Priority.ALWAYS);
        logPanel.setPrefWidth(180);

        HBox body = new HBox(12, grid, logPanel);
        HBox.setHgrow(grid, Priority.ALWAYS);
        VBox.setVgrow(body, Priority.ALWAYS);

        getChildren().addAll(display, body);
    }

    public void setDisplayText(String text) {
        display.setText(text);
    }

    public void addLogEntry(String entry) {
        log.getItems().add(entry);
        log.scrollTo(log.getItems().size() - 1);
    }
}