# Lab 7 — Red-Black Tree (Java 21)
# Práctico 7 — Árbol Roji-Negro (Java 21)

---

## EN — Summary
This module implements the **exact items requested by the lab** (1–10), focused on structure, rotations, BST insert (no full RB insert fix-up), case classification, red-uncle recoloring, **left-branch fix (LL/LR only)**, successor/predecessor, range traversal, and verifiers.

**Packages & classes**
- `rbt.app`: `RedBlackTree<K,V>` — Partial RBT aligned to the lab items.
- `rbt.impl`: `RBTMenu` — Console menu to run each item **interactively**.

**Scope (what’s included)**
- Sentinel **NIL** (black) and `root = NIL`.
- **Left/Right rotations**.
- **BST insert** (node created **red**), no balancing here.
- **Case classifier**: `TIO_ROJO`, `LL`, `RR`, `LR`, `RL`, `INDEFINIDO`.
- **Red-uncle recoloring** (continue from grandparent manually as per the lab).
- **Left-branch fix** (LL/LR only), with required recoloring.
- **Successor / Predecessor** and **in-order range [a,b]**.
- **Verifiers**: `raizNegra`, `sinRojoRojo`, `alturaNegra` (returns `-1` if inconsistent).

> Duplicates are **ignored** to preserve strict BST order.

---

## EN — How to run

### A) VS Code
1) Open the **repository root**.  
2) Ensure `src/main/java` is in the *Java Source Path*.  
3) Open `src/main/java/rbt/impl/RBTMenu.java` → click **Run**.

### B) Terminal (Git Bash / PowerShell)
From the **repo root**:

**Compile only this module**
```bash
mkdir -p out
javac --release 21 -encoding UTF-8 -d out \
  src/main/java/rbt/app/RedBlackTree.java \
  src/main/java/rbt/impl/RBTMenu.java
java -cp out rbt.impl.RBTMenu
