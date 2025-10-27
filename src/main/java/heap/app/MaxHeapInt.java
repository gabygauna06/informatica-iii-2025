package heap.app;

import java.util.NoSuchElementException;
import java.util.Arrays;

/** Max-heap de enteros (para punto 7). */
public class MaxHeapInt {
    private int[] heap;
    private int size;

    public MaxHeapInt(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity > 0");
        this.heap = new int[capacity];
        this.size = 0;
    }

    public boolean isEmpty() { return size == 0; }

    public void add(int x) {
        ensureCapacity();
        heap[size] = x;
        int i = size++;
        while (i > 0) {
            int p = (i - 1) / 2;
            if (heap[i] > heap[p]) { swap(i, p); i = p; }
            else break;
        }
    }

    public int poll() {
        if (size == 0) throw new NoSuchElementException("heap vacío");
        int ans = heap[0];
        heap[0] = heap[--size];
        percolateDown(0);
        return ans;
    }

    private void percolateDown(int i) {
        while (true) {
            int li = 2 * i + 1, ri = 2 * i + 2, largest = i;
            if (li < size && heap[li] > heap[largest]) largest = li;
            if (ri < size && heap[ri] > heap[largest]) largest = ri;
            if (largest == i) break;
            swap(i, largest);
            i = largest;
        }
    }

    private void ensureCapacity() {
        if (size == heap.length) heap = Arrays.copyOf(heap, Math.max(1, heap.length * 2));
    }
    private void swap(int i, int j) { int t = heap[i]; heap[i] = heap[j]; heap[j] = t; }
}
