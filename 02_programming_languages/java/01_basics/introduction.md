# Introduction to Java (Java 25 vs. Traditional Java)

## 1. Java Execution Model and Environment

Java is a general-purpose, statically typed, class-based programming language. It supports object-oriented programming, automatic memory management, multithreading, and a standard library for working with data, networking, files, dates, and more. Its portability comes from compiling source code into **bytecode** rather than directly into machine instructions for a single processor.

| Component | Purpose |
| --- | --- |
| **Java Development Kit (JDK)** | Development tools, including the `javac` compiler, the `java` launcher, and a runtime. |
| **Java Runtime Environment (JRE)** | Runtime components (JVM and supporting libraries) needed to run Java applications; modern JDK distributions include a runtime. |
| **Java Virtual Machine (JVM)** | Loads, verifies, and executes bytecode; implementations can interpret or JIT-compile it to native instructions. |
| **Java API** | Standard classes and methods available to applications. |

The same compatible bytecode can run on different operating systems that have appropriate Java runtimes, though native libraries, filesystem conventions, and Java version compatibility can still affect portability.

### 1.1 Compilation and Execution: Java 25 vs. Traditional Java

| Aspect | Java 25 | Traditional Java |
| --- | --- | --- |
| **Environment check** | `java --version` and `javac --version` | Standard JDK + JVM installation |
| **Two-step compile & run** | `javac Hello.java` → generates `Hello.class` → `java Hello` | `javac L01P01.java` → generates `L01P01.class` → `java L01P01` |
| **Single-step execution** | **Source-file mode**: `java Hello.java` compiles and runs directly | Not used; requires explicit `javac` compilation first |

```text
Traditional pipeline:
L01P01.java  →  javac L01P01.java  →  L01P01.class  →  java L01P01  →  JVM executes bytecode

Java 25 source-file mode:
Hello.java   →  java Hello.java    →  JVM compiles and executes directly
```

After modifying a source file when using the two-step workflow, always recompile with `javac` before running `java` again. Do not confuse `java Hello` (which launches a compiled `.class` file) with `java Hello.java` (which runs in Java 25 source-file mode).

---

## 2. Program Structure and Entry Point: Java 25 vs. Traditional Java

### 2.1 Side-by-Side Comparison

| Feature | Java 25 (Compact Source Style) | Traditional Java (Class-Based Style) |
| --- | --- | --- |
| **Class declaration** | Implicitly declared by a compact source file | Explicit `public class ClassName` matching the filename |
| **Entry point (`main`)** | Instance method `void main()` or `void main(String[] args)` | Static method `public static void main(String[] args)` |
| **Standard library access** | Many `java.base` packages accessible without explicit imports (explicit imports still recommended for clarity) | Explicit `import` statements required (e.g., `import java.util.Scanner;`) |
| **Console output** | `IO.print(...)`, `IO.println(...)`, `IO.println()` (`java.lang.IO`, no import needed) | `System.out.print(...)`, `System.out.println(...)`, `System.out.printf(...)` |
| **Console input** | `IO.readln()`, `IO.readln(prompt)` (reads a `String` line; `null` at EOF) | `Scanner` on `System.in` (`nextInt()`, `nextDouble()`, `nextLine()`) |
| **Statement terminator** | Semicolon `;` at the end of most simple statements; `{ }` delimit blocks | Semicolon `;` at the end of most simple statements; `{ }` delimit blocks |

### 2.2 Java 25: Compact Source Files and Instance `main`

In **Java 25**, a compact source file implicitly declares a class. The `main` method can be an instance method, and the launcher creates an instance automatically when required. Many standard-library packages from `java.base` are accessible without explicit imports in compact sources (note that this does not apply to all ordinary class-based source files, where explicit imports remain important for clarity).

**Minimal Java 25 Program (`Hello.java`)**:

```java
void main() {
    IO.println("Hello, Java!");
}
```

**Java 25 with Command-Line Arguments (`Main.java`)**:

Both Java 25 instance `main` methods and traditional `main` methods can accept `String[] args`. Arguments are always strings (not automatically numbers) and use zero-based array indices:

