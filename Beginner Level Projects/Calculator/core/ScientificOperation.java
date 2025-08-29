package core;

public class ScientificOperation {

    public static double sqrt(double number) throws IllegalArgumentException {
        if (number < 0) throw new IllegalArgumentException("Negative input not allowed.");
        return Math.sqrt(number);
    }

    public static double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }
}


