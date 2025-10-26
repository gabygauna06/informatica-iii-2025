package sorting.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** CRUD de pedidos (memoria). */
public class Pizzeria {
    private final List<Pedido> pedidos = new ArrayList<>();

    public void agregarPedido(String cliente, int tiempoPrepMin, double precioTotal, String descripcion) {
        pedidos.add(new Pedido(cliente, tiempoPrepMin, precioTotal, descripcion));
    }

    public boolean eliminarPedido(int index) {
        if (index < 0 || index >= pedidos.size()) return false;
        pedidos.remove(index);
        return true;
    }

    /** Actualiza tiempo y/o precio (dejar null para no cambiar). */
    public boolean actualizarPedido(int index, Integer nuevoTiempo, Double nuevoPrecio) {
        if (index < 0 || index >= pedidos.size()) return false;
        Pedido p = pedidos.get(index);
        if (nuevoTiempo != null) p.setTiempoPrepMin(nuevoTiempo);
        if (nuevoPrecio != null) p.setPrecioTotal(nuevoPrecio);
        return true;
    }

    /** Vista de solo lectura. */
    public List<Pedido> verPedidos() {
        return Collections.unmodifiableList(pedidos);
    }

    /* ===== API pública para ordenar ===== */

    /** Ordena in-place por tiempo (inserción, estable). */
    public void ordenarPorTiempo() {
        Ordenador.ordenarPorTiempoInsercion(pedidos);
    }

    /** Ordena in-place por precio (shellsort). */
    public void ordenarPorPrecio() {
        Ordenador.ordenarPorPrecioShell(pedidos);
    }

    /** Ordena in-place por nombre de cliente (quicksort). */
    public void ordenarPorNombre() {
        Ordenador.ordenarPorNombreQuick(pedidos);
    }
}
