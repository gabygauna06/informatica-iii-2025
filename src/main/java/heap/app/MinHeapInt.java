package heap.app;

import java.util.NoSuchElementException;
import java.util.Arrays;

/** Min-heap de enteros con seguimiento de pasos, según práctico. */
public class MinHeapInt {
    private int[] heap;
    private int size;

    public MinHeapInt(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity > 0");
        this.heap = new int[capacity];
        this.size = 0;
    }

    /** Construcción por heapify (bottom-up) mostrando pasos. */
    public MinHeapInt(int[] datos) {
        if (datos == null) throw new IllegalArgumentException("datos null");
        this.heap = Arrays.copyOf(datos, Math.max(1, datos.length));
        this.size = datos.length;
        // heapify bottom-up
        for (int i = parent(size - 1); i >= 0; i--) {
            System.out.println("heapify: percolateDown(i=" + i + ")  antes: " + arrayString());
            percolateDown(i);
            System.out.println("heapify: después              " + arrayString());
        }
    }

    public boolean isEmpty() { return size == 0; }
    public int size() { return size; }

    /** Muestra intercambios durante inserción. */
    public void add(int x) {
        ensureCapacity();
        heap[size] = x;
        int i = size++;
        while (i > 0) {
            int p = parent(i);
            if (heap[i] < heap[p]) {
                System.out.printf("swap(up): heap[%d]=%d <-> heap[%d]=%d%n", i, heap[i], p, heap[p]);
                swap(i, p);
                i = p;
            } else break;
        }
    }

    /** Muestra arreglo antes y después de cada poll. */
    public int poll() {
        if (size == 0) throw new NoSuchElementException("heap vacío");
        System.out.println("poll(): antes  " + arrayString());
        int min = heap[0];
        heap[0] = heap[--size];
        percolateDown(0);
        System.out.println("poll(): después " + arrayString());
        return min;
    }

    public int peek() {
        if (size == 0) throw new NoSuchElementException("heap vacío");
        return heap[0];
    }

    /** PercolateDown estándar (elige hijo menor). */
    private void percolateDown(int i) {
        while (true) {
            int li = left(i), ri = right(i), smallest = i;
            if (li < size && heap[li] < heap[smallest]) smallest = li;
            if (ri < size && heap[ri] < heap[smallest]) smallest = ri;
            if (smallest == i) break;
            swap(i, smallest);
            i = smallest;
        }
    }

    private void ensureCapacity() {
        if (size == heap.length) heap = Arrays.copyOf(heap, Math.max(1, heap.length * 2));
    }

    private static int parent(int i) { return (i - 1) / 2; }
    private static int left(int i)   { return 2 * i + 1; }
    private static int right(int i)  { return 2 * i + 2; }

    private void swap(int i, int j) {
        int t = heap[i]; heap[i] = heap[j]; heap[j] = t;
    }

    /** Imprime el arreglo interno hasta size. */
    public void printArray() { System.out.println(arrayString()); }
    private String arrayString() {
        int[] v = Arrays.copyOf(heap, size);
        return Arrays.toString(v);
    }

    /** Árbore por niveles: cada nivel en una línea. */
    public void printTree() {
        if (size == 0) { System.out.println("(empty)"); return; }
        int levelStart = 0, level = 0;
        while (levelStart < size) {
            int levelEnd = Math.min(size, levelStart + (1 << level));
            for (int i = levelStart; i < levelEnd; i++) {
                System.out.print(heap[i] + " ");
            }
            System.out.println();
            levelStart = levelEnd;
            level++;
        }
    }
}
