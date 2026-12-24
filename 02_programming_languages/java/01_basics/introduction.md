# Introduction to Java (Java 25 vs. Traditional Java)

## 1. Java Execution Model and Environment

Java is a general-purpose, statically typed, class-based programming language. It supports object-oriented programming, automatic memory management, multithreading, and a standard library for working with data, networking, files, dates, and more. Its cross-platform portability comes from compiling source code into **bytecode** rather than directly into machine instructions for a single processor.

Four core components make up the Java platform and runtime ecosystem:

| Component | Purpose |
| --- | --- |
| **Java Development Kit (JDK)** | Development tools, including the compiler `javac`, the `java` launcher, and a runtime. |
| **Java Runtime Environment (JRE)** | The runtime components (JVM and supporting libraries) needed to execute Java applications; modern JDK distributions include a runtime. |
| **Java Virtual Machine (JVM)** | Loads, verifies, and executes bytecode; implementations can interpret or JIT-compile it to native instructions. |
| **Java API** | Standard classes and methods available to applications. |

In the standard compilation and execution pipeline, a `.java` source file is compiled into a `.class` bytecode file, which the JVM then executes:

```text
Hello.java  →  javac Hello.java  →  Hello.class  →  java Hello  →  JVM executes bytecode
```

The same compatible bytecode can run on different operating systems that have appropriate Java runtimes, though native libraries, filesystem conventions, and Java version compatibility can still affect portability. The TAMK PL1 course uses **Java 25**, including compact source files and instance `main` methods. You can verify the installed compiler and runtime versions with:

```bash
java --version
javac --version
```

---

## 2. Program Structure, I/O, and Execution: Java 25 vs. Traditional Java

Modern **Java 25** contrasts with **Traditional Java** across program entry points, console input/output, and how programs are launched. Understanding both forms is essential: Java 25 reduces boilerplate for beginners, whereas traditional class-based Java remains standard in existing codebases and many competitive programming or online judge environments.

### 2.1 Version Comparison Summary Table

The table below summarizes the key differences between Java 25 and Traditional Java.

| Feature | Java 25 (Compact Source Style) | Traditional Java (Class-Based Style) |
| --- | --- | --- |
| **Class declaration** | Implicitly declared by a compact source file | Explicit `public class ClassName` matching the filename |
| **Entry point (`main`)** | Instance method `void main()` or `void main(String[] args)` | Static method `public static void main(String[] args)` |
| **Standard library access** | Many `java.base` packages accessible without explicit imports (though explicit imports help clarity) | Explicit `import` statements required (e.g., `import java.util.Scanner;`) |
| **Console output** | `IO.print(...)`, `IO.println(...)`, `IO.println()` (`java.lang.IO`, no import needed) | `System.out.print(...)`, `System.out.println(...)` |
| **Console input** | `IO.readln()`, `IO.readln(prompt)` (reads a `String` line; `null` at EOF) | `Scanner` on `System.in` (`nextLine()`, `nextInt()`, etc.) |
| **Execution modes** | Two-step `javac` + `java`, or single-step source-file mode `java Hello.java` | Standard two-step `javac Hello.java` followed by `java Hello` |

The following two subsections examine each style in detail with complete illustrative code.

### 2.2 Java 25: Compact Source Files, Instance Main, and `java.lang.IO`

In **Java 25**, a compact source file implicitly declares a class, and the `main` method can be an instance method (the launcher creates an instance when required). Many standard-library packages from `java.base` are accessible without explicit imports in compact sources, though explicit imports remain useful for clarity and are still required in ordinary class-based source files.

A minimal Java 25 compact source file (`Hello.java`) looks like this:

```java
void main() {
    IO.println("Hello, Java!");
}
```

You can compile and run it in two steps (`javac Hello.java` then `java Hello`), or use **source-file mode** to compile and run directly in one command (do not confuse `java Hello`, which launches a compiled class, with `java Hello.java`, which runs in source-file mode):

```bash
java Hello.java
```

For console input and output, **Java 25** provides `java.lang.IO` without requiring an import. Its line-oriented methods operate on standard input and output:

