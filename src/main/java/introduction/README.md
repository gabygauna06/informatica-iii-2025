# Lab 1 — Introduction: Task Manager (Java 21)
# Práctico 1 — Introducción: Gestor de Tareas (Java 21)

---

## EN — Summary
Console-based personal task manager.

**Features**
- Add tasks (validates non-empty description).
- List all tasks.
- Mark task as **completed** (idempotent).
- Delete all **completed** tasks.

**Packages & classes**
- `introduction.app`: `Estado` (enum), `Tarea`, `GestorTareas`
- `introduction.impl`: `Main` (console menu)

**How to run**

> From the **repository root** (not inside `src`)

**VS Code**
1) Ensure `src/main/java` is in the Java Source Path  
   (Explorer → right-click `src/main/java` → **Add Folder to Java Source Path**).  
2) Open `src/main/java/introduction/impl/Main.java` → click **Run** above `main`.

**Terminal (Git Bash / PowerShell)**
```bash
mkdir -p out
javac --release 21 -encoding UTF-8 -d out \
  src/main/java/introduction/app/*.java \
  src/main/java/introduction/impl/Main.java
java -cp out introduction.impl.Main

