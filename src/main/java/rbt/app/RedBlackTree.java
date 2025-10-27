package rbt.app;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/** Red-Black Tree parcial para el práctico 7 (ítems 1-10). */
public class RedBlackTree<K extends Comparable<K>, V> {

    private static final boolean RED = true;
    private static final boolean BLACK = false;

    /* ===== Nodo y NIL (ítem 1) ===== */
    private final class RBNode {
        K key; 
        RBNode left, right, parent;
        boolean color; // true=RED, false=BLACK
        RBNode(K k, V v, boolean c) { key = k; color = c; }
    }

    private final RBNode NIL;  // centinela NEGRO único
    private RBNode root;

    public RedBlackTree() {
        NIL = new RBNode(null, null, BLACK);
        NIL.left = NIL.right = NIL.parent = NIL;
        root = NIL;
    }

    public void clear() { root = NIL; }

    /* ===== Búsquedas de apoyo ===== */
    private RBNode findNode(K key) {
        RBNode p = root;
        while (p != NIL) {
            int cmp = key.compareTo(p.key);
            if (cmp == 0) return p;
            p = (cmp < 0) ? p.left : p.right;
        }
        return NIL;
    }

    /* ===== Impresiones ===== */
    public void printInOrder() { inOrder(root); System.out.println(); }
    private void inOrder(RBNode n) {
        if (n == NIL) return;
        inOrder(n.left);
        System.out.print(n.key + ":" + (n.color == RED ? "R" : "B") + " ");
        inOrder(n.right);
    }
    public void printLevelOrder() {
        if (root == NIL) { System.out.println("(empty)"); return; }
        Queue<RBNode> q = new ArrayDeque<>();
        q.add(root);
        int level = 0;
        System.out.print("Level 0: ");
        while (!q.isEmpty()) {
            int sz = q.size();
            for (int i = 0; i < sz; i++) {
                RBNode n = q.remove();
                System.out.print(n.key + ":" + (n.color == RED ? "R" : "B") + " ");
                if (n.left != NIL) q.add(n.left);
                if (n.right != NIL) q.add(n.right);
            }
            if (!q.isEmpty()) { level++; System.out.println(); System.out.print("Level " + level + ": "); }
        }
        System.out.println();
    }

    /* ===== Rotaciones (ítems 2 y 3) ===== */
    public void rotateLeftAt(K key) {
        RBNode x = findNode(key);
        if (x == NIL) return;
        rotateLeft(x);
    }
    public void rotateRightAt(K key) {
        RBNode y = findNode(key);
        if (y == NIL) return;
        rotateRight(y);
    }

    private void rotateLeft(RBNode x) {
        RBNode y = x.right;
        if (y == NIL) return; // nada que rotar
        x.right = y.left;
        if (y.left != NIL) y.left.parent = x;
        y.parent = x.parent;
        if (x.parent == NIL) root = y;
        else if (x == x.parent.left) x.parent.left = y;
        else x.parent.right = y;
        y.left = x;
        x.parent = y;
    }

    private void rotateRight(RBNode y) {
        RBNode x = y.left;
        if (x == NIL) return;
        y.left = x.right;
        if (x.right != NIL) x.right.parent = y;
        x.parent = y.parent;
        if (y.parent == NIL) root = x;
        else if (y == y.parent.left) y.parent.left = x;
        else y.parent.right = x;
        x.right = y;
        y.parent = x;
    }

    /* ===== Inserción ABB sin balance (ítem 4) ===== */
    public K insertBST(K key, V val) {
        RBNode y = NIL, p = root;
        while (p != NIL) {
            y = p;
            int cmp = key.compareTo(p.key);
            if (cmp == 0) return p.key; // ignorar duplicados (orden estricto)
            p = (cmp < 0) ? p.left : p.right;
        }
        RBNode z = new RBNode(key, val, RED); // NUEVO ROJO
        z.left = z.right = z.parent = NIL;
        if (y == NIL) root = z;
        else if (key.compareTo(y.key) < 0) y.left = z;
        else y.right = z;
        z.parent = y;
        return z.key; // “devolver el nodo” (externamente devolvemos su clave)
    }

    /* ===== Clasificador de caso (ítem 5) ===== */
    public enum Caso { TIO_ROJO, LL, RR, LR, RL, INDEFINIDO }
    public Caso clasificar(K key) {
        RBNode z = findNode(key);
        if (z == NIL || z.parent == NIL || z.parent.parent == NIL) return Caso.INDEFINIDO;
        RBNode p = z.parent, g = p.parent;
        RBNode tio = (p == g.left) ? g.right : g.left;
        if (tio.color == RED) return Caso.TIO_ROJO;
        if (p == g.left) {
            if (z == p.left) return Caso.LL;
            else return Caso.LR;
        } else {
            if (z == p.right) return Caso.RR;
            else return Caso.RL;
        }
    }

