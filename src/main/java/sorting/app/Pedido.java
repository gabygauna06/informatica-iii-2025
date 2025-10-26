package sorting.app;

/** Representa un pedido de la pizzería. */
public class Pedido {
    private String cliente;
    private int tiempoPrepMin;     // >= 0
    private double precioTotal;    // >= 0
    private String descripcion;    // opcional

    public Pedido(String cliente, int tiempoPrepMin, double precioTotal, String descripcion) {
        setCliente(cliente);
        setTiempoPrepMin(tiempoPrepMin);
        setPrecioTotal(precioTotal);
        this.descripcion = descripcion == null ? "" : descripcion;
    }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) {
        if (cliente == null || cliente.trim().isEmpty())
            throw new IllegalArgumentException("cliente vacío");
        this.cliente = cliente.trim();
    }

    public int getTiempoPrepMin() { return tiempoPrepMin; }
    public void setTiempoPrepMin(int tiempoPrepMin) {
        if (tiempoPrepMin < 0) throw new IllegalArgumentException("tiempo < 0");
        this.tiempoPrepMin = tiempoPrepMin;
    }

    public double getPrecioTotal() { return precioTotal; }
    public void setPrecioTotal(double precioTotal) {
        if (precioTotal < 0) throw new IllegalArgumentException("precio < 0");
        this.precioTotal = precioTotal;
    }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) {
        this.descripcion = (descripcion == null) ? "" : descripcion;
    }

    @Override public String toString() {
        return String.format("%s | %d min | $%.2f | %s",
                cliente, tiempoPrepMin, precioTotal, descripcion);
    }
}