```java
void main(String[] args) {
    if (args.length > 0) {
        IO.println("First argument: " + args[0]);
    }
}
```

Running `java Main.java Tampere` outputs:

```text
First argument: Tampere
```

### 2.3 Traditional Java: Explicit Class and `public static void main`

In **Traditional Java**, every program must explicitly declare a top-level class whose name matches the `.java` filename, and execution always begins at `public static void main(String[] args)`.

**Traditional Hello World (`L01P01.java`)**:

```java
// L01P01.java
public class L01P01 {
    public static void main(String[] args) {
        System.out.print("Hello, World!!!");
    }
}
```

**Traditional Program with Line Separator (`Hello.java`)**:

```java
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
    }
}
```

* `class L01P01` / `class Hello`: Declares a class; a `public` top-level class must match the source filename.
* `public`: Controls accessibility.
* `static`: Indicates the method belongs to the class rather than an individual instance.
* `void`: Indicates the method does not return a value.
* `main`: The entry point recognized by the launcher.
* `String[] args`: Command-line arguments passed to the program.
* `System.out.print(...)` / `System.out.println(...)`: Prints a value (with `println` appending a line separator).
* `{ }`: Delimit code blocks; statements end with `;`.

---

## 3. Console Input and Output: Java 25 vs. Traditional Java

### 3.1 Java 25 Line-Oriented I/O (`java.lang.IO`)

`java.lang.IO` is available without an `import` statement in Java 25 and operates on standard input and output:

| Method | Result |
| --- | --- |
| `IO.print(value)` | Prints without adding a line separator |
| `IO.println(value)` | Prints and then adds a line separator |
| `IO.println()` | Prints just the line separator |
| `IO.readln()` | Reads a line as a `String` (`null` at EOF) |
| `IO.readln(prompt)` | Prints a prompt and reads one line |

**Java 25 Input and Output Example**:

```java
void main() {
    String name = IO.readln("Name: ");
    String input = IO.readln("Quantity: ");
    int quantity = Integer.parseInt(input);
    IO.println(name + " ordered " + quantity + " items.");
}
```

* `IO.readln` always returns text (`String`), not an integer.
* Parsing with `Integer.parseInt` can throw `NumberFormatException`, and end-of-input (`null`) should be handled where appropriate.
* Avoid mixing `IO` reads with other techniques reading `System.in` in the same process because of buffering.

### 3.2 Traditional Java I/O (`System.out` and `Scanner`)

Traditional Java uses `System.out` for console output and `java.util.Scanner` for reading input from `System.in`.

#### Printing Strings and Numbers

```java
public class PrintDemo {
    public static void main(String[] args) {
        System.out.print("Hello, World!!!");
        System.out.print(3);
        System.out.print(3.14);
        System.out.print(4E3);
    }
}
```

#### Formatted Output with `System.out.printf`

To print multiple values together or control decimal precision, Traditional Java uses `System.out.printf` with format specifiers (`%d` for integers, `%f` for floating-point numbers, `%.2f` for two decimal places):

```java
public class FormatDemo {
    public static void main(String[] args) {
        int a = 5;
        int b = 7;
        int c = a + b;
        System.out.printf("%d + %d = %d\n", a, b, c); // 5 + 7 = 12

        double x = 3.141592653589793238462;
        System.out.printf("%.2f", x);                  // 3.14
    }
}
```

#### Reading Numbers with `Scanner` (Same Line or Separate Lines)

`Scanner.nextInt()` and `Scanner.nextDouble()` automatically skip whitespace and newlines, so the same code works whether two numbers are entered on one line (`7 8` or `7.1 8.2`) or on two separate lines:

```java
import java.util.Scanner;

public class ReadNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Reading two integers
        int a, b;
        a = sc.nextInt();
        b = sc.nextInt();

        // Reading two floating-point numbers
        double x, y;
        x = sc.nextDouble();
        y = sc.nextDouble();
    }
}
```

#### Reading Lines with `Scanner.nextLine()`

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

