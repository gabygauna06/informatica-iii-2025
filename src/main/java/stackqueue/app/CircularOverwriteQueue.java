package stackqueue.app;

/** Cola circular que sobrescribe el elemento más antiguo cuando está llena. */
public class CircularOverwriteQueue<T> {
    private final Object[] a;
    private int head, tail, n;

    public CircularOverwriteQueue(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be > 0");
        this.a = new Object[capacity];
        this.head = 0; this.tail = 0; this.n = 0;
    }

    /** Inserta; si está llena, sobrescribe el más antiguo (avanza head). */
    public void offer(T x) {
        a[tail] = x;
        if (isFull()) {
            head = (head + 1) % a.length;  // descarta el más viejo
        } else {
            n++;
        }
        tail = (tail + 1) % a.length;
    }

    @SuppressWarnings("unchecked")
    public T poll() {
        if (isEmpty()) return null;
        T x = (T) a[head];
        a[head] = null;
        head = (head + 1) % a.length;
        n--;
        return x;
    }

    public boolean isEmpty() { return n == 0; }
    public boolean isFull()  { return n == a.length; }
    public int size()        { return n; }
    public int capacity()    { return a.length; }

    @Override public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < n; i++) {
            if (i > 0) sb.append(", ");
            sb.append(a[(head + i) % a.length]);
        }
        return sb.append("]").toString();
    }
}
