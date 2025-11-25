import java.math.BigDecimal;

public class DecimalDemo {

    // Returns the fractional part as a double in [0, 1)
    public static double fractionalPart(double v) {
        // works for negative values too: e.g. -1.2 -> 0.2
        return v - Math.floor(v);
    }

    // Get the first n decimal digits as an int (for example n=3 -> 456 for 123.4567)
    public static long firstNDigitsAfterDecimal(double v, int n) {
        double frac = fractionalPart(v);
        double scaled = frac * Math.pow(10, n);
        // small epsilon to avoid floating rounding down when close to integer
        long result = (long) (Math.floor(scaled + 1e-9));
        return result;
    }

    // Get decimal digits as a string using Double->String (fast, but limited precision)
    public static String decimalDigitsUsingString(double v) {
        String s = Double.toString(v);
        int idx = s.indexOf('.');
        if (idx < 0) return "";
        return s.substring(idx + 1);
    }

    // Use BigDecimal for more reliable control/precision; returns fractional digits without leading "0." and without trailing zeros
    public static String decimalDigitsUsingBigDecimal(double v) {
        BigDecimal bd = new BigDecimal(Double.toString(v));
        BigDecimal frac = bd.remainder(BigDecimal.ONE).abs();
        // remove trailing zeros and convert to plain string
        String plain = frac.stripTrailingZeros().toPlainString();
        if (plain.startsWith("0.")) return plain.substring(2);
        if (plain.equals("0")) return "";
        // fallback
        return plain;
    }

    public static void main(String[] args) {
        double[] tests = {123.4567, -1.2345, 10.0, 0.0045, Math.PI};

        for (double t : tests) {
            System.out.println("Value: " + t);
            System.out.println("  fractionalPart: " + fractionalPart(t));
            System.out.println("  first 3 digits: " + firstNDigitsAfterDecimal(t, 3));
            System.out.println("  decimalDigitsUsingString: '" + decimalDigitsUsingString(t) + "'");
            System.out.println("  decimalDigitsUsingBigDecimal: '" + decimalDigitsUsingBigDecimal(t) + "'\n");
        }

        // Example: print exactly 4 digits after decimal using formatting
        double v = 123.456789;
        System.out.printf("Formatted (4 dp): %.4f -> fractional digits: %s\n", v, decimalDigitsUsingBigDecimal(v));
    }
}
