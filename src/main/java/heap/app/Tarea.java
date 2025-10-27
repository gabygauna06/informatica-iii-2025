package heap.app;

/** Tarea con prioridad: menor número = más urgente. */
public class Tarea {
    public final String descripcion;
    public final int prioridad;

    public Tarea(String descripcion, int prioridad) {
        if (descripcion == null || descripcion.isBlank()) throw new IllegalArgumentException("desc vacía");
        if (prioridad < 1) throw new IllegalArgumentException("prioridad >= 1");
        this.descripcion = descripcion;
        this.prioridad = prioridad;
    }

    @Override public String toString() { return "[" + prioridad + "] " + descripcion; }
}
