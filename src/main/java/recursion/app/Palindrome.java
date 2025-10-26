package recursion.app;

public final class Palindrome {
    private Palindrome() {}
    public static boolean isPalindrome(String s) {
        if (s == null) throw new IllegalArgumentException("s no puede ser null");
        return palRec(s, 0, s.length() - 1);
    }
    private static boolean palRec(String s, int i, int j) {
        if (i >= j) return true;
        if (s.charAt(i) != s.charAt(j)) return false;
        return palRec(s, i + 1, j - 1);
    }
}
