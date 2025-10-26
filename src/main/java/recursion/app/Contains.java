package recursion.app;

public final class Contains {
    private Contains() {}
    public static boolean contains(int[] a, int target) {
        if (a == null) throw new IllegalArgumentException("a no puede ser null");
        return rec(a, target, 0);
    }
    private static boolean rec(int[] a, int t, int i) {
        if (i == a.length) return false;
        if (a[i] == t) return true;
        return rec(a, t, i + 1);
    }
}
