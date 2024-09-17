package sprint;

public class AreaCalculator {

    public static double calculateArea(double a) {
        return Math.round(a * a);
    }

    public static double calculateArea(double a, double b) {
        return Math.round(a * b);
    }

    public static double calculateArea(double a, boolean toOp) {
        if (toOp) {
            return Math.round(a * a * Math.PI);
        }
        return Double.NaN;
    }

}
