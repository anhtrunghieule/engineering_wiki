# Loop Statements in Java (Java 25 vs. Traditional Java)

## 1. Iteration Fundamentals

A **loop** repeatedly executes a block of code as long as its continuation condition evaluates to `true`. Loops enable data traversal, repeated user input, result accumulation, and automation without duplicating statements.

Every standard loop consists of four elements:
1. **Setup (Initialization)**: Prepares starting state before the loop begins.
2. **Continuation Condition**: A boolean expression evaluated to decide whether to continue.
3. **Body**: The statements executed on each iteration.
4. **Progress (Update)**: Modifies loop state (or reads new external input) so the loop can eventually terminate.

```text
Setup / Initialization  →  Evaluate Condition  ──(true)──▶  Execute Body  ──▶  Progress / Update
                                  │                                                   │
                               (false)                                                │
                                  ▼                                                   │
                      Statements Outside Loop ◀───────────────────────────────────────┘
```

Java provides three core loop constructs—`while`, `do...while`, and `for`—alongside the **enhanced `for` (`for-each`)** loop for arrays and iterable collections. It is essential to distinguish **pre-test** loops (`while`, `for`), which check the condition before running the body, from **post-test** loops (`do...while`), which run the body first and check the condition afterward.

---

## 2. `while` Loop (Pre-Test)

Use a `while` loop when the number of iterations is **not known in advance** or when the step size is not fixed.

```text
Statements Before Loop  →  Condition  ──(true)──▶  Body  ──┐
                              │                            │
                           (false)                         │
                              ▼                            │
                  Statements Outside Loop ◀────────────────┘
```

**Execution order**: Evaluate condition → if `true`, run body → return to condition. If the condition is `false` on the first check, the body executes **zero times**.

* **Syntax rules**: Enclose the body in `{ }`; do **not** put a semicolon `;` after `while (condition)` (doing so creates an empty loop body and often causes an infinite loop); indentation inside `{ }` is recommended for readability but not syntactically enforced by Java.

### 2.1 Java 25: Countdown and Sentinel-Controlled Input (`java.lang.IO`)

In **Java 25**, console output and line-oriented input use `IO.println(...)` and `IO.readln(...)`:

```java
// Countdown example (prints 3, 2, 1, Done on separate lines)
int remaining = 3;
while (remaining > 0) {
    IO.println(remaining);
    remaining--;
}
IO.println("Done");
```

Processing input until a sentinel value (`"quit"`) is entered:

```java
String line = IO.readln("Command: ");
while (line != null && !line.equalsIgnoreCase("quit")) {
    IO.println("Received: " + line);
    line = IO.readln("Command: ");
}
```

The sentinel marks termination, and reading the next input provides progress—without it, the condition never changes and the loop never terminates.

### 2.2 Traditional Java: Digit Extraction and Infinite-Loop Sentinel (`System.out` & `Scanner`)

In **Traditional Java**, console output uses `System.out.printf(...)` / `System.out.print(...)` and input uses `Scanner`:

```java
// Extract and print digits of n from right to left
while (n > 0) {
    int digit = n % 10;
    System.out.printf("%d ", digit);
    n = n / 10;
}
```

For sentinel-terminated input (for example, reading integers until `0` is encountered), traditional competitive-programming style often uses an explicit infinite loop with `break` (note `while (1 < 2)` or `while (true)`):

```java
import java.util.Scanner;

public class SentinelInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x;
        while (true) { // or while (1 < 2)
            x = sc.nextInt();
            if (x == 0) {
                break;
            }
            // Process x when x != 0
        }
    }
}
```

---

## 3. `do...while` Loop (Post-Test)

Use a `do...while` loop when the body must execute **at least once** before the condition is checked—such as menus or input-validation prompts.

```text
Body  →  Condition  ──(true)──▶  (repeat Body)
            │
         (false)
            ▼
Statements Outside Loop
```

**Execution order**: Run body → evaluate condition → repeat if `true`.

