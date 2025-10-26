# Lab 4 — Stack & Queue with Arrays (Java 21)
# Práctico 4 — Pila y Cola con Arreglos (Java 21)

---

## EN — Summary
Array-based implementations of:
- **Stack (LIFO)** — `push`, `pop`, `top`, `isEmpty`, `isFull`.
- **Queue (FIFO, circular buffer)** — `enqueue`, `dequeue`, `top`, `isEmpty`, `isFull`.
- **CircularOverwriteQueue** — circular queue that **overwrites the oldest** element when full (`offer`, `poll`).

Utilities/demos:
- Reverse a string with a stack.
- Bank queue simulation.
- Palindrome check using stack + queue.
- Undo/Redo with two stacks.
- Printer queue.
- Call-center queue with overwrite.

**Packages & classes**
- `stackqueue.app`: `ArrayStack<T>`, `ArrayQueue<T>`, `CircularOverwriteQueue<T>`, `StackQueueExercises`
- `stackqueue.impl`: `Main` (console menu)

---

## EN — How to run

### A) VS Code
1) Open the **repository root**.  
2) Make sure `src/main/java` is in the *Java Source Path*  
   (Explorer → right–click `src/main/java` → **Add Folder to Java Source Path**).  
3) Open `src/main/java/stackqueue/impl/Main.java` → click **Run**.

### B) Terminal (Git Bash / PowerShell)

**Compile only this module**
```bash
mkdir -p out
javac --release 21 -encoding UTF-8 -d out \
  src/main/java/stackqueue/app/*.java \
  src/main/java/stackqueue/impl/Main.java
java -cp out stackqueue.impl.Main
