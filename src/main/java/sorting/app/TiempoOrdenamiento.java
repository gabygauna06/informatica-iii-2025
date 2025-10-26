package sorting.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class TiempoOrdenamiento {
    private TiempoOrdenamiento() {}

    public static List<Pedido> generarPedidos(int n, long seed) {
        Random r = new Random(seed);
        List<Pedido> xs = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            String cliente = "Cliente_" + (char)('A' + r.nextInt(26)) + r.nextInt(1000);
            int tiempo = r.nextInt(60);                 // 0..59 min
            double precio = Math.round((200 + r.nextDouble() * 3000) * 100.0) / 100.0; // $200..$3200
            xs.add(new Pedido(cliente, tiempo, precio, "auto"));
        }
        return xs;
    }

    public static long medirNanos(Runnable r) {
        long t0 = System.nanoTime();
        r.run();
        return System.nanoTime() - t0;
    }
}
