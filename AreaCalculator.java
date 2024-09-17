package sprint;

public class AreaCalculator {

    public static double calculateArea(double a) {
        return Math.round(a * a * 100) / 100.00;
    }

    public static double calculateArea(double a, double b) {
        return Math.round(a * b * 100) / 100.00;
    }

    public static double calculateArea(double a, boolean toOp) {
        if (toOp) {
            return Math.round(a * a * Math.PI * 100) / 100.00;
        }
        return Double.NaN;
    }

}
