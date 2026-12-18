package calculator;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.util.Objects;

public class CalcApp extends Application {

  @Override
  public void start(Stage stage) {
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

    Scene scene = new Scene(viewHolder[0], 540, 520);
    String css = Objects.requireNonNull(
            CalcApp.class.getResource("style.css"),
            "style.css not found in calculator package"
    ).toExternalForm();
    scene.getStylesheets().add(css);

    stage.setTitle("JavaFX Calculator");
    stage.setScene(scene);
    stage.setResizable(false);
    stage.show();
  }

  public static void main(String[] args) {
    launch(args);
  }
}