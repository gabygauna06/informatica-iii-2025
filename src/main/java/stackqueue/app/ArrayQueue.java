package stackqueue.app;

import java.util.NoSuchElementException;

/** Cola FIFO con buffer circular (sin sobrescritura). */
public class ArrayQueue<T> {
    private final Object[] a;
    private int head, tail, n;

    public ArrayQueue(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be > 0");
        this.a = new Object[capacity];
        this.head = 0; this.tail = 0; this.n = 0;
    }

    public void enqueue(T x) {
        if (isFull()) throw new IllegalStateException("Queue overflow");
        a[tail] = x;
        tail = (tail + 1) % a.length;
        n++;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) throw new NoSuchElementException("Queue underflow");
        T x = (T) a[head];
        a[head] = null;
        head = (head + 1) % a.length;
        n--;
        return x;
    }

    @SuppressWarnings("unchecked")
    public T top() {
        if (isEmpty()) throw new NoSuchElementException("Queue is empty");
        return (T) a[head];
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
