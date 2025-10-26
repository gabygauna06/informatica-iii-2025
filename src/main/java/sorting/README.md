# Lab 3 — Sorting: Pizzeria (Java 21)
# Práctico 3 — Ordenamiento: Pizzería (Java 21)

---

## EN — Summary
This module manages pizza orders and implements three in-place sorting algorithms on the same data:
- **Insertion sort** by **prep time** (stable).
- **Shell sort** by **total price** (gap halving; not stable).
- **Quick sort** by **customer name** (case-insensitive; not stable).

It includes CRUD operations (add/remove/update/list) and a simple **benchmark** to compare runtimes.

**Packages & classes**
- `sorting.app`: `Pedido`, `Pizzeria`, `Ordenador`, `TiempoOrdenamiento`
- `sorting.impl`: `Main` (console menu)

**Data contract (`Pedido`)**
- `cliente`: non-empty `String`
- `tiempoPrepMin`: `int >= 0`
- `precioTotal`: `double >= 0`
- `descripcion`: optional (may be empty)

---

## EN — How to run

### A) VS Code
1) Open the **repository root**.  
2) Ensure `src/main/java` is in the *Java Source Path*  
   (Explorer → right-click `src/main/java` → **Add Folder to Java Source Path**).  
3) Open `src/main/java/sorting/impl/Main.java` → click **Run**.

### B) Terminal (Git Bash / PowerShell)
From repo root:

**Compile only the sorting module**
```bash
mkdir -p out
javac --release 21 -encoding UTF-8 -d out \
  src/main/java/sorting/app/*.java \
  src/main/java/sorting/impl/Main.java
java -cp out sorting.impl.Main
