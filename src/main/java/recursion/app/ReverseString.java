package recursion.app;

public final class ReverseString {
    private ReverseString() {}
    public static String reverse(String s) {
        if (s == null) throw new IllegalArgumentException("s no puede ser null");
        int n = s.length();
        if (n <= 1) return s;
        return reverse(s.substring(1)) + s.charAt(0); // O(n^2) por simplicidad
    }
}
