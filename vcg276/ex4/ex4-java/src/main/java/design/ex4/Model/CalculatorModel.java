package design.ex4.model;

public class CalculatorModel {

    public double calculate(double n1, double n2, String op) {
        return switch (op) {
            case "+" -> n1 + n2;
            case "-" -> n1 - n2;
            case "*" -> n1 * n2;
            case "/" -> n2 == 0 ? Double.NaN : n1 / n2;
            default -> Double.NaN;
        };
    }
}
