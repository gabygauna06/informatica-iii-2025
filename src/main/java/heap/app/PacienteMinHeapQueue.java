package heap.app;

import java.util.NoSuchElementException;
import java.util.Arrays;

/** Min-heap de Paciente por prioridad (1=mejor). */
public class PacienteMinHeapQueue {
    private Paciente[] a;
    private int size;

    public PacienteMinHeapQueue(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity > 0");
        a = new Paciente[capacity];
    }

    public void ingresar(Paciente p) {
        ensure();
        a[size] = p;
        int i = size++;
        while (i > 0) {
            int pidx = (i - 1) / 2;
            if (a[i].prioridad < a[pidx].prioridad) { swap(i, pidx); i = pidx; }
            else break;
        }
    }

    public Paciente atender() {
        if (size == 0) throw new NoSuchElementException("cola vacía");
        Paciente ans = a[0];
        a[0] = a[--size];
        down(0);
        return ans;
    }

    public boolean isEmpty() { return size == 0; }

    private void down(int i) {
        while (true) {
            int li = 2 * i + 1, ri = 2 * i + 2, best = i;
            if (li < size && a[li].prioridad < a[best].prioridad) best = li;
            if (ri < size && a[ri].prioridad < a[best].prioridad) best = ri;
            if (best == i) break;
            swap(i, best);
            i = best;
        }
    }

    private void ensure() { if (size == a.length) a = Arrays.copyOf(a, Math.max(1, a.length * 2)); }
    private void swap(int i, int j) { Paciente t = a[i]; a[i] = a[j]; a[j] = t; }
}
