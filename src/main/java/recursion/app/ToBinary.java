package recursion.app;

public final class ToBinary {
    private ToBinary() {}
    public static String toBinary(int n) {
        if (n < 0) throw new IllegalArgumentException("n debe ser >= 0");
        if (n == 0) return "0";
        return toBinaryRec(n);
    }
    private static String toBinaryRec(int n) {
        if (n == 0) return "";
        return toBinaryRec(n / 2) + (n % 2);
    }
}
