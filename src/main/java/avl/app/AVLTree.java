package avl.app;

/**
 * AVL genérico. Altura(null) = -1; hoja = 0.
 * Política: ignora duplicados (no inserta iguales).
 */
public class AVLTree<T extends Comparable<T>> {

    /* ===== Nodo ===== */
    private static final class Node<E> {
        E key;
        Node<E> left, right;
        int height; // -1 para null; 0 para hoja

        Node(E key) { this.key = key; this.height = 0; }
    }

    private Node<T> root;

    /* Contadores de rotaciones (para ejercicios y diagnóstico) */
    private int rotLL, rotRR, rotLR, rotRL;

    /* ===== API pública ===== */

    /** Inserta x (ignora duplicados). */
    public void insert(T x) { root = insertRec(root, x); }

    /** Elimina x si existe. */
    public void delete(T x) { root = deleteRec(root, x); }

    /** Busca x. */
    public boolean contains(T x) {
        Node<T> p = root;
        while (p != null) {
            int cmp = x.compareTo(p.key);
            if (cmp == 0) return true;
            p = (cmp < 0) ? p.left : p.right;
        }
        return false;
    }

    /** Limpia el árbol. */
    public void clear() { root = null; rotLL = rotRR = rotLR = rotRL = 0; }

    /** Imprime in-order. */
    public void printInOrder() { inOrder(root); System.out.println(); }

    /** Imprime pre-order. */
    public void printPreOrder() { preOrder(root); System.out.println(); }

    /** Imprime por niveles: valor(h,fe). */
    public void printLevelOrderWithHFEs() {
        if (root == null) { 
            System.out.println("(empty)"); 
            return; 
        }
        java.util.Queue<Node<T>> q = new java.util.ArrayDeque<>();
        q.add(root);
        int level = 0;
        System.out.print("Level 0: ");
        while (!q.isEmpty()) {
            int sz = q.size(); // cantidad de nodos en este nivel
            for (int i = 0; i < sz; i++) {
                Node<T> n = q.remove();
                int fe = balance(n);
                System.out.print(n.key + "(" + n.height + "," + fe + ") ");
                if (n.left != null)  q.add(n.left);
                if (n.right != null) q.add(n.right);
            }
            if (!q.isEmpty()) {
                level++;
                System.out.println();
                System.out.print("Level " + level + ": ");
            }
        }
        System.out.println();
    }


    /** Verifica AVL en una pasada; imprime altura y resultado. */
    public boolean checkAVL() {
        CheckInfo<T> ci = checkInfo(root);
        System.out.println("Height = " + ci.height + " | isAVL = " + ci.isAVL);
        return ci.isAVL;
    }

    /** Devuelve contadores de rotaciones [LL, RR, LR, RL, total]. */
    public int[] countRotations() {
        return new int[]{rotLL, rotRR, rotLR, rotRL, rotLL + rotRR + rotLR + rotRL};
    }

    /* ===== Recorridos ===== */

    private void inOrder(Node<T> n) {
        if (n == null) return;
        inOrder(n.left);
        System.out.print(n.key + " ");
        inOrder(n.right);
    }

    private void preOrder(Node<T> n) {
        if (n == null) return;
        System.out.print(n.key + " ");
        preOrder(n.left);
        preOrder(n.right);
    }

    /* ===== Inserción ===== */

    private Node<T> insertRec(Node<T> n, T x) {
        if (n == null) return new Node<>(x);
        int cmp = x.compareTo(n.key);
        if (cmp == 0) {
            return n; // duplicado: ignorar
        } else if (cmp < 0) {
            n.left = insertRec(n.left, x);
        } else {
            n.right = insertRec(n.right, x);
        }
        updateHeight(n);
        return rebalance(n, x);
    }

    /* ===== Eliminación ===== */

