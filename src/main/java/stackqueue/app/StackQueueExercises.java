package stackqueue.app;

public final class StackQueueExercises {
    private StackQueueExercises() {}

    /** E3: invierte una cadena usando Pila. */
    public static String reverseWithStack(String s) {
        if (s == null) throw new IllegalArgumentException("s cannot be null");
        ArrayStack<Character> st = new ArrayStack<>(s.length());
        for (int i = 0; i < s.length(); i++) st.push(s.charAt(i));
        StringBuilder out = new StringBuilder(s.length());
        while (!st.isEmpty()) out.append(st.pop());
        return out.toString();
    }

    /** E5: palíndromo usando Pila + Cola (comparación exacta). */
    public static boolean isPalindromeWithStackQueue(String s) {
        if (s == null) throw new IllegalArgumentException("s cannot be null");
        ArrayStack<Character> st = new ArrayStack<>(s.length());
        ArrayQueue<Character> q = new ArrayQueue<>(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            st.push(c);
            q.enqueue(c);
        }
        while (!q.isEmpty()) {
            if (!st.pop().equals(q.dequeue())) return false;
        }
        return true;
    }
}
