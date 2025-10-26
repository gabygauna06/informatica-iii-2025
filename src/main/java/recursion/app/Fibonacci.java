package recursion.app;

import java.util.Arrays;

public final class Fibonacci {
    private Fibonacci() {}
    public static long fibonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("n debe ser >= 0");
        if (n > 92) throw new IllegalArgumentException("n demasiado grande para long (max 92)");
        long[] memo = new long[Math.max(3, n + 1)];
        Arrays.fill(memo, -1L);
        return fibRec(n, memo);
    }
    private static long fibRec(int n, long[] memo) {
        if (n <= 1) return n;
        if (memo[n] != -1L) return memo[n];
        long v = fibRec(n - 1, memo) + fibRec(n - 2, memo);
        memo[n] = v;
        return v;
    }
}
