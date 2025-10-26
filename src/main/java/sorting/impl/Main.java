package sorting.impl;

import sorting.app.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Pizzeria pz = new Pizzeria();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        while (!salir) {
            menu();
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();
            try {
                switch (op) {
                    case "1" -> agregar(sc, pz);
                    case "2" -> eliminar(sc, pz);
                    case "3" -> actualizar(sc, pz);
                    case "4" -> listar(pz);
                    case "5" -> { pz.ordenarPorTiempo();
                                  System.out.println("Ordenado por TIEMPO (inserción).\n"); }
                    case "6" -> { pz.ordenarPorPrecio();
                                  System.out.println("Ordenado por PRECIO (shellsort).\n"); }
                    case "7" -> { pz.ordenarPorNombre();
                                  System.out.println("Ordenado por NOMBRE (quicksort).\n"); }
                    case "8" -> benchmark(sc);
                    case "9" -> { salir = true; System.out.println("Bye!"); }
                    default -> System.out.println("Opción inválida.\n");
                }
            } catch (IllegalArgumentException e) {   // <-- alcanza: NumberFormatException es subclase
                System.out.println("Error: " + e.getMessage() + "\n");
            }
        }
        sc.close();
    }

    private static void menu() {
        System.out.println("""
            === Pizzería — Gestión de Pedidos ===
            1) Agregar pedido
            2) Eliminar pedido (por índice)
            3) Actualizar (tiempo/precio)
            4) Listar pedidos
            5) Ordenar por TIEMPO (Inserción)
            6) Ordenar por PRECIO (Shellsort)
            7) Ordenar por NOMBRE (Quicksort)
            8) Benchmark (100/1000/10000)
            9) Salir
            """);
    }

    private static void agregar(Scanner sc, Pizzeria pz) {
        System.out.print("Cliente: ");
        String cliente = sc.nextLine();
        System.out.print("Tiempo prep (min >= 0): ");
        int t = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Precio total ($ >= 0): ");
        double p = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Descripción (opcional): ");
        String d = sc.nextLine();
        pz.agregarPedido(cliente, t, p, d);
        System.out.println("OK.\n");
    }

    private static void eliminar(Scanner sc, Pizzeria pz) {
        listar(pz);
        System.out.print("Índice a eliminar: ");
        int idx = Integer.parseInt(sc.nextLine().trim());
        System.out.println(pz.eliminarPedido(idx) ? "Eliminado.\n" : "Índice inválido.\n");
    }

    private static void actualizar(Scanner sc, Pizzeria pz) {
        listar(pz);
        System.out.print("Índice a actualizar: ");
        int idx = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nuevo tiempo (enter para no cambiar): ");
        String st = sc.nextLine().trim();
        Integer nt = st.isEmpty() ? null : Integer.parseInt(st);
        System.out.print("Nuevo precio (enter para no cambiar): ");
        String sp = sc.nextLine().trim();
        Double np = sp.isEmpty() ? null : Double.parseDouble(sp);
        System.out.println(pz.actualizarPedido(idx, nt, np) ? "Actualizado.\n" : "Índice inválido.\n");
    }

    private static void listar(Pizzeria pz) {
        List<Pedido> xs = pz.verPedidos();
        if (xs.isEmpty()) { System.out.println("(sin pedidos)\n"); return; }
        for (int i = 0; i < xs.size(); i++) {
            System.out.printf("[%d] %s%n", i, xs.get(i));
        }
        System.out.println();
    }

    private static void benchmark(Scanner sc) {
        int[] tamaños = {100, 1000, 10000};
        long seed = 42L;
        System.out.println("== Benchmark (ns) ==");
        for (int n : tamaños) {
            var base = TiempoOrdenamiento.generarPedidos(n, seed);
            var a1 = new ArrayList<>(base);
            var a2 = new ArrayList<>(base);
            var a3 = new ArrayList<>(base);
            long t1 = TiempoOrdenamiento.medirNanos(() -> Ordenador.ordenarPorTiempoInsercion(a1));
            long t2 = TiempoOrdenamiento.medirNanos(() -> Ordenador.ordenarPorPrecioShell(a2));
            long t3 = TiempoOrdenamiento.medirNanos(() -> Ordenador.ordenarPorNombreQuick(a3));
            System.out.printf("n=%-6d inserción=%-12d shell=%-12d quick=%-12d%n", n, t1, t2, t3);
        }
        System.out.println();
    }
}
