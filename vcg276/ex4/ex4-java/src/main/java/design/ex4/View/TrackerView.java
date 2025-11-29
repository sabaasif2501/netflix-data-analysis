package design.ex4.view;

import design.data.DataCollection;
import design.data.DataSeries;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.Axis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

/**
 * The View class for the MVC application.
 * Responsible only for building and displaying the UI.
 */
public class TrackerView extends HBox {

    // GUI components that the controller can access
    private BorderPane graphPane;
    private Button calculateButton;
    private Button quitButton;
    private ComboBox<String> timeComboBox;
    private ComboBox<String> operationComboBox;
    private CheckBox stepSelection;
    private CheckBox calorySelection;
    private Label resultLabel;
    private TextField firstNumberInput;
    private TextField secondNumberInput;
    private final LineChart<Number, Number> chart;

    // static constants
    private static final String TODAY = "Today";
    private static final String THIS_WEEK = "This week";
    private static final String STEPS_STRING = "Steps";
    private static final String CALORIES_STRING = "Calories";
    private static final ObservableList<String> intervals =
            FXCollections.observableArrayList(TODAY, THIS_WEEK);
    private static final ObservableList<String> operations =
            FXCollections.observableArrayList("+", "-", "*", "/");

    private static final int CHART_WIDTH = 550;
    private static final int CHART_HEIGHT = 550;

    public TrackerView() {
        super();
        initializeComponentLayouts();
        initializeComponentValues();

        chart = createNewChart();
        graphPane.setCenter(chart);
    }

    /**
     * Initializes all the UI components and their layouts.
     */
    private void initializeComponentLayouts() {
        this.setPrefHeight(100.0);
        this.setPrefWidth(200.0);

        // Left side controls
        VBox userSelections = new VBox();
        userSelections.setPrefHeight(600.0);
        userSelections.setPrefWidth(200.0);
        userSelections.setSpacing(30.0);
        HBox.setMargin(userSelections, new Insets(20.0, 10.0, 10.0, 20.0));
        this.getChildren().add(userSelections);

        // Time selection
        VBox timeManagement = new VBox(5.0);
        Label timeLabel = new Label("Display timeline");
        timeLabel.setFont(new Font(16.0));
        timeLabel.setMinWidth(150.0);
        timeLabel.setAlignment(javafx.geometry.Pos.CENTER);
        timeComboBox = new ComboBox<>();
        timeComboBox.setPrefWidth(150.0);
        timeComboBox.setStyle("-fx-font-size: 16;");
        timeManagement.getChildren().addAll(timeLabel, timeComboBox);
        userSelections.getChildren().add(timeManagement);

        // Data selection
        VBox dataManagement = new VBox(5.0);
        Label dataTypeLabel = new Label("Display data");
        dataTypeLabel.setFont(new Font(16.0));
        dataTypeLabel.setAlignment(javafx.geometry.Pos.CENTER);
        stepSelection = new CheckBox(STEPS_STRING);
        stepSelection.setFont(new Font(16.0));
        stepSelection.setMinWidth(150.0);
        VBox.setMargin(stepSelection, new Insets(0.0, 0.0, 0.0, 10.0));
        calorySelection = new CheckBox(CALORIES_STRING);
        calorySelection.setFont(new Font(16.0));
        calorySelection.setMinWidth(150.0);
        VBox.setMargin(calorySelection, new Insets(0.0, 0.0, 0.0, 10.0));
        dataManagement.getChildren().addAll(dataTypeLabel, stepSelection, calorySelection);
        userSelections.getChildren().add(dataManagement);

        // Empty space
        VBox emptyBox = new VBox();
        emptyBox.setMinHeight(35.0);
        userSelections.getChildren().add(emptyBox);

        // Calculator section
        VBox calculationManagement = new VBox(5.0);
        userSelections.getChildren().add(calculationManagement);

        // First number input
        HBox firstNumberManagement = new HBox(5.0);
        Label firstNumberLabel = new Label("Number 1:");
        firstNumberLabel.setFont(new Font(16.0));
        firstNumberLabel.setPrefWidth(100.0);
        firstNumberInput = new TextField();
        firstNumberInput.setFont(new Font(16.0));
        firstNumberInput.setPrefWidth(85.0);
        firstNumberManagement.getChildren().addAll(firstNumberLabel, firstNumberInput);
        calculationManagement.getChildren().add(firstNumberManagement);

        // Second number input
        HBox secondNumberManagement = new HBox(5.0);
        Label secondNumberLabel = new Label("Number 2:");
        secondNumberLabel.setFont(new Font(16.0));
        secondNumberLabel.setPrefWidth(100.0);
        secondNumberInput = new TextField();
        secondNumberInput.setFont(new Font(16.0));
        secondNumberInput.setPrefWidth(85.0);
        secondNumberManagement.getChildren().addAll(secondNumberLabel, secondNumberInput);
        calculationManagement.getChildren().add(secondNumberManagement);

        // Operation
        HBox operationManagement = new HBox(5.0);
        Label operationLabel = new Label("Operation:");
        operationLabel.setFont(new Font(16.0));
        operationLabel.setPrefWidth(100.0);
        operationComboBox = new ComboBox<>();
        operationComboBox.setPrefWidth(85.0);
        operationComboBox.setStyle("-fx-font-size: 16;");
        operationManagement.getChildren().addAll(operationLabel, operationComboBox);
        calculationManagement.getChildren().add(operationManagement);

        // Calculate button
        calculateButton = new Button("Calculate");
        calculateButton.setFont(new Font(16.0));
        calculateButton.setPrefWidth(220.0);
        VBox.setMargin(calculateButton, new Insets(5.0, 0.0, 10.0, 8.0));
        calculationManagement.getChildren().add(calculateButton);

        // Result label
        resultLabel = new Label();
        resultLabel.setFont(new Font("System Bold", 16.0));
        resultLabel.setPrefWidth(220.0);
        calculationManagement.getChildren().add(resultLabel);

        // Quit button
        quitButton = new Button("Quit");
        quitButton.setFont(new Font(16.0));
        quitButton.setPrefWidth(60.0);
        VBox.setMargin(quitButton, new Insets(0.0, 0.0, 0.0, 10.0));
        userSelections.getChildren().add(quitButton);

        // Graph pane
        graphPane = new BorderPane();
        graphPane.setPrefWidth(600.0);
        this.getChildren().add(graphPane);
    }

