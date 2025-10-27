# Lab 8 — Binary Heap (Java 21)
# Práctico 8 — Montículo Binario (Java 21)

---

## EN — Summary
This module implements the lab’s required items using **array-based** heaps:
- **MinHeapInt**: `add`, `poll`, `peek`, `isEmpty`, with **percolateUp/Down**, `printTree()`, and `printArray()` tracing.
- **Heapify** (bottom-up) from an array, showing intermediate steps.
- **Heapsort** (ascending) via a MinHeap.
- **MaxHeapInt**: symmetric to MinHeap for descending extraction demo.
- **PacienteMinHeapQueue**: priority queue (1=high, 2=mid, 3=low).
- **TaskAgenda**: to-do agenda prioritized by smaller numbers first.
- **HeapMenu**: interactive console to run each item by keyboard (no prebuilt tests).

**Packages & classes**
- `heap.app`: `MinHeapInt`, `MaxHeapInt`, `HeapUtils`, `Paciente`, `PacienteMinHeapQueue`, `Tarea`, `TaskAgenda`
- `heap.impl`: `HeapMenu` (console menu)

---

## EN — How to run

### A) VS Code
1) Open the **repository root**.  
2) Ensure `src/main/java` is in the *Java Source Path*.  
3) Open `src/main/java/heap/impl/HeapMenu.java` → click **Run**.

### B) Terminal (Git Bash / PowerShell)
From the **repo root**:

**Compile only this module**
```bash
mkdir -p out
javac --release 21 -encoding UTF-8 -d out \
  src/main/java/heap/app/*.java \
  src/main/java/heap/impl/HeapMenu.java
java -cp out heap.impl.HeapMenu
