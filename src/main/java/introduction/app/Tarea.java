package introduction.app;

import java.util.Objects;

/** Representa una tarea personal con descripción y estado. */
public final class Tarea {
    private final String descripcion;
    private Estado estado;

    /**
     * Crea una tarea pendiente.
     * @param descripcion texto no vacío (se aplicará trim)
     */
    public Tarea(String descripcion) {
        String d = (descripcion == null) ? "" : descripcion.trim();
        if (d.isEmpty()) throw new IllegalArgumentException("La descripción no puede ser vacía.");
        this.descripcion = d;
        this.estado = Estado.PENDIENTE;
    }

    public String getDescripcion() { return descripcion; }
    public Estado getEstado() { return estado; }
    public boolean isCompletada() { return estado == Estado.COMPLETADA; }

    /** Marca la tarea como completada (idempotente). */
    public void marcarComoCompletada() { this.estado = Estado.COMPLETADA; }

    @Override
    public String toString() {
        return "[" + estado.toString() + "] " + descripcion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tarea)) return false;
        Tarea t = (Tarea) o;
        return Objects.equals(descripcion, t.descripcion) && estado == t.estado;
    }

    @Override
    public int hashCode() {
        return Objects.hash(descripcion, estado);
    }
}