| Method | Result |
| --- | --- |
| `IO.print(value)` | Prints without adding a line separator |
| `IO.println(value)` | Prints and then adds a line separator |
| `IO.println()` | Prints just the line separator |
| `IO.readln()` | Reads a line as a `String` (`null` at EOF) |
| `IO.readln(prompt)` | Prints a prompt and reads one line |

The following Java 25 example reads text input, parses an integer with `Integer.parseInt`, and prints a formatted message:

```java
void main() {
    String name = IO.readln("Name: ");
    String input = IO.readln("Quantity: ");
    int quantity = Integer.parseInt(input);
    IO.println(name + " ordered " + quantity + " items.");
}
```

Because `IO.readln` returns text rather than an integer, parsing can throw `NumberFormatException`, and end-of-input (`null`) should be handled where appropriate. Avoid mixing `IO` reads with other techniques reading `System.in` in the same process due to buffering.

Java 25 instance `main` methods can also accept command-line arguments via `String[] args`:

```java
void main(String[] args) {
    if (args.length > 0) {
        IO.println("First argument: " + args[0]);
    }
}
```

When saved as `Main.java` and executed with `java Main.java Tampere`, the output is `First argument: Tampere`. Command-line arguments are always strings (not automatically numbers) and use zero-based array indexing.

### 2.3 Traditional Java (Class-Based): Explicit Classes, `System.out`, and `Scanner`

In **Traditional Java**, every program must explicitly declare a top-level class and a `public static void main(String[] args)` entry point. The traditional `Hello.java` program is written as:

```java
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
    }
}
```

Each keyword and symbol in this traditional structure serves a specific role:

* `class Hello`: Names a class; a `public` top-level class must match the source filename.
* `public`: Controls accessibility.
* `static`: The method belongs to the class rather than an individual instance.
* `void`: The method does not return a value.
* `main`: The entry point recognized by the launcher.
* `String[] args`: Command-line arguments.
* `System.out.println(...)`: Prints a value followed by a line separator.
* `{ }`: Delimit blocks; most simple statements end with `;`.

Traditional Java is compiled and executed in two steps (after editing a source file, you must recompile before running the `.class` file again):

```bash
javac Hello.java
java Hello
```

For console input in Traditional Java, programs import `java.util.Scanner` and wrap `System.in`, writing output with `System.out`:

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.println("Hello, " + name);
    }
}
```

When using `Scanner`, `nextLine()` reads an entire line, whereas `nextInt()` reads only an integer token and may leave the trailing line separator in the buffer for a subsequent `nextLine()`. A consistent strategy is to read complete lines and parse them, just as with `IO.readln()`.

---

## 3. Core Java Language Fundamentals (Shared Across Versions)

The following language rules, data types, conversions, constants, and operators apply across Java versions. Where illustrative snippets use `IO.println(...)`, that output call is Java 25 syntax; in Traditional Java, replace `IO.println(...)` with `System.out.println(...)`.

### 3.1 Syntax, Comments, and Naming Conventions

Java is **case-sensitive**, meaning `count` and `Count` are distinct identifiers. Identifiers may use Java identifier characters—letters, digits after the first character, underscores, and dollar signs—while reserved keywords and a single underscore cannot be used as ordinary identifiers. Prefer descriptive names, avoid dollar signs, and never begin an identifier with a digit.

Standard naming conventions distinguish classes, variables, constants, and packages:

| Item | Convention | Example |
| --- | --- | --- |
| Class / record / enum | `UpperCamelCase` | `CourseResult` |
| Variable, method | `lowerCamelCase` | `studentCount`, `calculateTotal()` |
| Named constant | `UPPER_SNAKE_CASE` | `MAX_COUNT` |
| Package | `lowercase` | `com.example.app` |

Java supports three comment styles, and the course recommends four-space indentation, consistent braces, descriptive names (avoiding ambiguous identifiers like `x1` for business data), and readable line lengths of roughly 80–100 characters:

```java
// A single-line comment
/* A comment spanning
   multiple lines. */
