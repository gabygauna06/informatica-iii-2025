package recursion.app;

public final class CountDigits {
    private CountDigits() {}
    /** Cuenta dígitos de n; requiere n > 0. */
    public static int countDigits(int n) {
        if (n <= 0) throw new IllegalArgumentException("n debe ser positivo");
        if (n < 10) return 1;
        return 1 + countDigits(n / 10);
    }
}