* **Syntax rules**:
  * Enclose the body in `{ }`.
  * A semicolon `;` **is required** at the end of `while (condition);`.
  * By convention, `} while (condition);` is written on the same line.

### 3.1 Java 25 Example

```java
int n = 0;
do {
    IO.println(n);
    n++;
} while (n < 3);
```

### 3.2 Traditional Java Example (Validating Positive Input)

```java
import java.util.Scanner;

public class ValidatePositive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            n = sc.nextInt();
        } while (n <= 0);
    }
}
```

---

## 4. `for` Loop (Traditional and Enhanced)

### 4.1 Traditional `for` Loop

Use a `for` loop when `begin`, `end`, and `step` are clearly defined.

```text
i = begin  →  Condition (i < end)  ──(true)──▶  Body  →  i += step  ──┐
                      │                                               │
                   (false)                                            │
                      ▼                                               │
          Statements Outside Loop ◀───────────────────────────────────┘
```

| Part | Example | When Executed |
| --- | --- | --- |
| **Initialization** | `int i = 0` | Once, before the first condition check |
| **Condition** | `i < 4` | Before each iteration |
| **Body** | `IO.println(i);` / `System.out.printf("%d ", i);` | Only if the condition is `true` |
| **Update** | `i++` | After normal body completion, before the next condition check |

A loop variable declared in the initialization is local to the loop. Do **not** place a semicolon `;` at the end of the `for (...)` header line.

#### Java 25 Examples

```java
// Forward traversal (prints 0, 1, 2, 3)
for (int i = 0; i < 4; i++) {
    IO.println(i);
}

// Reverse traversal (prints 4, 3, 2, 1)
for (int i = 4; i >= 1; i--) {
    IO.println(i);
}
```

For zero-based arrays, the canonical boundary is `i < array.length` because the last valid index is `array.length - 1`.

#### Traditional Java Examples and Flexible `for` Headers

In Java, a `for` header supports omitting any of its three components (`begin`, `end`, `step`)—provided **both semicolons `;` are kept**—and also supports multiple initializations or updates separated by commas:

```java
// Omitting initialization
int i = 5;
for (; i < 11; i++) {
    System.out.printf("%d ", i);
}

// Omitting condition (must break inside the body)
for (int j = 5;; j++) {
    if (j >= 11) {
        break;
    }
    System.out.printf("%d ", j);
}

// Omitting step (updated inside the body)
for (int k = 5; k < 11;) {
    System.out.printf("%d ", k);
    k++;
}

// Multiple initializations and multiple updates (prints 0 4 12 24 40 60 84 112 144 180)
for (int a = 1, b = 0; a < 11; a++, b += 2) {
    System.out.print(a * b + " ");
}
```

### 4.2 Enhanced `for` (`for-each`) Loop

The enhanced `for` loop iterates directly over arrays and iterable collections without tracking an index:

```java
// Java 25 (replace IO.println with System.out.println in Traditional Java)
int[] scores = {8, 9, 7};
for (int score : scores) {
    IO.println(score);
}
```

* Prefer enhanced `for` when the index is not needed.
* Assigning to the iteration variable (`score = 10;`) does **not** modify the underlying array element—use an indexed `for` loop to replace array elements.
* If the elements are mutable objects, modifying an object's fields through the iteration variable mutates that object.

---

## 5. Nested Loops

A loop can contain another loop. For rectangular or 2D data, the outer loop typically selects the row and the inner loop visits each column. Every time the outer loop starts a new iteration, the inner loop re-initializes from the beginning.

```java
// Java 25 (replace IO.println with System.out.println in Traditional Java)
for (int row = 0; row < 2; row++) {
    for (int col = 0; col < 3; col++) {
        IO.println(row + "," + col);
    }
}
```

This visits six `(row, col)` positions. For jagged or variable-length data, use the actual length of each row.

---

## 6. Controlling Loops: `break` and `continue`

### 6.1 `break`

An unlabeled `break` immediately terminates the **nearest enclosing loop** (or `switch`), and execution continues with the first statement after that loop. In nested loops, a plain `break` exits only the innermost loop.

