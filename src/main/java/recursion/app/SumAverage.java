package recursion.app;

public final class SumAverage {
    private SumAverage() {}
    public static long sum(int[] a) {
        if (a == null) throw new IllegalArgumentException("a no puede ser null");
        return sumRec(a, 0);
    }
    private static long sumRec(int[] a, int i) {
        if (i == a.length) return 0L;
        return a[i] + sumRec(a, i + 1);
    }
    public static double average(int[] a) {
        if (a == null) throw new IllegalArgumentException("a no puede ser null");
        if (a.length == 0) throw new IllegalArgumentException("arreglo vacío");
        return (double) sumRec(a, 0) / a.length; // sin bucles
    }
}