    private void initializeComponentValues() {
        timeComboBox.setItems(intervals);
        timeComboBox.setValue(intervals.get(0));
        operationComboBox.setItems(operations);
    }

    private LineChart<Number, Number> createNewChart() {
        NumberAxis xAxis = new NumberAxis();
        NumberAxis yAxis = new NumberAxis();
        xAxis.setAutoRanging(false);
        yAxis.setAutoRanging(false);
        LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setMinWidth(CHART_WIDTH);
        lineChart.setMaxWidth(CHART_WIDTH);
        lineChart.setMinHeight(CHART_HEIGHT);
        lineChart.setMaxHeight(CHART_HEIGHT);
        lineChart.setAnimated(false);
        return lineChart;
    }

    // =============================
    // Public getters (for controller)
    // =============================
    public ComboBox<String> getTimeComboBox() { return timeComboBox; }
    public CheckBox getStepSelection() { return stepSelection; }
    public CheckBox getCalorySelection() { return calorySelection; }
    public Button getCalculateButton() { return calculateButton; }
    public Button getQuitButton() { return quitButton; }
    public ComboBox<String> getOperationComboBox() { return operationComboBox; }
    public TextField getFirstNumberInput() { return firstNumberInput; }
    public TextField getSecondNumberInput() { return secondNumberInput; }

    // Method for controller to set result
    public void setResultText(String text) {
        resultLabel.setText(text);
    }

    // Method for controller to update chart
    public void updateChartDisplay(DataCollection data) {
        chart.getData().clear();
        if (data.getSeries().isEmpty()) {
            chart.setVisible(false);
            return;
        }

        chart.setTitle(data.getTitle());
        chart.setVisible(true);

        for (DataSeries series : data.getSeries()) {
            XYChart.Series<Number, Number> xySeries = new XYChart.Series<>();
            xySeries.setName(series.getName());
            for (var point : series.getPoints()) {
                xySeries.getData().add(new XYChart.Data<>(point.getX(), point.getY()));
            }
            chart.getData().add(xySeries);
        }

        updateAxis(data);
    }

    private void updateAxis(DataCollection data) {
        if (data.getSeries().isEmpty()) return;

        var pointList = data.getSeries().stream()
                .flatMap(s -> s.getPoints().stream())
                .toList();

        double minX = pointList.stream().mapToDouble(p -> p.getX()).min().orElse(0);
        double maxX = pointList.stream().mapToDouble(p -> p.getX()).max().orElse(10);
        double minY = pointList.stream().mapToDouble(p -> p.getY()).min().orElse(0);
        double maxY = pointList.stream().mapToDouble(p -> p.getY()).max().orElse(10);

        Axis<Number> xAxis = chart.getXAxis();
        Axis<Number> yAxis = chart.getYAxis();
        ((NumberAxis) xAxis).setLowerBound(minX);
        ((NumberAxis) xAxis).setUpperBound(maxX);
        ((NumberAxis) xAxis).setTickUnit(1);

        ((NumberAxis) yAxis).setLowerBound(Math.min(0, minY));
        ((NumberAxis) yAxis).setUpperBound(maxY);
    }
}
