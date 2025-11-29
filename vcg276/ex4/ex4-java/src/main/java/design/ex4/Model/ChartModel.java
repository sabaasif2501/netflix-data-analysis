package design.ex4.model;

import design.data.DataCollection;
import design.data.DataSeries;

import java.util.List;

public class ChartModel {

    private static final String STEPS_STRING = "Steps";
    private static final String CALORIES_STRING = "Calories";

    private static final String TODAY = "Today";
    private static final String THIS_WEEK = "This week";

    private static final List<Integer> STEPS_TODAY = List.of(0, 20, 80, 300, 411, 550, 790, 932, 1074);
    private static final List<Integer> CALORIES_TODAY = List.of(75, 155, 300, 430, 511, 698, 785, 867, 915);
    private static final List<Integer> HOURS_TODAY = List.of(7, 8, 9, 10, 11, 12, 13, 14, 15);

    private static final List<Integer> STEPS_WEEK = List.of(6500, 11025, 7450, 7923, 10002, 4999, 1074);
    private static final List<Integer> CALORIES_WEEK = List.of(2000, 3140, 2300, 2560, 2990, 1780, 470);
    private static final List<Integer> DAYS_WEEK = List.of(1, 2, 3, 4, 5, 6, 7);

    public DataCollection getData(String timeline, boolean stepsSelected, boolean caloriesSelected) {
        List<Integer> currentTimeData = timeline.equals(TODAY) ? HOURS_TODAY : DAYS_WEEK;
        List<Integer> currentStepData = timeline.equals(TODAY) ? STEPS_TODAY : STEPS_WEEK;
        List<Integer> currentCaloryData = timeline.equals(TODAY) ? CALORIES_TODAY : CALORIES_WEEK;

        String title = timeline.equals(TODAY) ? "Daily data" : "Weekly data";
        String xAxisLabel = timeline.equals(TODAY) ? "Hour" : "Day";
        String yAxisLabel;
        if (stepsSelected && caloriesSelected) yAxisLabel = STEPS_STRING + " and " + CALORIES_STRING;
        else if (stepsSelected) yAxisLabel = STEPS_STRING;
        else yAxisLabel = CALORIES_STRING;

        DataCollection currentData = new DataCollection(title, xAxisLabel, yAxisLabel);

        if (stepsSelected)
            currentData.addSeries(new DataSeries(STEPS_STRING, currentTimeData, currentStepData));
        if (caloriesSelected)
            currentData.addSeries(new DataSeries(CALORIES_STRING, currentTimeData, currentCaloryData));

        return currentData;
    }
}
