package stackqueue.app;

import java.util.NoSuchElementException;

/** Pila LIFO basada en arreglo. */
public class ArrayStack<T> {
    private final Object[] a;
    private int n;

    public ArrayStack(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be > 0");
        this.a = new Object[capacity];
        this.n = 0;
    }

    public void push(T x) {
        if (isFull()) throw new IllegalStateException("Stack overflow");
        a[n++] = x;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) throw new NoSuchElementException("Stack underflow");
        T x = (T) a[--n];
        a[n] = null;               // evitar retener referencias
        return x;
    }

    @SuppressWarnings("unchecked")
    public T top() {
        if (isEmpty()) throw new NoSuchElementException("Stack is empty");
        return (T) a[n - 1];
    }

    public boolean isEmpty() { return n == 0; }
    public boolean isFull()  { return n == a.length; }
    public int size()        { return n; }
    public int capacity()    { return a.length; }

    @Override public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < n; i++) {
            if (i > 0) sb.append(", ");
            sb.append(a[i]);
        }
        return sb.append("]").toString();
    }
}

