package design.data;

import java.awt.Point;
import java.util.List;
import java.util.ArrayList;

/**
 * The DataSeries class represents a named series of data points.
 */
public class DataSeries {
    /**
     * Constructs a new data series from the input.
     * @param name The name for the data series
     * @param xValues A list representing the x-coordinates of the points
     * @param yValues A list representing the y-coordinates of the points
     */
    public DataSeries(String name, List<Integer> xValues, List<Integer> yValues) {
        this.name = name;
        this.points = new ArrayList<>();
        for (int i = 0; i < Math.min(xValues.size(), yValues.size()); i++) {
            points.add(new Point(xValues.get(i), yValues.get(i)));
        }
    }

    /**
     * Returns the name of the data series.
     * @return the name of the data series
     */
    public String getName() {
        return this.name;
    }

    /**
     * Returns the list of points in the data series.
     * @return The list of points in the data series.
     */
    public List<Point> getPoints() {
        return this.points;
    }

    private final String name;
    private final List<Point> points;
}
