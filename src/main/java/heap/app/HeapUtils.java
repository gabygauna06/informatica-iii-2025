package heap.app;

import java.util.Arrays;

/** Utilidades: heapsort vía MinHeap (punto 6). */
public final class HeapUtils {
    private HeapUtils() {}

    /** Ordena ascendentemente usando MinHeap (insert + poll). */
    public static void heapsort(int[] arr) {
        MinHeapInt h = new MinHeapInt(Math.max(1, arr.length));
        for (int x : arr) h.add(x);
        for (int i = 0; i < arr.length; i++) arr[i] = h.poll();
    }

    public static void printArray(int[] a) { System.out.println(Arrays.toString(a)); }
}
