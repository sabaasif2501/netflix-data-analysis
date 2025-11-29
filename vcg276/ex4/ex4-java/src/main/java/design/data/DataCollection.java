package design.data;

import java.util.ArrayList;
import java.util.List;

/**
 * The DataCollection class represents a collection of data series.
 */
public class DataCollection {
    /**
     * Creates a new data collection object using the given parameters. The list for the data series will be empty.
     * @param title title for the data collection
     * @param xLabel label for the x-axis
     * @param yLabel label for the y-axis
     */
    public DataCollection(String title, String xLabel, String yLabel) {
        this.title = title;
        this.xLabel = xLabel;
        this.yLabel = yLabel;
        this.seriesList = new ArrayList<>();
    }

    /**
     * Adds a DataSeries to the collection if it contains points.
     * @param series the DataSeries to be added
     */
    public void addSeries(DataSeries series) {
        if (series.getPoints().isEmpty()) {
            return;
        }
        this.seriesList.add(series);
    }

    /**
     * Returns the title of the data collection.
     * @return the title of the data collection
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * Returns the label for the x-axis.
     * @return the label for the x-axis
     */
    public String getXLabel() {
        return this.xLabel;
    }

    /**
     * Returns the label for the x-axis.
     * @return the label for the x-axis
     */
    public String getYLabel() {
        return this.yLabel;
    }

    /**
     * Returns the data series contained in the data collection.
     * @return a list of the data series
     */
    public List<DataSeries> getSeries() {
        return this.seriesList;
    }

    private final String title;
    private final String xLabel;
    private final String yLabel;
    private final List<DataSeries> seriesList;
}
