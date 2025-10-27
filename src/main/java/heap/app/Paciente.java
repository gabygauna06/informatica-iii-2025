package heap.app;

/** Paciente con prioridad: 1=alta, 2=media, 3=baja. */
public class Paciente {
    public final String nombre;
    public final int prioridad;

    public Paciente(String nombre, int prioridad) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("nombre vacío");
        if (prioridad < 1 || prioridad > 3) throw new IllegalArgumentException("prioridad 1..3");
        this.nombre = nombre;
        this.prioridad = prioridad;
    }

    @Override public String toString() { return nombre + "(prio=" + prioridad + ")"; }
}