**Java 25** (prints `3`, `6`):

```java
int[] values = {3, 6, 9, 12};
for (int n : values) {
    if (n == 9) {
        break;
    }
    IO.println(n);
}
```

**Traditional Java** (prints `1`):

```java
for (int i = 1; i < 10; i++) {
    if (i % 2 == 0) {
        break;
    }
    System.out.printf("%d ", i);
}
```

### 6.2 `continue`

`continue` skips the rest of the **current iteration** and jumps to the next step:
* In a `for` loop, it jumps to the **update** expression and then re-evaluates the condition.
* In a `while` loop, it jumps directly to the **condition** check. **Warning**: placing `continue` before the progress update in a `while` loop can cause an infinite loop.

**Java 25** (prints `1`, `3`, `5`):

```java
for (int i = 1; i <= 5; i++) {
    if (i % 2 == 0) {
        continue;
    }
    IO.println(i);
}
```

**Traditional Java** (prints `1 3 5 7 9`):

```java
for (int i = 1; i < 10; i++) {
    if (i % 2 == 0) {
        continue;
    }
    System.out.printf("%d ", i);
}
```

---

## 7. Core Loop Processing Techniques

The following seven patterns form the backbone of loop-based problem solving.

### 7.1 Reading a Sequence with a Known Count `n`

1. Read `n` (the number of items).
2. Use a `for` loop from `0` to `n - 1` to read each value `x`.

**Traditional Java (`Scanner`)**:

```java
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
for (int i = 0; i < n; i++) {
    int x = sc.nextInt();
    // Process x
}
```

**Java 25 (`IO.readln`)**:

```java
int n = Integer.parseInt(IO.readln());
for (int i = 0; i < n; i++) {
    int x = Integer.parseInt(IO.readln());
    // Process x
}
```

### 7.2 Reading a Sequence Until a Sentinel Value (e.g., `0`)

1. Use an infinite loop (`while (true)`).
2. Read `x`.
3. If `x == 0`, execute `break`; otherwise, process `x`.

```java
// Traditional Java (in Java 25, replace sc.nextInt() with Integer.parseInt(IO.readln()))
int x;
while (true) {
    x = sc.nextInt();
    if (x == 0) {
        break;
    }
    // Process x when x != 0
}
```

### 7.3 Accumulation (Sum, Count, and Average)

Declare and initialize accumulator variables **before** the loop in a scope that remains accessible after the loop finishes.

* **Sum pattern**: Initialize `ans = 0` (or `long ans = 0` to prevent overflow), then update `ans += x` on each iteration.
* **Count pattern**: Initialize `count = 0`, then increment `count++` whenever `x` satisfies a condition (for example, `if (x % 3 == 0) count++;`).
* **Average pattern**: Guard against division by zero when `count == 0`.

**Java 25 Example (Sum, Count, and Mean)**:

```java
int[] values = {4, 6, 8};
int sum = 0;
int count = 0;
for (int value : values) {
    sum += value;
    count++;
}
double mean = count == 0 ? 0.0 : (double) sum / count;
IO.println(mean); // 6.0
```

### 7.4 Sentinel Technique (*Lính Canh* — Finding Maximum / Minimum)

Initialize `max` to a value smaller than any valid input (and `min` to a value larger than any valid input), then update them whenever a more extreme value is read.

**Traditional Java (Find Maximum in a Sequence of Positive Numbers)**:

```java
int n = sc.nextInt();
int max = 0; // Safe sentinel when all inputs are positive
for (int i = 0; i < n; i++) {
    int x = sc.nextInt();
    if (x > max) {
        max = x;
    }
}
System.out.print(max);
```

### 7.5 Flag Technique (*Đặt Cờ Hiệu* — Universal vs. Existential Checks)

Use a `boolean flag` to verify whether **all** elements satisfy a property or whether **at least one** element satisfies a property:

