package sorting.app;

import java.util.List;

public final class Ordenador {
    private Ordenador() {}

    /** Inserción por tiempo de preparación (estable). */
    public static void ordenarPorTiempoInsercion(List<Pedido> xs) {
        for (int i = 1; i < xs.size(); i++) {
            Pedido key = xs.get(i);
            int j = i - 1;
            while (j >= 0 && xs.get(j).getTiempoPrepMin() > key.getTiempoPrepMin()) {
                xs.set(j + 1, xs.get(j));
                j--;
            }
            xs.set(j + 1, key);
        }
    }

    /** Shellsort por precio total (gap halving). */
    public static void ordenarPorPrecioShell(List<Pedido> xs) {
        int n = xs.size();
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                Pedido temp = xs.get(i);
                int j = i;
                while (j >= gap && xs.get(j - gap).getPrecioTotal() > temp.getPrecioTotal()) {
                    xs.set(j, xs.get(j - gap));
                    j -= gap;
                }
                xs.set(j, temp);
            }
        }
    }

    /** Quicksort por nombre de cliente (case-insensitive). */
    public static void ordenarPorNombreQuick(List<Pedido> xs) {
        quick(xs, 0, xs.size() - 1);
    }

    private static void quick(List<Pedido> a, int lo, int hi) {
        if (lo >= hi) return;
        int p = particionar(a, lo, hi);
        quick(a, lo, p - 1);
        quick(a, p + 1, hi);
    }

    private static int particionar(List<Pedido> a, int lo, int hi) {
        String pivot = a.get(hi).getCliente().toLowerCase();
        int i = lo;
        for (int j = lo; j < hi; j++) {
            String cj = a.get(j).getCliente().toLowerCase();
            if (cj.compareTo(pivot) <= 0) {
                swap(a, i, j);
                i++;
            }
        }
        swap(a, i, hi);
        return i;
    }

    private static void swap(List<Pedido> a, int i, int j) {
        if (i == j) return;
        Pedido tmp = a.get(i);
        a.set(i, a.get(j));
        a.set(j, tmp);
    }
}
