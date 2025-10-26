package avl.impl;

import avl.app.AVLTree;

import java.util.Arrays;
import java.util.Scanner;

/** Menú interactivo para probar el AVL por teclado. */
public class AVLMenu {
    public static void main(String[] args) {
        AVLTree<Integer> avl = new AVLTree<>();
        try (Scanner sc = new Scanner(System.in)) {
            boolean exit = false;
            while (!exit) {
                printMenu();
                System.out.print("Option / Opción: ");
                String op = sc.nextLine().trim();
                try {
                    switch (op) {
                        case "1" -> {
                            System.out.print("Insert number: ");
                            int x = Integer.parseInt(sc.nextLine().trim());
                            avl.insert(x);
                            System.out.println("OK.\n");
                        }
                        case "2" -> {
                            System.out.print("Insert comma-separated numbers (e.g., 30,20,10): ");
                            String line = sc.nextLine().trim();
                            if (!line.isEmpty()) {
                                Arrays.stream(line.split(","))
                                      .map(String::trim)
                                      .filter(s -> !s.isEmpty())
                                      .mapToInt(Integer::parseInt)
                                      .forEach(avl::insert);
                            }
                            System.out.println("OK.\n");
                        }
                        case "3" -> {
                            System.out.print("Delete number: ");
                            int x = Integer.parseInt(sc.nextLine().trim());
                            avl.delete(x);
                            System.out.println("OK.\n");
                        }
                        case "4" -> {
                            System.out.print("Search number: ");
                            int x = Integer.parseInt(sc.nextLine().trim());
                            System.out.println("contains = " + avl.contains(x) + "\n");
                        }
                        case "5" -> { System.out.print("InOrder  : "); avl.printInOrder(); }
                        case "6" -> { System.out.print("PreOrder : "); avl.printPreOrder(); }
                        case "7" -> { avl.printLevelOrderWithHFEs(); System.out.println(); }
                        case "8" -> {
                            boolean ok = avl.checkAVL();
                            int[] c = avl.countRotations();
                            System.out.printf("Rotations -> LL=%d RR=%d LR=%d RL=%d | total=%d%n%n",
                                    c[0], c[1], c[2], c[3], c[4]);
                            if (!ok) System.out.println("WARNING: Not AVL!\n");
                        }
                        case "9" -> { avl.clear(); System.out.println("Tree cleared.\n"); }
                        case "10" -> { // atajos de ejercicios
                            System.out.println("Seq: 30,20,10,40,50,60 (LL/RR demo)");
                            for (int x : new int[]{30,20,10,40,50,60}) avl.insert(x);
                            avl.printLevelOrderWithHFEs();
                            System.out.println();
                        }
                        case "11" -> {
                            System.out.println("Seq: 30,10,20,40,35,37 (LR/RL demo)");
                            for (int x : new int[]{30,10,20,40,35,37}) avl.insert(x);
                            avl.printLevelOrderWithHFEs();
                            System.out.println();
                        }
                        case "12" -> { // eliminaciones del ejercicio
                            System.out.println("Insert base: 50,30,70,20,40,60,80,65,75");
                            for (int x : new int[]{50,30,70,20,40,60,80,65,75}) avl.insert(x);
                            avl.printLevelOrderWithHFEs();
                            System.out.println("Delete 20, then 70");
                            avl.delete(20); avl.printLevelOrderWithHFEs();
                            avl.delete(70); avl.printLevelOrderWithHFEs();
                            System.out.println();
                        }
                        case "0" -> { exit = true; System.out.println("Bye / Hasta luego."); }
                        default -> System.out.println("Invalid option / Opción inválida.\n");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number / Número inválido.\n");
                } catch (RuntimeException e) {
                    System.out.println("Error: " + e.getMessage() + "\n");
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("""
            === AVL Interactive Menu ===
            1) Insert one number
            2) Insert list (comma-separated)
            3) Delete number
            4) Search number
            5) Print In-Order
            6) Print Pre-Order
            7) Print Level-Order with (h, FE)
            8) Check AVL & show rotation counters
            9) Clear tree
           10) Demo: 30,20,10,40,50,60  (LL/RR)
           11) Demo: 30,10,20,40,35,37  (LR/RL)
           12) Demo: deletions from spec  (20, then 70)
            0) Exit
            """);
    }
}
