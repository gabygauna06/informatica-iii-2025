package recursion.impl;

import recursion.app.CountDigits;
import recursion.app.ReverseString;
import recursion.app.SumAverage;
import recursion.app.GCD;
import recursion.app.ToBinary;
import recursion.app.Palindrome;
import recursion.app.Fibonacci;
import recursion.app.Contains;

import java.util.Arrays;
import java.util.Scanner;

/** Menú de consola para ejecutar los ejercicios de Recursión. */
public class RecursionMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        while (!salir) {
            imprimirMenu();
            System.out.print("Option / Opción: ");
            String op = sc.nextLine().trim();
            try {
                switch (op) {
                    case "1" -> {
                        System.out.print("Enter n > 0: ");
                        int n = Integer.parseInt(sc.nextLine().trim());
                        System.out.println("digits = " + CountDigits.countDigits(n) + "\n");
                    }
                    case "2" -> {
                        System.out.print("Enter string: ");
                        String s = sc.nextLine();
                        System.out.println("reverse = " + ReverseString.reverse(s) + "\n");
                    }
                    case "3" -> {
                        int[] a = leerArray(sc);
                        System.out.println("sum = " + SumAverage.sum(a));
                        if (a.length > 0) System.out.println("avg = " + SumAverage.average(a));
                        System.out.println();
                    }
                    case "4" -> {
                        System.out.print("a > 0: ");
                        int a = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("b > 0: ");
                        int b = Integer.parseInt(sc.nextLine().trim());
                        System.out.println("gcd = " + GCD.gcd(a, b) + "\n");
                    }
                    case "5" -> {
                        System.out.print("n >= 0: ");
                        int n = Integer.parseInt(sc.nextLine().trim());
                        System.out.println("binary = " + ToBinary.toBinary(n) + "\n");
                    }
                    case "6" -> {
                        System.out.print("Enter string: ");
                        String s = sc.nextLine();
                        System.out.println("isPalindrome = " + Palindrome.isPalindrome(s) + "\n");
                    }
                    case "7" -> {
                        System.out.print("n (0..92): ");
                        int n = Integer.parseInt(sc.nextLine().trim());
                        System.out.println("fibonacci = " + Fibonacci.fibonacci(n) + "\n");
                    }
                    case "8" -> {
                        int[] a = leerArray(sc);
                        System.out.print("target: ");
                        int t = Integer.parseInt(sc.nextLine().trim());
                        System.out.println("contains = " + Contains.contains(a, t) + "\n");
                    }
                    case "9" -> {
                        salir = true;
                        System.out.println("Bye / Hasta luego.");
                    }
                    default -> System.out.println("Invalid option / Opción inválida.\n");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number / Número inválido.\n");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage() + "\n");
            }
        }
        sc.close();
    }

    private static void imprimirMenu() {
        System.out.println("=== Recursion Menu ===");
        System.out.println("1) Count digits");
        System.out.println("2) Reverse string");
        System.out.println("3) Sum & Average (recursive)");
        System.out.println("4) GCD (Euclid)");
        System.out.println("5) To binary");
        System.out.println("6) Palindrome");
        System.out.println("7) Fibonacci (memoized)");
        System.out.println("8) Contains (linear search)");
        System.out.println("9) Exit");
    }

    private static int[] leerArray(Scanner sc) {
        System.out.print("Enter int array (comma-separated), e.g. 1,2,3 : ");
        String line = sc.nextLine().trim();
        if (line.isEmpty()) return new int[0];
        String[] parts = line.split(",");
        int[] a = new int[parts.length];
        for (int i = 0; i < parts.length; i++) a[i] = Integer.parseInt(parts[i].trim());
        System.out.println("array = " + Arrays.toString(a));
        return a;
    }
}