`Scanner.nextLine()` reads an entire line, whereas `nextInt()` reads only an integer token and may leave the trailing line separator in the buffer for a subsequent `nextLine()`. A consistent strategy is to read complete lines and parse them (for example, with `Integer.parseInt`). See [Strings](../05_string/string.md), section 3.2, for the resulting empty-string bug and its fix.

---

## 4. Syntax, Comments, and Naming Conventions

### 4.1 Case Sensitivity and Identifier Rules

Java is **case-sensitive**: `count` and `Count` are distinct identifiers.

* **Allowed characters**: Letters, digits (after the first character), underscores (`_`), and dollar signs (`$`).
* **Forbidden**: Starting with a digit, whitespace, special characters (such as `-`), reserved keywords, and a single underscore `_` as an ordinary identifier.
* **Best practices**: Prefer descriptive names, avoid dollar signs, avoid ambiguous names such as `x1` for business data, use 4-space indentation, consistent braces, and readable line lengths (~80–100 characters).

**Valid Variable Naming and Usage**:

```java
int thisYear;
thisYear = 2018;
int yearOfBirth;
yearOfBirth = 1998;
int myAge;
myAge = thisYear - yearOfBirth;
```

**Invalid Variable Naming and Usage (Compile-Time Errors)**:

```java
int my age = 3;        // Invalid: contains whitespace
boolean 1styear = true; // Invalid: starts with a digit
int this-year = 2018;  // Invalid: contains a hyphen '-'
ans = 31;              // Invalid: variable 'ans' was not declared with a type
```

### 4.2 Standard Naming Conventions

| Item | Convention | Example |
| --- | --- | --- |
| **Class / record / enum** | `UpperCamelCase` | `CourseResult` |
| **Variable, method** | `lowerCamelCase` | `studentCount`, `calculateTotal()` |
| **Named constant** | `UPPER_SNAKE_CASE` | `MAX_COUNT` |
| **Package** | `lowercase` | `com.example.app` |

*(In general programming, `lower_case` with underscores like `my_age` is also seen in other languages, whereas Java standardly uses `lowerCamelCase` for variables.)*

### 4.3 Comments

```java
// A single-line comment
/* A comment spanning
   multiple lines. */
/** A Javadoc comment for a declaration. */
```

---

## 5. Variables, Data Types, and Type Inference

A **variable** occupies a region of memory (RAM) and has a declared type, a name, and—when readable—a value. Unlike dynamically typed languages, Java requires variables to be declared with a type before use.

**Java 25 Example**:

```java
int quantity;          // declaration
quantity = 4;          // assignment
int price = 7;         // declaration + initialization
int total = quantity * price;
IO.println(total);     // 28
```

**Traditional Java Example**:

```java
int a;
a = 9 + 2;
System.out.print(a);   // 11
```

Java divides types into **primitive types** (the variable holds the primitive value directly) and **reference types** (the variable holds a reference to an object, or `null`). Arrays, strings (`String`), classes, and records are reference types. A **string** (e.g., `"Hello, World!!!"`) is enclosed in double quotes (`""`) and is used to store sentences, paragraphs, names, addresses, or product names.

### 5.1 The Eight Primitive Types

Use `int` for ordinary whole numbers and `long` for values beyond the `int` range. Floating-point types approximate decimal fractions (`float` provides ~6–7 significant decimal digits; `double` provides ~15–16). Note that the bit/byte widths below describe the numeric formats rather than total JVM storage overhead.

| Type | Size | Range / Values | Example | Default Field/Array Value |
| --- | --- | --- | --- | --- |
| `byte` | 8 bits (1 byte) | −128 … 127 | `byte b = 100;` | `0` |
| `short` | 16 bits (2 bytes) | −32,768 … 32,767 | `short s = 30_000;` | `0` |
| `int` | 32 bits (4 bytes) | −2,147,483,648 … 2,147,483,647 (−2³¹ … 2³¹−1) | `int n = 1_000;` | `0` |
| `long` | 64 bits (8 bytes) | −9,223,372,036,854,775,808 … 9,223,372,036,854,775,807 (−2⁶³ … 2⁶³−1) | `long l = 3_000_000_000L;` | `0L` |
| `float` | 32 bits (4 bytes) | IEEE 754 single precision; ≈ 1.40 × 10⁻⁴⁵ … 3.40 × 10³⁸ | `float f = 2.5F;` | `0.0F` |
| `double` | 64 bits (8 bytes) | IEEE 754 double precision; ≈ 4.94 × 10⁻³²⁴ … 1.80 × 10³⁰⁸ | `double d = 2.5;` | `0.0` |
| `char` | 16 bits (2 bytes) | 0 … 65,535 (one UTF-16 code unit) | `char c = 'A';` | `'\u0000'` |
| `boolean` | Storage size not specified by language | `true`, `false` | `boolean ready = true;` | `false` |

