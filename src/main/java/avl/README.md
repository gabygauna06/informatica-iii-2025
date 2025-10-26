# Lab 6 — AVL Tree (Java 21)
# Práctico 6 — Árbol AVL (Java 21)

---

## EN — Summary
Interactive console app to practice **AVL** operations:
- Insert, delete, search
- In-order / pre-order / level-order printing (shows `value(height,balance)`)
- AVL check (`isAVL`) and **rotation counters** (LL, RR, LR, RL)
- Preloaded demo sequences (LL/RR, LR/RL, deletions)

**Packages & classes**
- `avl.app`: `AVLTree<T extends Comparable<T>>`
- `avl.impl`: `AVLMenu` (console menu)

**Design notes**
- `height(null) = -1` ⇒ leaf height `0`; balance factor `bf = h(left) - h(right)`.
- Duplicates are **ignored** on insert (policy: strict BST order).
- Deletion uses **in-order successor** for 2-child nodes and rebalances on the way up.

---

## EN — How to run

### A) VS Code
1) Open the **repository root**.  
2) Ensure `src/main/java` is in the *Java Source Path*  
   (Explorer → right-click `src/main/java` → **Add Folder to Java Source Path**).  
3) Open `src/main/java/avl/impl/AVLMenu.java` → click **Run**.

### B) Terminal (Git Bash / PowerShell)
From the **repo root**:

**Compile only the AVL module**
```bash
mkdir -p out
javac --release 21 -encoding UTF-8 -d out \
  src/main/java/avl/app/AVLTree.java \
  src/main/java/avl/impl/AVLMenu.java
java -cp out avl.impl.AVLMenu