    private Node<T> deleteRec(Node<T> n, T x) {
        if (n == null) return null;
        int cmp = x.compareTo(n.key);
        if (cmp < 0) {
            n.left = deleteRec(n.left, x);
        } else if (cmp > 0) {
            n.right = deleteRec(n.right, x);
        } else {
            // borrar este nodo
            if (n.left == null || n.right == null) {
                n = (n.left != null) ? n.left : n.right; // puede quedar null
            } else {
                // dos hijos: sucesor
                Node<T> s = minNode(n.right);
                n.key = s.key;
                n.right = deleteRec(n.right, s.key);
            }
        }
        if (n == null) return null;
        updateHeight(n);
        return rebalanceAfterDeletion(n);
    }

    private Node<T> minNode(Node<T> n) {
        while (n.left != null) n = n.left;
        return n;
    }

    /* ===== Rebalanceo ===== */

    private Node<T> rebalance(Node<T> n, T insertedKey) {
        int bf = balance(n);
        if (bf > 1) { // pesado a izquierda
            if (insertedKey.compareTo(n.left.key) < 0) {
                // LL
                rotLL++;
                return rotateRight(n);
            } else {
                // LR
                rotLR++;
                n.left = rotateLeft(n.left);
                return rotateRight(n);
            }
        } else if (bf < -1) { // pesado a derecha
            if (insertedKey.compareTo(n.right.key) > 0) {
                // RR
                rotRR++;
                return rotateLeft(n);
            } else {
                // RL
                rotRL++;
                n.right = rotateRight(n.right);
                return rotateLeft(n);
            }
        }
        return n;
    }

    private Node<T> rebalanceAfterDeletion(Node<T> n) {
        int bf = balance(n);
        if (bf > 1) {
            if (balance(n.left) >= 0) { // LL
                rotLL++;
                return rotateRight(n);
            } else {                     // LR
                rotLR++;
                n.left = rotateLeft(n.left);
                return rotateRight(n);
            }
        } else if (bf < -1) {
            if (balance(n.right) <= 0) { // RR
                rotRR++;
                return rotateLeft(n);
            } else {                      // RL
                rotRL++;
                n.right = rotateRight(n.right);
                return rotateLeft(n);
            }
        }
        return n;
    }

    /* ===== Rotaciones ===== */

    private Node<T> rotateRight(Node<T> y) {
        Node<T> x = y.left;
        Node<T> t2 = x.right;
        // rotar
        x.right = y;
        y.left = t2;
        // alturas
        updateHeight(y);
        updateHeight(x);
        return x;
    }

    private Node<T> rotateLeft(Node<T> y) {
        Node<T> x = y.right;
        Node<T> t2 = x.left;
        // rotar
        x.left = y;
        y.right = t2;
        // alturas
        updateHeight(y);
        updateHeight(x);
        return x;
    }

    /* ===== Utilitarios ===== */

    private static int h(Node<?> n) { return (n == null) ? -1 : n.height; }

    private static int balance(Node<?> n) { return (n == null) ? 0 : h(n.left) - h(n.right); }

    private static void updateHeight(Node<?> n) {
        n.height = 1 + Math.max(h(n.left), h(n.right));
    }

    /* Check AVL en una pasada: devuelve ok, altura, min, max */
    private static final class CheckInfo<E extends Comparable<E>> {
        final boolean isAVL;
        final int height;
        final E min, max;
        CheckInfo(boolean ok, int h, E mn, E mx) { this.isAVL = ok; this.height = h; this.min = mn; this.max = mx; }
    }

    private CheckInfo<T> checkInfo(Node<T> n) {
        if (n == null) return new CheckInfo<>(true, -1, null, null);
        CheckInfo<T> L = checkInfo(n.left);
        CheckInfo<T> R = checkInfo(n.right);
        boolean orderOk = (L.max == null || L.max.compareTo(n.key) < 0) &&
                          (R.min == null || n.key.compareTo(R.min) < 0);
        boolean balOk = Math.abs(h(n.left) - h(n.right)) <= 1;
        boolean ok = L.isAVL && R.isAVL && orderOk && balOk;
        int height = 1 + Math.max(L.height, R.height);
        T mn = (L.min != null) ? L.min : n.key;
        T mx = (R.max != null) ? R.max : n.key;
        return new CheckInfo<>(ok, height, mn, mx);
    }
}