* **Universal check ("All elements divisible by 3?")**:
  1. Assume `boolean flag = true;`.
  2. Inside the loop, look for a **counterexample** (`x % 3 != 0`). If found, set `flag = false;` and `break;`.
  3. After the loop, print `"YES"` if `flag` is `true`, otherwise `"NO"`.
* **Existential check ("At least one element divisible by 5?")**:
  1. Assume `boolean flag = false;`.
  2. Inside the loop, look for a **matching example** (`x % 5 == 0`). If found, set `flag = true;` (and optionally `break;`).

**Traditional Java (Universal Check — All Divisible by 3)**:

```java
int n = sc.nextInt();
boolean flag = true;
for (int i = 0; i < n; i++) {
    int x = sc.nextInt();
    if (x % 3 != 0) {
        flag = false;
        break;
    }
}
if (flag == true) {
    System.out.print("YES");
} else {
    System.out.print("NO");
}
```

---

## 8. Random Values and Intentional Infinite Loops

`Random.nextInt(bound)` returns a pseudo-random `int` from `0` (inclusive) to `bound` (exclusive), where `bound > 0`. To generate a number from `1` to `10`, use `random.nextInt(10) + 1`.

**Java 25** (compact source files make `Random` accessible via module import, though explicit `import java.util.Random;` also works):

```java
import java.util.Random;

void main() {
    Random random = new Random();
    while (true) {
        int value = random.nextInt(10) + 1;
        IO.println(value);
        if (value == 7) {
            break;
        }
    }
}
```

In **Traditional Java**, place this inside a `public class` with `public static void main(String[] args)` and replace `IO.println(value);` with `System.out.println(value);`. Note that `java.util.Random` is not suitable for security-sensitive randomness.

---

## 9. Avoiding Off-by-One and Infinite-Loop Bugs

### 9.1 Common Infinite Loop Pitfalls

Each of the following snippets causes an **unintended infinite loop**:

```java
// 1. Wrong update direction: i decreases instead of approaching 11
for (int i = 0; i < 11; i--) {
    System.out.printf("%d ", i);
}

// 2. Missing progress update inside while loop
int i = 0;
while (i < 11) {
    System.out.printf("%d ", i);
}

// 3. Stray semicolon after while(...) creates an empty loop body; i++ never runs
int j = 0;
while (j < 11); {
    System.out.printf("%d ", j);
    j++;
}
```

If an accidental infinite loop runs in a terminal, interrupt the process (typically `Ctrl+C`), then fix the condition or update statement.

### 9.2 Off-by-One Prevention Checklist

* Use `<` for zero-based array/sequence traversal (`i < length`), not `<= length`.
* Always verify **initialization**, **condition**, and **update** together.
* Test edge cases: `0` iterations, `1` iteration, the final allowed value, and the first rejected value.
* Avoid modifying the loop counter unintentionally inside the loop body.
* Prefer enhanced `for` when traversing arrays or collections without needing an index.

---

## 10. Quick Reference

| Loop / Construct | Condition Checked | Java 25 Style | Traditional Java Style | Typical Use |
| --- | --- | --- | --- | --- |
| **`while`** | Before body (pre-test) | `while (cond) { IO.println(...); }` | `while (cond) { System.out.println(...); }` | Unknown iteration count; sentinel loops |
| **`do...while`** | After body (post-test) | `do { ... } while (cond);` | `do { ... } while (cond);` | Menus; input validation (runs $\ge 1$ time) |
| **Traditional `for`** | Before body | `for (int i = 0; i < n; i++) { ... }` | `for (int i = 0; i < n; i++) { ... }` | Known bounds (`begin`, `end`, `step`) |
| **Enhanced `for`** | Iterator / array length | `for (int x : arr) { IO.println(x); }` | `for (int x : arr) { System.out.println(x); }` | Read-only sequence traversal |
| **`break`** | — | Exits nearest enclosing loop | Exits nearest enclosing loop | Early termination (e.g., sentinel `0`) |
| **`continue`** | — | Skips rest of current iteration | Skips rest of current iteration | Filtering out unwanted iterations |
