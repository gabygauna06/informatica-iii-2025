# Lab 5 — Singly Linked List (Java 21)
# Práctico 5 — Lista Enlazada Simple (Java 21)

---

## EN — Summary
This module implements a generic **singly linked list** and demos covering the 10 required exercises.

**Packages & classes**
- `linkedlist.app`: `NodeInt` (E1 demo node), `SinglyLinkedList<T>`, `Alumno`, `RegistroAlumnos`
- `linkedlist.impl`: `Main` (console menu for all exercises)

**Key operations (`SinglyLinkedList<T>`)**
- `insertFirst(x)`, `insertLast(x)`
- `removeFirstOccurrence(x)`, `contains(x)`
- `size()`, `reverse()`
- `insertAt(pos, x)` (0..size)
- `removeDuplicates()` (uses `HashSet` for O(n) expected)
- `findFirst(Predicate)`, `removeFirst(Predicate)`

**Student registry (`RegistroAlumnos`)**
- `agregarAlumno(nombre, legajo)` (no duplicates by `legajo`)
- `buscarAlumno(legajo)`, `eliminarAlumno(legajo)`

---

## EN — How to run

### A) VS Code
1) Open the **repository root**.  
2) Ensure `src/main/java` is in the *Java Source Path*.  
3) Open `src/main/java/linkedlist/impl/Main.java` → click **Run**.

### B) Terminal (Git Bash / PowerShell)
From repo root:

**Compile only this module**
```bash
mkdir -p out
javac --release 21 -encoding UTF-8 -d out \
  src/main/java/linkedlist/app/*.java \
  src/main/java/linkedlist/impl/Main.java
java -cp out linkedlist.impl.Main
