package linkedlist.app;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;

public class SinglyLinkedList<T> {

    private static final class Node<E> {
        E data; Node<E> next;
        Node(E data) { this.data = data; }
    }

    private Node<T> head;
    private int size;

    /** Inserta al inicio (O(1)). */
    public void insertFirst(T value) {
        checkValue(value);
        Node<T> n = new Node<>(value);
        n.next = head;
        head = n;
        size++;
    }

    /** Inserta al final (O(n)). */
    public void insertLast(T value) {
        checkValue(value);
        Node<T> n = new Node<>(value);
        if (head == null) { head = n; size++; return; }
        Node<T> curr = head;
        while (curr.next != null) curr = curr.next;
        curr.next = n;
        size++;
    }

    /** Elimina primera ocurrencia por equals (O(n)). */
    public boolean removeFirstOccurrence(T value) {
        checkValue(value);
        if (head == null) return false;
        if (Objects.equals(head.data, value)) { head = head.next; size--; return true; }
        Node<T> prev = head, curr = head.next;
        while (curr != null) {
            if (Objects.equals(curr.data, value)) {
                prev.next = curr.next; size--; return true;
            }
            prev = curr; curr = curr.next;
        }
        return false;
    }

    /** Busca por valor (O(n)). */
    public boolean contains(T value) {
        checkValue(value);
        Node<T> curr = head;
        while (curr != null) {
            if (Objects.equals(curr.data, value)) return true;
            curr = curr.next;
        }
        return false;
    }

    /** Tamaño en O(1). */
    public int size() { return size; }

    /** Invierte la lista in-place (O(n), O(1) extra). */
    public void reverse() {
        Node<T> prev = null, curr = head;
        while (curr != null) {
            Node<T> next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    /** Inserta en posición 0..size (O(n)). */
    public void insertAt(int pos, T value) {
        checkValue(value);
        if (pos < 0 || pos > size) throw new IndexOutOfBoundsException("pos fuera de rango");
        if (pos == 0) { insertFirst(value); return; }
        Node<T> prev = head;
        for (int i = 0; i < pos - 1; i++) prev = prev.next;
        Node<T> n = new Node<>(value);
        n.next = prev.next;
        prev.next = n;
        size++;
    }

    /** Elimina duplicados conservando la primera aparición. O(n) esperado con HashSet. */
    public void removeDuplicates() {
        Set<T> seen = new HashSet<>();
        Node<T> curr = head, prev = null;
        while (curr != null) {
            if (seen.contains(curr.data)) {
                prev.next = curr.next; size--;
            } else {
                seen.add(curr.data);
                prev = curr;
            }
            curr = curr.next;
        }
    }

    /** Encuentra el primer elemento que cumple el predicado o null. */
    public T findFirst(Predicate<? super T> p) {
        Node<T> curr = head;
        while (curr != null) {
            if (p.test(curr.data)) return curr.data;
            curr = curr.next;
        }
        return null;
    }

    /** Elimina la primera coincidencia por predicado; true si removió. */
    public boolean removeFirst(Predicate<? super T> p) {
        if (head == null) return false;
        if (p.test(head.data)) { head = head.next; size--; return true; }
        Node<T> prev = head, curr = head.next;
        while (curr != null) {
            if (p.test(curr.data)) { prev.next = curr.next; size--; return true; }
            prev = curr; curr = curr.next;
        }
        return false;
    }

    private void checkValue(T value) {
        if (value == null) throw new IllegalArgumentException("no se admiten null");
    }

    @Override public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> curr = head;
        while (curr != null) {
            if (sb.length() > 1) sb.append(" -> ");
            sb.append(curr.data);
            curr = curr.next;
        }
        return sb.append("]").toString();
    }
}