    /* ===== Recoloreo por tío rojo (ítem 6) ===== */
    public void recolorearTioRojo(K key) {
        RBNode z = findNode(key);
        if (z == NIL || z.parent == NIL || z.parent.parent == NIL) return;
        RBNode p = z.parent, g = p.parent, tio = (p == g.left) ? g.right : g.left;
        if (tio.color == RED) {
            p.color = BLACK;
            tio.color = BLACK;
            g.color = RED;
            // “continuar desde g”: el usuario puede volver a clasificar(g.key) si quiere seguir
            if (g.parent == NIL) g.color = BLACK; // raíz negra por seguridad
        }
    }

    /* ===== Fix rama izquierda (ítem 7) ===== */
    public void fixRamaIzquierda(K key) {
        RBNode z = findNode(key);
        if (z == NIL || z.parent == NIL || z.parent.parent == NIL) return;
        RBNode p = z.parent, g = p.parent;
        // sólo se implementa el lado p == g.left, como pide el práctico
        if (p != g.left) return; // no hacer nada (lado derecho no solicitado)
        if (z == p.right) {
            // LR: primero rotación izquierda en p
            rotateLeft(p);
            // tras esto, z subió: el nuevo "hijo" a recolorear será z (p.parent)
            z = p.parent;
        } else {
            // LL: z ya es p.left (línea)
            // en este caso, z permanece como estaba
        }
        // En ambos (LL o LR convertido a LL) rotamos derecha en g
        rotateRight(g);
        // Recoloreo: nueva sub-raíz negra, g rojo
        RBNode nueva = (g.parent == NIL) ? root : g.parent; // tras rotateRight(g), el padre de g es la nueva sub-raíz
        if (nueva != NIL) {
            nueva.color = BLACK;
            g.color = RED;
            if (root == g) root = nueva; // seguridad
        }
        if (root != NIL) root.color = BLACK;
    }

    /* ===== Successor / Predecessor (ítem 8) ===== */
    public K successorKey(K key) {
        RBNode x = findNode(key);
        if (x == NIL) return null;
        RBNode s = successor(x);
        return (s == NIL) ? null : s.key;
    }
    public K predecessorKey(K key) {
        RBNode x = findNode(key);
        if (x == NIL) return null;
        RBNode p = predecessor(x);
        return (p == NIL) ? null : p.key;
    }
    private RBNode minimum(RBNode n) { while (n.left != NIL) n = n.left; return n; }
    private RBNode maximum(RBNode n) { while (n.right != NIL) n = n.right; return n; }
    private RBNode successor(RBNode x) {
        if (x.right != NIL) return minimum(x.right);
        RBNode y = x.parent;
        while (y != NIL && x == y.right) { x = y; y = y.parent; }
        return y;
    }
    private RBNode predecessor(RBNode x) {
        if (x.left != NIL) return maximum(x.left);
        RBNode y = x.parent;
        while (y != NIL && x == y.left) { x = y; y = y.parent; }
        return y;
    }

    /* ===== In-order acotado [a,b] (ítem 9) ===== */
    public List<K> keysInRange(K a, K b) {
        List<K> out = new ArrayList<>();
        rangeRec(root, a, b, out);
        return out;
    }
    private void rangeRec(RBNode n, K a, K b, List<K> out) {
        if (n == NIL) return;
        if (n.key.compareTo(a) > 0) rangeRec(n.left, a, b, out);
        if (n.key.compareTo(a) >= 0 && n.key.compareTo(b) <= 0) out.add(n.key);
        if (n.key.compareTo(b) < 0) rangeRec(n.right, a, b, out);
    }

    /* ===== Verificadores (ítem 10) ===== */
    public boolean raizNegra() { return root == NIL || root.color == BLACK; }

    public boolean sinRojoRojo() {
        return noRojoRojo(root);
    }
    private boolean noRojoRojo(RBNode n) {
        if (n == NIL) return true;
        if (n.color == RED && (n.left.color == RED || n.right.color == RED)) return false;
        return noRojoRojo(n.left) && noRojoRojo(n.right);
    }

    /** Retorna la black-height si es uniforme; si hay discrepancia, retorna -1. */
    public int alturaNegra() {
        int ref = alturaNegraRec(root);
        return ref;
    }
    private int alturaNegraRec(RBNode n) {
        if (n == NIL) return 1; // NIL cuenta como negro
        int li = alturaNegraRec(n.left);
        int ld = alturaNegraRec(n.right);
        if (li == -1 || ld == -1 || li != ld) return -1;
        return li + (n.color == BLACK ? 1 : 0);
    }
}
