package linkedlist.app;

public class RegistroAlumnos {
    private final SinglyLinkedList<Alumno> lista = new SinglyLinkedList<>();

    public void agregarAlumno(String nombre, int legajo) {
        if (lista.contains(new Alumno(nombre, legajo)))
            throw new IllegalArgumentException("legajo duplicado");
        lista.insertLast(new Alumno(nombre, legajo));
    }

    public Alumno buscarAlumno(int legajo) {
        return lista.findFirst(a -> a.getLegajo() == legajo);
    }

    public boolean eliminarAlumno(int legajo) {
        return lista.removeFirst(a -> a.getLegajo() == legajo);
    }

    @Override public String toString() { return lista.toString(); }
}