**Important initialization rule**: Fields and array elements receive default values (reference fields and array elements default to `null`), whereas **local variables must be definitely assigned before being read**—a local `int n;` is not automatically initialized to zero.

#### Numeric and Character Literals

```java
long population = 8_000_000_000L;  // L selects a long literal
float ratio = 0.75f;               // f selects float
double temperature = -3.25;        // decimal literals are normally double
double scientific = 4E3;           // scientific notation: 4000.0 (also 2e2 = 200.0)
char initial = 'H';                // single quotes: char (1 UTF-16 code unit)
String name = "Hieu";              // double quotes: String object
boolean isReady = true;
```

Underscores improve numeric readability without changing the value. A `char` represents one UTF-16 code unit, not necessarily a complete Unicode character (supplementary characters occupy two units).

### 5.2 Type Inference with `var`

`var` lets the compiler infer a local variable's type from its initializer. The inferred type remains statically fixed (`var` is not a dynamic type):

```java
var count = 3;       // int
var label = "Java";  // String
var weight = 2.5;    // double
count = 8;           // valid
// count = "eight";  // invalid: incompatible type
```

In ordinary variable declarations, `var` is restricted to initialized local variables—not fields, ordinary method parameters, or return types. Forms such as `var x = null;` and `var x;` cannot infer a type. Write explicit types whenever doing so clarifies the intended contract.

---

## 6. Primitive Conversions, Casting, and Division

### 6.1 Widening Conversion

Widening conversions usually happen automatically:

```text
byte → short → int → long → float → double
char → int → long → float → double
```

```java
int items = 12;
double result = items;   // 12.0
```

Widening is not always precision-preserving: `int → float`, `long → float`, and `long → double` can lose low-order bits even though they are widening conversions.

### 6.2 Narrowing Conversion

Explicit casts use `(targetType)`:

```java
double x = 9.78;
int truncated = (int) x;         // 9 (towards zero)
long rounded = Math.round(x);    // 10
byte wrapped = (byte) 130;       // -126
```

A narrowing integral conversion may discard high-order bits; floating-point to integral conversion truncates toward zero with defined range and `NaN` handling. A cast does not validate that a value fits the intended domain—check ranges when data loss matters. `boolean` is not convertible to or from numeric primitives in ordinary Java casting.

### 6.3 Classic Division vs. Floor (Integer) Division and Arithmetic Promotion

Arithmetic on `byte`, `short`, or `char` usually promotes operands to `int`. In Java, the `/` operator behaves differently depending on operand types:

* **Floor (Integer) Division**: When both operands are integers (`9 / 2` or `7 / 2`), `/` performs integer division and truncates the fractional part (`4` and `3`).
* **Classic (Floating-Point) Division**: When at least one operand is a floating-point number (`9.0 / 2`, `9 / 2.0`, `1.0 * 9 / 2`, `9.0 / 2.0`, or `(double) a / b`), `/` performs floating-point division (`4.5` or `3.5`).

Always cast or multiply by `1.0` **before** division, not afterward: `(double) (a / b)` yields `3.0` because integer division already occurred.

**Java 25**:

```java
int a = 7;
int b = 2;
IO.println(a / b);           // 3
IO.println((double) a / b);  // 3.5
IO.println(a % b);           // 1
```

**Traditional Java**:

```java
System.out.print(9 / 2);         // 4 (integer division)
System.out.print(1.0 * 9 / 2);   // 4.5 (floating-point division)
System.out.print(9 % 2);         // 1
System.out.print(9.0 % 2.0);     // 1.0
```

