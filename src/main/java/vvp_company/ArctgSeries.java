package vvp_company;

public class ArctgSeries {

    private static final int DEFAULT_TERMS = 100;

    public static double compute(double x, int terms) {
        if (terms <= 0) {
            throw new IllegalArgumentException("Число членов ряда должно быть положительным, получено: " + terms);
        }

        if (x > 1.0) {
            return Math.PI / 2.0 - compute(1.0 / x, terms);
        }
        if (x < -1.0) {
            return -Math.PI / 2.0 - compute(1.0 / x, terms);
        }

        var result = 0.0;
        var xPow = x;
        var x2 = x * x;

        for (var n = 0; n < terms; n++) {
            result += (n % 2 == 0 ? 1.0 : -1.0) * xPow / (2 * n + 1);
            xPow *= x2;
        }

        return result;
    }
}
