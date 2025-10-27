package heap.impl;

import heap.app.*;

import java.util.Arrays;
import java.util.Scanner;

/** Menú interactivo para correr los puntos 1..10 del práctico. */
public class HeapMenu {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            MinHeapInt min = new MinHeapInt(8);
            MaxHeapInt max = new MaxHeapInt(8);
            PacienteMinHeapQueue guardia = new PacienteMinHeapQueue(8);
            TaskAgenda agenda = new TaskAgenda(8);

            boolean exit = false;
            while (!exit) {
                menu();
                System.out.print("Opción: ");
                String op = sc.nextLine().trim();
                try {
                    switch (op) {
                        case "1" -> { // demo add/poll con 20,5,15,3,11
                            int[] vals = {20,5,15,3,11};
                            System.out.println("Insertando: " + Arrays.toString(vals));
                            for (int x : vals) { min.add(x); min.printTree(); }
                            System.out.println("Extracción en orden:");
                            while (!min.isEmpty()) System.out.println("poll -> " + min.poll());
                        }
                        case "2" -> { // percolateUp (mostrar swaps)
                            System.out.print("Valor a agregar: ");
                            int x = Integer.parseInt(sc.nextLine().trim());
                            min.add(x);
                        }
                        case "3" -> { // percolateDown (mostrar antes/después)
                            if (min.isEmpty()) System.out.println("(heap vacío)");
                            else System.out.println("poll -> " + min.poll());
                        }
                        case "4" -> min.printTree();
                        case "5" -> { // heapify
                            System.out.print("Arreglo (coma): ");
                            String[] parts = sc.nextLine().split(",");
                            int[] a = Arrays.stream(parts).map(String::trim).filter(s->!s.isEmpty()).mapToInt(Integer::parseInt).toArray();
                            MinHeapInt h2 = new MinHeapInt(a);
                            System.out.print("Resultado heapify: "); h2.printArray();
                            System.out.println("Árbol:"); h2.printTree();
                        }
                        case "6" -> { // heapsort
                            System.out.print("Arreglo (coma): ");
                            String[] p = sc.nextLine().split(",");
                            int[] a = Arrays.stream(p).map(String::trim).filter(s->!s.isEmpty()).mapToInt(Integer::parseInt).toArray();
                            System.out.print("Antes : "); HeapUtils.printArray(a);
                            HeapUtils.heapsort(a);
                            System.out.print("Después: "); HeapUtils.printArray(a);
                        }
                        case "7" -> { // MaxHeap demo
                            System.out.print("Arreglo para MaxHeap (coma): ");
                            String[] p = sc.nextLine().split(",");
                            int[] a = Arrays.stream(p).map(String::trim).filter(s->!s.isEmpty()).mapToInt(Integer::parseInt).toArray();
                            for (int x : a) max.add(x);
                            System.out.println("Extracción (desc):");
                            while (!max.isEmpty()) System.out.println("poll -> " + max.poll());
                        }
                        case "8" -> { // cola de pacientes
                            System.out.print("Paciente (Nombre,Prioridad 1..3): ");
                            String[] s = sc.nextLine().split(",");
                            guardia.ingresar(new Paciente(s[0].trim(), Integer.parseInt(s[1].trim())));
                            System.out.println("Ingresado.");
                        }
                        case "8b" -> { // atender
                            if (guardia.isEmpty()) System.out.println("(sin pacientes)");
                            else System.out.println("Atendido -> " + guardia.atender());
                        }
                        case "9" -> min.printArray(); // seguimiento interno
                        case "10" -> { // agenda de tareas
                            subMenuAgenda(sc, agenda);
                        }
                        case "0" -> { exit = true; System.out.println("Bye!"); }
                        default -> System.out.println("Opción inválida.\n");
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage() + "\n");
                }
            }
        }
    }

    private static void menu() {
        System.out.println("""
            === Binary Heap Lab Menu ===
            1) Demo MinHeap (add 20,5,15,3,11; luego poll en orden)
            2) MinHeap.add (muestra swaps percolateUp)
            3) MinHeap.poll (muestra arreglo antes/después)
            4) MinHeap.printTree
            5) Heapify desde arreglo (muestra pasos)
            6) Heapsort (asc) usando MinHeap
            7) MaxHeap demo (poll desc)
            8) Guardia: ingresar paciente (Nombre,Prioridad)
            8b) Guardia: atender siguiente
            9) MinHeap.printArray (seguimiento interno)
            10) Agenda de tareas (submenú)
            0) Salir
            """);
    }

    private static void subMenuAgenda(Scanner sc, TaskAgenda agenda) {
        boolean back = false;
        while (!back) {
            System.out.println("""
                -- Agenda --
                a) Agregar tarea (Descripcion,Prioridad>=1)
                p) Ver próxima (peek)
                c) Completar (poll)
                l) Listar todas en orden de prioridad
                b) Volver
                """);
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();
            try {
                switch (op) {
                    case "a" -> {
                        System.out.print("Descripcion,Prioridad: ");
                        String[] s = sc.nextLine().split(",");
                        agenda.agregar(new Tarea(s[0].trim(), Integer.parseInt(s[1].trim())));
                        System.out.println("OK.");
                    }
                    case "p" -> System.out.println("Próxima -> " + agenda.proxima());
                    case "c" -> System.out.println("Completada -> " + agenda.completar());
                    case "l" -> agenda.listarEnOrden();
                    case "b" -> back = true;
                    default -> System.out.println("Inválida.\n");
                }
            } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
        }
    }
}