---

## 7. Constants and `final` Variables

`final` prohibits reassignment after a variable has received its value. A blank `final` can be definitely assigned later, provided it is assigned once before use:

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

A `final` reference cannot point to another object, but the object it references might still be mutable—`final` does not guarantee deep immutability.

---

## 8. Operators and Precedence

| Category | Operators | Purpose |
| --- | --- | --- |
| **Arithmetic** | `+`, `-`, `*`, `/`, `%` | Addition, subtraction, multiplication, division, remainder |
| **Relational** | `<`, `>`, `<=`, `>=`, `==`, `!=` | Compare values (`boolean` result) |
| **Logical** | `&&`, `\|\|`, `!` | Boolean AND, OR, NOT |
| **Assignment** | `=`, `+=`, `-=`, `*=`, `/=`, `%=` | Store or update values |
| **Unary** | `+`, `-`, `++`, `--`, `!` | Operate on a single operand |
| **Conditional / ternary** | `condition ? yes : no` | Select one value |

* `=` assigns; `==` compares.
* Java does **not** have exponentiation (`**`) or floor-division (`//`) operators.
* Compound assignment (`a += b`, `a -= b`, `a *= b`, `a /= b`, `a %= b`) is equivalent to applying the binary operator and assigning back (with implicit conversion to the left-hand type).
* `a++` and `a--` increment or decrement by `1`. Prefer using increments as standalone statements rather than inside complex expressions with multiple side effects.

**Traditional Java Compound Assignment Example**:

```java
int a;
a = 10;
a += 2;
System.out.print(a); // 12
a -= 2;
System.out.print(a); // 10
a *= 2;
System.out.print(a); // 20
a /= 2;
System.out.print(a); // 10
a %= 2;
System.out.print(a); // 0
```

**Prefix vs. Postfix Increment/Decrement and Precedence**:

```java
int n = 10;
n += 3;                   // 13
n *= 2;                   // 26
n %= 5;                   // 1

int a = 5;
int p = ++a;              // a = 6, p = 6 (prefix)
int q = a++;              // q = 6, a = 7 (postfix)
int r = --a;              // a = 6, r = 6

int value = 2 + 3 * 4;            // 14
int grouped = (2 + 3) * 4;        // 20
int complex = 10 * (2 + 3) - 3;   // 47
boolean valid = value > 0 && value < 20;
String status = valid ? "ok" : "invalid";
```

Integer division or remainder by zero throws `ArithmeticException`, whereas floating-point division follows IEEE 754 and may produce infinity or `NaN`. Relevant precedence (highest first) includes: postfix, unary, multiplication/division/remainder, addition/subtraction, comparisons, equality, logical AND, logical OR, ternary, and assignment. Use parentheses to make grouping explicit.

---

## 9. Quick Reference

| Concept | Java 25 Syntax | Traditional Java Syntax |
| --- | --- | --- |
| **Program entry point** | `void main() { ... }` | `public class Main { public static void main(String[] args) { ... } }` |
| **Declare a variable** | `int n = 3;` | `int n = 3;` |
| **Infer local type** | `var n = 3;` | `var n = 3;` (local variables) |
| **Conversion / casting** | `double d = n;`, `int x = (int) d;` | `double d = n;`, `int x = (int) d;` |
| **Named constant** | `final int LIMIT = 10;` | `final int LIMIT = 10;` |
| **Print** | `IO.println(n);` / `IO.print(n);` | `System.out.println(n);` / `System.out.print(n);` |
| **Formatted print** | `System.out.printf("%.2f", x);` | `System.out.printf("%.2f", x);` |
| **Read input** | `IO.readln("Input: ");` | `Scanner sc = new Scanner(System.in);` (`sc.nextInt()`, `sc.nextLine()`) |
| **Parse text to int** | `Integer.parseInt(text)` | `Integer.parseInt(text)` |
| **Compile & launch** | `java Main.java` (or `javac Main.java` then `java Main`) | `javac Main.java`, then `java Main` |
