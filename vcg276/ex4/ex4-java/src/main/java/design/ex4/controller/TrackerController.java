package design.ex4.controller;

import design.ex4.model.CalculatorModel;
import design.ex4.model.ChartModel;
import design.ex4.view.TrackerView;
import design.data.DataCollection;
import javafx.scene.Scene;

/**
 * Controller class that connects the view (TrackerView) with the models
 * (CalculatorModel and ChartModel).
 */
public class TrackerController {

    private final TrackerView view;
    private final CalculatorModel calcModel;
    private final ChartModel chartModel;

    public TrackerController(TrackerView view, CalculatorModel calcModel, ChartModel chartModel) {
        this.view = view;
        this.calcModel = calcModel;
        this.chartModel = chartModel;

        initializeEventHandlers();
    }

    private void initializeEventHandlers() {
        // chart updates
        view.getTimeComboBox().setOnAction(e -> updateChart());
        view.getStepSelection().setOnAction(e -> updateChart());
        view.getCalorySelection().setOnAction(e -> updateChart());

        // calculator
        view.getCalculateButton().setOnAction(e -> calculateResult());

        // quit
        view.getQuitButton().setOnAction(e -> quitApp());
    }

    private void quitApp() {
        Scene scene = view.getQuitButton().getScene();
        if (scene != null) {
            scene.getWindow().hide();
        } else {
            System.out.println("Error: Quit button not in a scene");
        }
    }

    private void updateChart() {
        String timeline = view.getTimeComboBox().getValue();
        boolean stepsSelected = view.getStepSelection().isSelected();
        boolean caloriesSelected = view.getCalorySelection().isSelected();

        DataCollection data = chartModel.getData(timeline, stepsSelected, caloriesSelected);
        view.updateChartDisplay(data);
    }

    private void calculateResult() {
        String num1Text = view.getFirstNumberInput().getText();
        String num2Text = view.getSecondNumberInput().getText();
        String operation = view.getOperationComboBox().getValue();

        String resultText;
        try {
            double n1 = Double.parseDouble(num1Text);
            double n2 = Double.parseDouble(num2Text);

            if (operation == null) {
                resultText = "No operator";
            } else {
                double result = calcModel.calculate(n1, n2, operation);
                resultText = Double.isNaN(result) ? "NaN" : String.valueOf(result);
            }
        } catch (NumberFormatException e) {
            resultText = "Invalid number";
        }

        view.setResultText(resultText);
    }
}
