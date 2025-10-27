package rbt.impl;

import rbt.app.RedBlackTree;

import java.util.Arrays;
import java.util.Scanner;

/** Menú para ejecutar los ítems 1-10 por teclado (sin tests automáticos). */
public class RBTMenu {
    public static void main(String[] args) {
        RedBlackTree<Integer, String> rbt = new RedBlackTree<>();
        try (Scanner sc = new Scanner(System.in)) {
            boolean exit = false;
            while (!exit) {
                printMenu();
                System.out.print("Opción: ");
                String op = sc.nextLine().trim();
                try {
                    switch (op) {
                        case "1" -> {
                            System.out.print("Clave a insertar (BST, sin balance): ");
                            int k = Integer.parseInt(sc.nextLine().trim());
                            rbt.insertBST(k, "v" + k);
                            System.out.println("OK.\n");
                        }
                        case "2" -> {
                            System.out.print("Claves separadas por coma (BST): ");
                            String s = sc.nextLine().trim();
                            if (!s.isEmpty()) Arrays.stream(s.split(","))
                                    .map(String::trim).filter(t -> !t.isEmpty())
                                    .mapToInt(Integer::parseInt)
                                    .forEach(x -> rbt.insertBST(x, "v" + x));
                            System.out.println("OK.\n");
                        }
                        case "3" -> {
                            System.out.print("Rotar IZQUIERDA en clave: ");
                            int k = Integer.parseInt(sc.nextLine().trim());
                            rbt.rotateLeftAt(k);
                            rbt.printLevelOrder();
                        }
                        case "4" -> {
                            System.out.print("Rotar DERECHA en clave: ");
                            int k = Integer.parseInt(sc.nextLine().trim());
                            rbt.rotateRightAt(k);
                            rbt.printLevelOrder();
                        }
                        case "5" -> {
                            System.out.print("Clasificar caso para clave z: ");
                            int z = Integer.parseInt(sc.nextLine().trim());
                            System.out.println("Caso = " + rbt.clasificar(z) + "\n");
                        }
                        case "6" -> {
                            System.out.print("Aplicar recoloreo (tío rojo) a z: ");
                            int z = Integer.parseInt(sc.nextLine().trim());
                            rbt.recolorearTioRojo(z);
                            rbt.printLevelOrder();
                        }
                        case "7" -> {
                            System.out.print("Fix rama IZQUIERDA (LL/LR) para z: ");
                            int z = Integer.parseInt(sc.nextLine().trim());
                            rbt.fixRamaIzquierda(z);
                            rbt.printLevelOrder();
                        }
                        case "8" -> {
                            System.out.print("Successor de clave: ");
                            int k = Integer.parseInt(sc.nextLine().trim());
                            System.out.println("successor = " + rbt.successorKey(k) + "\n");
                        }
                        case "9" -> {
                            System.out.print("Predecessor de clave: ");
                            int k = Integer.parseInt(sc.nextLine().trim());
                            System.out.println("predecessor = " + rbt.predecessorKey(k) + "\n");
                        }
                        case "10" -> {
                            System.out.print("Rango [a,b]: ");
                            String[] ab = sc.nextLine().trim().split(",");
                            int a = Integer.parseInt(ab[0].trim());
                            int b = Integer.parseInt(ab[1].trim());
                            System.out.println("keys = " + rbt.keysInRange(a, b) + "\n");
                        }
                        case "11" -> {
                            System.out.println("raizNegra=" + rbt.raizNegra() +
                                    " | sinRojoRojo=" + rbt.sinRojoRojo() +
                                    " | alturaNegra=" + rbt.alturaNegra() + "\n");
                        }
                        case "12" -> { System.out.print("InOrder: "); rbt.printInOrder(); }
                        case "13" -> { rbt.printLevelOrder(); }
                        case "14" -> { rbt.clear(); System.out.println("Árbol limpiado.\n"); }
                        case "0" -> { exit = true; System.out.println("Bye!"); }
                        default -> System.out.println("Opción inválida.\n");
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage() + "\n");
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("""
            === RBT — Ítems del Práctico ===
            1) insertBST(k) (rojo, sin balance)
            2) insertBST(k1,k2,...) por coma
            3) rotateLeftAt(k)
            4) rotateRightAt(k)
            5) clasificar(z) -> TIO_ROJO/LL/RR/LR/RL
            6) recolorearTioRojo(z)
            7) fixRamaIzquierda(z)   // sólo LL/LR (como pide el práctico)
            8) successor(k)
            9) predecessor(k)
           10) keysInRange[a,b]
           11) verificadores: raizNegra, sinRojoRojo, alturaNegra
           12) printInOrder
           13) printLevelOrder
           14) clear
            0) Exit
            """);
    }
}
