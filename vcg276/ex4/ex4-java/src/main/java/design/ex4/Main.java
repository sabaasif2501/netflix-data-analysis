package design.ex4;

import design.ex4.model.*;
import design.ex4.view.*;
import design.ex4.controller.*;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * The main application class for the JavaFX Application.
 */
public class Main extends Application {

    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;
    private static final String WINDOW_TITLE = "Software Design - Exercise 4";

    public static void main(String[] args) {
        launch(args);
    }

    /**
     * This method is called when the application starts.
     * @param stage the primary stage for this application
     */
    @Override
    public void start(Stage stage) {
        // Create model, view, and controller
        CalculatorModel calculatorModel = new CalculatorModel();
        ChartModel chartModel = new ChartModel();
        TrackerView view = new TrackerView();
        TrackerController controller = new TrackerController(view, calculatorModel, chartModel);

        // Create scene
        Scene scene = new Scene(view, WINDOW_WIDTH, WINDOW_HEIGHT);
        stage.setTitle(WINDOW_TITLE);
        stage.setScene(scene);
        stage.show();
    }
}
