package linkedlist.impl;

import linkedlist.app.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            boolean exit = false;
            while (!exit) {
                menu();
                System.out.print("Option / Opción: ");
                String op = sc.nextLine().trim();
                try {
                    switch (op) {
                        case "1" -> demoNodos();
                        case "2" -> demoInsertarInicio();
                        case "3" -> demoInsertarFinal();
                        case "4" -> demoEliminarPorValor();
                        case "5" -> demoBuscar();
                        case "6" -> demoContar();
                        case "7" -> demoInvertir();
                        case "8" -> demoInsertarEnPos();
                        case "9" -> demoEliminarDuplicados();
                        case "10" -> demoRegistroAlumnos();
                        case "11" -> { exit = true; System.out.println("Bye / Hasta luego."); }
                        default -> System.out.println("Invalid option / Opción inválida.\n");
                    }
                } catch (RuntimeException e) {
                    System.out.println("Error: " + e.getMessage() + "\n");
                }
            }
        }
    }

    private static void menu() {
        System.out.println("""
            === Singly Linked List ===
            1) (E1) Crear 3 nodos (int) y enlazar
            2) (E2) Insertar al inicio
            3) (E3) Insertar al final
            4) (E4) Eliminar por valor
            5) (E5) Buscar un valor
            6) (E6) Contar elementos
            7) (E7) Invertir la lista
            8) (E8) Insertar en posición
            9) (E9) Eliminar duplicados
            10) (E10) Registro de alumnos
            11) Salir
            """);
    }

    // E1
    private static void demoNodos() {
        NodeInt n1 = new NodeInt(10);
        NodeInt n2 = new NodeInt(20);
        NodeInt n3 = new NodeInt(30);
        n1.next = n2; n2.next = n3;
        System.out.println("Lista manual: " + n1 + "\n");
    }

    // E2
    private static void demoInsertarInicio() {
        SinglyLinkedList<Integer> L = new SinglyLinkedList<>();
        L.insertFirst(10); L.insertFirst(20); L.insertFirst(30);
        System.out.println("Insertar inicio (30,20,10): " + L + "\n");
    }

    // E3
    private static void demoInsertarFinal() {
        SinglyLinkedList<Integer> L = new SinglyLinkedList<>();
        L.insertLast(1); L.insertLast(2); L.insertLast(3);
        System.out.println("Insertar final (1,2,3): " + L + "\n");
    }

    // E4
    private static void demoEliminarPorValor() {
        SinglyLinkedList<Integer> L = new SinglyLinkedList<>();
        L.insertLast(10); L.insertLast(20); L.insertLast(30); L.insertLast(40);
        System.out.println("Antes: " + L);
        L.removeFirstOccurrence(30);
        System.out.println("Después de eliminar 30: " + L + "\n");
    }

    // E5
    private static void demoBuscar() {
        SinglyLinkedList<Integer> L = new SinglyLinkedList<>();
        L.insertLast(5); L.insertLast(15); L.insertLast(25); L.insertLast(35);
        System.out.println("Lista: " + L);
        System.out.println("Buscar 25 -> " + L.contains(25));
        System.out.println("Buscar 100 -> " + L.contains(100) + "\n");
    }

    // E6
    private static void demoContar() {
        SinglyLinkedList<Integer> L = new SinglyLinkedList<>();
        for (int i = 1; i <= 5; i++) L.insertLast(i);
        System.out.println("Lista: " + L);
        System.out.println("Contar -> " + L.size() + "\n");
    }

    // E7
    private static void demoInvertir() {
        SinglyLinkedList<Integer> L = new SinglyLinkedList<>();
        L.insertLast(10); L.insertLast(20); L.insertLast(30); L.insertLast(40);
        System.out.println("Antes: " + L);
        L.reverse();
        System.out.println("Invertida: " + L + "\n");
    }

    // E8
    private static void demoInsertarEnPos() {
        SinglyLinkedList<Integer> L = new SinglyLinkedList<>();
        L.insertLast(1); L.insertLast(2); L.insertLast(4);
        System.out.println("Antes: " + L);
        L.insertAt(2, 3);
        System.out.println("Insertar 3 en pos 2: " + L + "\n");
    }

    // E9
    private static void demoEliminarDuplicados() {
        SinglyLinkedList<Integer> L = new SinglyLinkedList<>();
        L.insertLast(1); L.insertLast(2); L.insertLast(2); L.insertLast(3); L.insertLast(1);
        System.out.println("Antes: " + L);
        L.removeDuplicates();
        System.out.println("Sin duplicados: " + L + "\n");
    }

    // E10
    private static void demoRegistroAlumnos() {
        RegistroAlumnos reg = new RegistroAlumnos();
        reg.agregarAlumno("Ana", 101);
        reg.agregarAlumno("Juan", 102);
        reg.agregarAlumno("Carlos", 103);
        System.out.println("Registro: " + reg);
        System.out.println("Buscar legajo 102 -> " + reg.buscarAlumno(102));
        System.out.println("Eliminar legajo 101 -> " + reg.eliminarAlumno(101));
        System.out.println("Registro final: " + reg + "\n");
    }
}
