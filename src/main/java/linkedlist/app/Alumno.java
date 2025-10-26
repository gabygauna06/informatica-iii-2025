package linkedlist.app;
import java.util.Objects;

/** Alumno con igualdad por legajo. */
public final class Alumno {
    private final String nombre;
    private final int legajo;

    public Alumno(String nombre, int legajo) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("nombre vacío");
        if (legajo <= 0) throw new IllegalArgumentException("legajo inválido");
        this.nombre = nombre.trim();
        this.legajo = legajo;
    }
    public String getNombre() { return nombre; }
    public int getLegajo() { return legajo; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Alumno a)) return false;
        return legajo == a.legajo;
    }
    @Override public int hashCode() { return Objects.hash(legajo); }

    @Override public String toString() { return nombre + " (" + legajo + ")"; }
}