/** A Javadoc comment for a declaration. */
```

### 3.2 Variables, Assignment, and Data Types

Every variable has a declared type, a name, and—when it can be read—a value. The type determines which values and operations are permitted (note that the snippet below uses Java 25's `IO.println`; use `System.out.println` in Traditional Java):

```java
int quantity;          // declaration
quantity = 4;          // assignment
int price = 7;         // declaration + initialization
int total = quantity * price;
IO.println(total);    // 28
```

Java divides types into **primitive types** (a variable holds a primitive value directly) and **reference types** (a variable holds a reference to an object, or `null`). Arrays, strings, classes, and records are reference types.

#### The Eight Primitive Types

Java defines eight primitive types with fixed value semantics. Use `int` for ordinary whole numbers and `long` for values outside the `int` range. Floating-point types approximate decimal fractions: `float` offers about 6–7 significant decimal digits, while `double` offers about 15–16. Note that the widths below describe numeric formats rather than total JVM storage overhead.

| Type | Value width | Range / values | Example | Default field/array value |
| --- | --- | --- | --- | --- |
| `byte` | 8 bits | −128 … 127 | `byte b = 100;` | `0` |
| `short` | 16 bits | −32,768 … 32,767 | `short s = 30_000;` | `0` |
| `int` | 32 bits | −2³¹ … 2³¹−1 | `int n = 1_000;` | `0` |
| `long` | 64 bits | −2⁶³ … 2⁶³−1 | `long l = 3_000_000_000L;` | `0L` |
| `float` | 32 bits | IEEE 754 single precision; max finite magnitude ≈ 3.4 × 10³⁸ | `float f = 2.5F;` | `0.0F` |
| `double` | 64 bits | IEEE 754 double precision; max finite magnitude ≈ 1.8 × 10³⁰⁸ | `double d = 2.5;` | `0.0` |
| `char` | 16 bits | 0 … 65,535 (one UTF-16 code unit) | `char c = 'A';` | `'\u0000'` |
| `boolean` | Language does not specify storage size | `true`, `false` | `boolean ready = true;` | `false` |

Fields and array elements receive default values (with reference fields and array elements defaulting to `null`), whereas **local variables must be definitely assigned before being read**—a local `int n;` is not automatically initialized to zero.

Underscores improve numeric literal readability without changing values, suffixes `L` and `f`/`F` select `long` and `float` literals respectively, single quotes denote a `char` (one UTF-16 code unit; supplementary Unicode characters take two units), and double quotes denote a `String` object:

```java
long population = 8_000_000_000L;  // L selects a long literal
float ratio = 0.75f;              // f selects float
double temperature = -3.25;       // decimal literals normally double
char initial = 'H';               // single quotes: char
String name = "Hieu";              // double quotes: String object
boolean isReady = true;
```

#### Type Inference with `var`

The `var` keyword lets the compiler infer a local variable's type from its initializer. The inferred type remains statically fixed—`var` is not a dynamic type:

```java
var count = 3;       // int
var label = "Java";  // String
var weight = 2.5;    // double
count = 8;           // valid
// count = "eight";  // invalid: incompatible type
```

In ordinary variable declarations, `var` is restricted to initialized local variables—not fields, ordinary method parameters, or return types. Forms such as `var x = null;` and `var x;` cannot infer a type. Write explicit types whenever doing so clarifies the intended contract.

### 3.3 Primitive Conversions, Casting, and Integer Division

Java distinguishes automatic widening conversions from explicit narrowing casts and arithmetic promotions.

#### Widening Conversion

Widening conversions usually happen automatically along these paths:

```text
byte → short → int → long → float → double
char → int → long → float → double
```

```java
int items = 12;
double result = items;   // 12.0
```

However, widening is not always precision-preserving: `int → float`, `long → float`, and `long → double` can lose low-order bits even though they are widening conversions.

#### Narrowing Conversion

Narrowing conversions require an explicit `(targetType)` cast:

```java
double x = 9.78;
int truncated = (int) x;         // 9 (towards zero)
long rounded = Math.round(x);   // 10
byte wrapped = (byte) 130;     // -126
```

A narrowing integral conversion may discard high-order bits, and floating-point to integral conversion truncates toward zero with defined range and `NaN` handling. A cast does not validate that a value fits the target domain, so check ranges when data loss matters. Additionally, `boolean` cannot be cast to or from numeric primitives in ordinary Java casting.

#### Arithmetic Promotion and Integer Division

Arithmetic on `byte`, `short`, or `char` usually promotes operands to `int`. When dividing integers, cast at least one operand *before* division—writing `(double) (a / b)` yields `3.0` because integer division already occurred (the snippet below uses Java 25's `IO.println`; use `System.out.println` in Traditional Java):

```java
int a = 7;
int b = 2;
IO.println(a / b);          // 3
IO.println((double) a / b); // 3.5
IO.println(a % b);          // 1
```

### 3.4 Constants and `final` Variables

The `final` modifier prevents reassignment after a variable receives its value. A blank `final` variable may be assigned later as long as it is definitely assigned once before use:

```java
final int MAX_ATTEMPTS = 3;
final int threshold;
threshold = 50;
// threshold = 60; // compile-time error
```

Replace unexplained literals ("magic numbers") with meaningful named constants. Inside a class, shared constants are commonly declared `static final`:

```java
class Config {
    static final int MAX_CONNECTIONS = 20;
}
```

Note that a `final` reference variable cannot be reassigned to point to a different object, but the referenced object itself may still be mutable—`final` does not guarantee deep immutability.

### 3.5 Operators and Precedence

Operators combine operands into expressions or update variables across six main categories:

| Category | Operators | Purpose |
| --- | --- | --- |
| **Arithmetic** | `+`, `-`, `*`, `/`, `%` | Addition, subtraction, multiplication, division, remainder |
| **Relational** | `<`, `>`, `<=`, `>=`, `==`, `!=` | Compare values (`boolean` result) |
| **Logical** | `&&`, `\|\|`, `!` | Boolean AND, OR, NOT |
| **Assignment** | `=`, `+=`, `-=`, `*=`, `/=`, `%=` | Store or update values |
| **Unary** | `+`, `-`, `++`, `--`, `!` | Operate on a single operand |
| **Conditional / ternary** | `condition ? yes : no` | Select one value |

Remember that `=` assigns while `==` compares. Compound assignment behaves similarly to applying the binary operator and assigning back (with an implicit conversion to the left-hand type). Prefer using increment/decrement operators as standalone statements rather than inside complex expressions with multiple side effects:

```java
int n = 10;
n += 3;                   // 13
n *= 2;                   // 26
n %= 5;                   // 1

