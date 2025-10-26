# Lab 2 — Recursion (Java 21)
# Práctico 2 — Recursión (Java 21)

---

## EN — Summary
This module implements 8 classic recursion exercises as pure functions (no loops where recursion is required) under `recursion.app`, plus a console menu under `recursion.impl.RecursionMenu`.

**Exercises**
1. **CountDigits** — count digits of a positive integer.
2. **ReverseString** — reverse a string recursively.
3. **SumAverage** — recursive array sum and average (average uses the recursive sum).
4. **GCD** — Euclid’s algorithm (`gcd(a,b)`), recursive.
5. **ToBinary** — convert non-negative integer to binary string.
6. **Palindrome** — check if a string is a palindrome (exact comparison).
7. **Fibonacci** — memoized Fibonacci (`0..92` fits in `long`).
8. **Contains** — recursive linear search in an array.

**Packages & classes**
- `recursion.app`: `CountDigits`, `ReverseString`, `SumAverage`, `GCD`, `ToBinary`, `Palindrome`, `Fibonacci`, `Contains`
- `recursion.impl`: `RecursionMenu` (console UI)

---

## EN — How to run

### A) VS Code
1) Open the **repository root**.  
2) Ensure `src/main/java` is in the *Java Source Path*  
   (Explorer → right-click `src/main/java` → **Add Folder to Java Source Path**).  
3) Open `src/main/java/recursion/impl/RecursionMenu.java` → click **Run**.

### B) Terminal (Git Bash / PowerShell)
From the **repo root**:

**Compile only the recursion module**
```bash
mkdir -p out
javac --release 21 -encoding UTF-8 -d out \
  src/main/java/recursion/app/*.java \
  src/main/java/recursion/impl/RecursionMenu.java
java -cp out recursion.impl.RecursionMenu
