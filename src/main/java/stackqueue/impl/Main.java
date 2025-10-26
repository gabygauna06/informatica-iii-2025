package stackqueue.impl;

import stackqueue.app.*;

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
                        case "1" -> demoStack();
                        case "2" -> demoQueue();
                        case "3" -> demoReverse(sc);
                        case "4" -> demoBankQueue();
                        case "5" -> demoPalindrome(sc);
                        case "6" -> demoUndoRedo();
                        case "7" -> demoPrinter();
                        case "8" -> demoCallCenter();
                        case "9" -> { exit = true; System.out.println("Bye / Hasta luego."); }
                        default  -> System.out.println("Invalid option / Opción inválida.\n");
                    }
                } catch (RuntimeException e) {
                    System.out.println("Error: " + e.getMessage() + "\n");
                }
            }
        }
    }

    private static void menu() {
        System.out.println("""
            === Stack & Queue with Arrays ===
            1) Stack demo (push 10,20,30,40; pop x2)
            2) Queue demo (enqueue 1..4; dequeue x1)
            3) Reverse string with Stack
            4) Bank turns with Queue
            5) Palindrome (Stack + Queue)
            6) Undo/Redo with two Stacks
            7) Printer queue
            8) Circular queue (overwrite) — call center
            9) Exit
            """);
    }

    // E1
    private static void demoStack() {
        ArrayStack<Integer> st = new ArrayStack<>(10);
        st.push(10); st.push(20); st.push(30); st.push(40);
        System.out.println("Stack after pushes: " + st);
        System.out.println("pop -> " + st.pop());
        System.out.println("pop -> " + st.pop());
        System.out.println("Stack now: " + st + "\n");
    }

    // E2
    private static void demoQueue() {
        ArrayQueue<Integer> q = new ArrayQueue<>(10);
        q.enqueue(1); q.enqueue(2); q.enqueue(3); q.enqueue(4);
        System.out.println("Queue after enqueues: " + q);
        System.out.println("dequeue -> " + q.dequeue());
        System.out.println("Queue now: " + q + "\n");
    }

    // E3
    private static void demoReverse(Scanner sc) {
        System.out.print("Enter text to reverse: ");
        String s = sc.nextLine();
        System.out.println("Reversed: " + StackQueueExercises.reverseWithStack(s) + "\n");
    }

    // E4
    private static void demoBankQueue() {
        ArrayQueue<String> q = new ArrayQueue<>(10);
        q.enqueue("Ana"); q.enqueue("Luis"); q.enqueue("Marta"); q.enqueue("Pedro");
        System.out.println("Queue before: " + q);
        System.out.println("Attended -> " + q.dequeue());
        System.out.println("Attended -> " + q.dequeue());
        System.out.println("Queue after: " + q + "\n");
    }

    // E5
    private static void demoPalindrome(Scanner sc) {
        System.out.print("Enter word: ");
        String s = sc.nextLine();
        boolean ok = StackQueueExercises.isPalindromeWithStackQueue(s);
        System.out.println("Palindrome? " + ok + "\n");
    }

    // E6
    private static void demoUndoRedo() {
        ArrayStack<String> undo = new ArrayStack<>(10);
        ArrayStack<String> redo = new ArrayStack<>(10);
        // simulate 5 actions
        pushAction(undo, "type 'H'"); pushAction(undo, "type 'i'");
        pushAction(undo, "delete last"); pushAction(undo, "paste 'Hello'");
        pushAction(undo, "bold on");
        System.out.println("Undo stack: " + undo + " | Redo: " + redo);

        // undo two
        move(undo, redo, "UNDO"); move(undo, redo, "UNDO");
        System.out.println("After 2 UNDO -> Undo: " + undo + " | Redo: " + redo);

        // redo one
        move(redo, undo, "REDO");
        System.out.println("After 1 REDO -> Undo: " + undo + " | Redo: " + redo + "\n");
    }
    private static void pushAction(ArrayStack<String> st, String act) { st.push(act); }
    private static void move(ArrayStack<String> from, ArrayStack<String> to, String verb) {
        String act = from.pop();
        to.push(act);
        System.out.println(verb + ": " + act);
    }

    // E7
    private static void demoPrinter() {
        ArrayQueue<String> q = new ArrayQueue<>(10);
        for (int i = 1; i <= 5; i++) q.enqueue("Doc" + i);
        System.out.println("Queue: " + q);
        System.out.println("Printing -> " + q.dequeue());
        System.out.println("Printing -> " + q.dequeue());
        System.out.println("Printing -> " + q.dequeue());
        System.out.println("Queue now: " + q + "\n");
    }

    // E8
    private static void demoCallCenter() {
        CircularOverwriteQueue<String> q = new CircularOverwriteQueue<>(5);
        for (int i = 1; i <= 8; i++) q.offer("Call" + i);
        System.out.println("Final circular queue (cap=5, overwrite): " + q + "\n");
    }
}