int a = 5;
int p = ++a;              // a = 6, p = 6 (prefix)
int q = a++;              // q = 6, a = 7 (postfix)
int r = --a;              // a = 6, r = 6
```

Integer division or remainder by zero throws `ArithmeticException`, whereas floating-point division follows IEEE 754 and may produce infinity or `NaN`. Relevant operator precedence from highest to lowest includes: postfix, unary, multiplication/division/remainder, addition/subtraction, comparisons, equality, logical AND, logical OR, ternary, and assignment. Use parentheses to make grouping explicit:

```java
int value = 2 + 3 * 4;            // 14
int grouped = (2 + 3) * 4;        // 20
boolean valid = value > 0 && value < 20;
String status = valid ? "ok" : "invalid";
```

---

## 4. Quick Reference

The quick reference table below summarizes essential Java syntax, distinguishing Java 25 forms from Traditional Java where they differ.

| Concept | Java 25 Syntax | Traditional Java Syntax |
| --- | --- | --- |
| **Declare a variable** | `int n = 3;` | `int n = 3;` |
| **Infer local type** | `var n = 3;` | `var n = 3;` (local variables) |
| **Conversion** | `double d = n;`, `int x = (int) d;` | `double d = n;`, `int x = (int) d;` |
| **Named constant** | `final int LIMIT = 10;` | `final int LIMIT = 10;` |
| **Print** | `IO.println(n);` | `System.out.println(n);` |
| **Read** | `IO.readln("Input: ");` | `Scanner` (`input.nextLine()`) |
| **Parse** | `Integer.parseInt(text)` | `Integer.parseInt(text)` |
| **Launch** | `java Main.java` (or `javac` + `java`) | `javac Main.java`, then `java Main` |

### Sources

* **TAMK PL1**: Hello Java; Variables, Types and Operators; Loops — IO quick reference; Strings — console IO; Arrays — arguments.
* **Java 25 Documentation**: Oracle Java 25 Compact Source Files and Instance Main Methods guide; `java.lang.IO` API; Java Language Specification (JLS) §4 and §5.
