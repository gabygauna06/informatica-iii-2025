package linkedlist.app;

/** Nodo simple para la demo del Ejercicio 1 (int + next). */
public class NodeInt {
    public int data;
    public NodeInt next;

    public NodeInt(int data) { this.data = data; }

    @Override public String toString() {
        StringBuilder sb = new StringBuilder();
        NodeInt curr = this;
        while (curr != null) {
            if (sb.length() > 0) sb.append(" -> ");
            sb.append(curr.data);
            curr = curr.next;
        }
        return sb.toString();
    }
}
