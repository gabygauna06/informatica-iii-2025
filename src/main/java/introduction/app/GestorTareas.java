package introduction.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Gestiona un conjunto de tareas en memoria. */
public class GestorTareas {
    private final ArrayList<Tarea> tareas = new ArrayList<>();

    /** Agrega una tarea con la descripción dada como pendiente. */
    public void agregarTarea(String descripcion) {
        Tarea t = new Tarea(descripcion);
        tareas.add(t);
    }

    /** Devuelve una vista inmodificable de las tareas (para listar). */
    public List<Tarea> verTareas() {
        return Collections.unmodifiableList(tareas);
    }

    /** Cantidad de tareas. */
    public int tamaño() {
        return tareas.size();
    }

    /**
     * Marca como completada la tarea en el índice dado (0-based).
     * @return true si se marcó (estaba pendiente), false si ya estaba completada.
     * @throws IndexOutOfBoundsException si el índice no es válido.
     */
    public boolean marcarComoCompletada(int indice) {
        Tarea t = tareas.get(indice);
        boolean estabaPendiente = !t.isCompletada();
        t.marcarComoCompletada();
        return estabaPendiente;
    }

    /**
     * Elimina todas las tareas completadas.
     * @return la cantidad de tareas eliminadas.
     */
    public int eliminarCompletadas() {
        int antes = tareas.size();
        tareas.removeIf(Tarea::isCompletada);
        return antes - tareas.size();
    }
}
