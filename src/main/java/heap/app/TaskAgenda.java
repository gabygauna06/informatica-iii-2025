package heap.app;

import java.util.NoSuchElementException;
import java.util.Arrays;

/** Agenda de tareas con MinHeap por prioridad ascendente. */
public class TaskAgenda {
    private Tarea[] a;
    private int size;

    public TaskAgenda(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity > 0");
        a = new Tarea[capacity];
    }

    public void agregar(Tarea t) { ensure(); a[size] = t; up(size++); }
    public Tarea proxima() { if (size == 0) throw new NoSuchElementException("vacía"); return a[0]; }
    public Tarea completar() {
        if (size == 0) throw new NoSuchElementException("vacía");
        Tarea ans = a[0];
        a[0] = a[--size];
        down(0);
        return ans;
    }
    public boolean isEmpty() { return size == 0; }

    /** Muestra tareas en orden de prioridad sin destruir la agenda (copia). */
    public void listarEnOrden() {
        Tarea[] b = Arrays.copyOf(a, size);
        int n = size;
        // heapify b (bottom-up) por prioridad
        for (int i = (n - 2) / 2; i >= 0; i--) siftDown(b, n, i);
        // extraer en orden
        while (n > 0) {
            System.out.println(b[0]);
            b[0] = b[--n];
            siftDown(b, n, 0);
        }
    }

    private void up(int i) {
        while (i > 0) {
            int p = (i - 1) / 2;
            if (a[i].prioridad < a[p].prioridad) swap(i, p);
            else break;
            i = p;
        }
    }
    private void down(int i) {
        while (true) {
            int li = 2 * i + 1, ri = 2 * i + 2, best = i;
            if (li < size && a[li].prioridad < a[best].prioridad) best = li;
            if (ri < size && a[ri].prioridad < a[best].prioridad) best = ri;
            if (best == i) break;
            swap(i, best); i = best;
        }
    }
    private static void siftDown(Tarea[] b, int n, int i) {
        while (true) {
            int li = 2 * i + 1, ri = 2 * i + 2, best = i;
            if (li < n && b[li].prioridad < b[best].prioridad) best = li;
            if (ri < n && b[ri].prioridad < b[best].prioridad) best = ri;
            if (best == i) break;
            Tarea t = b[i]; b[i] = b[best]; b[best] = t; i = best;
        }
    }
    private void ensure() { if (size == a.length) a = Arrays.copyOf(a, a.length * 2); }
    private void swap(int i, int j) { Tarea t = a[i]; a[i] = a[j]; a[j] = t; }
}
