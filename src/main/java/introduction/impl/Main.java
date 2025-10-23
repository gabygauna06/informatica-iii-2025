package introduction.impl;

import introduction.app.*; // Estado, Tarea, GestorTareas
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/** Aplicación de consola con menú simple. */
public class Main {
    public static void main(String[] args) {
        GestorTareas gestor = new GestorTareas();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            imprimirMenu();
            System.out.print("Opción: ");
            String opcion = sc.nextLine().trim();

            switch (opcion) {
                case "1" -> { // Agregar
                    System.out.print("Descripción de la tarea: ");
                    String desc = sc.nextLine();
                    try {
                        gestor.agregarTarea(desc);
                        System.out.println("Tarea agregada.\n");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage() + "\n");
                    }
                }
                case "2" -> { // Listar
                    listar(gestor.verTareas());
                }
                case "3" -> { // Marcar completada
                    if (gestor.tamaño() == 0) {
                        System.out.println("No hay tareas para marcar.\n");
                        break;
                    }
                    listar(gestor.verTareas());
                    System.out.print("Ingrese el número de tarea a marcar como completada: ");
                    String numStr = sc.nextLine().trim();
                    try {
                        int num = Integer.parseInt(numStr);
                        int idx = num - 1; // usuario ve 1..n
                        boolean marcado = gestor.marcarComoCompletada(idx);
                        System.out.println(marcado ? "Marcada como completada.\n"
                                                   : "Ya estaba completada.\n");
                    } catch (NumberFormatException e) {
                        System.out.println("Error: ingrese un número válido.\n");
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("Error: índice fuera de rango.\n");
                    }
                }
                case "4" -> { // Eliminar completadas
                    int eliminadas = gestor.eliminarCompletadas();
                    System.out.println("Eliminadas " + eliminadas + " tareas completadas.\n");
                }
                case "5" -> {
                    salir = true;
                    System.out.println("Hasta luego.");
                }
                default -> {
                    if (!opcion.matches("[1-5]")) {
                        System.out.println("Opción inválida.\n");
                    }
                }
            }
        }
        sc.close();
    }

    private static void imprimirMenu() {
        System.out.println("=== Gestor de Tareas ===");
        System.out.println("1) Agregar tarea");
        System.out.println("2) Listar tareas");
        System.out.println("3) Marcar tarea como completada");
        System.out.println("4) Eliminar tareas completadas");
        System.out.println("5) Salir");
    }

    private static void listar(List<Tarea> tareas) {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas.\n");
            return;
        }
        System.out.println("Tareas:");
        for (int i = 0; i < tareas.size(); i++) {
            System.out.printf("%d) %s%n", i + 1, tareas.get(i));
        }
        System.out.println();
    }
}