# Functions/Methods in Java (Java 25 vs. Traditional Java)

## 1. Motivation, Decomposition, and Built-in Functions

In Java, a **function** (officially called a **method**) is a named group of statements that performs a specific task. Unlike C++ or Python, Java does not have free-standing global functions—every method belongs to a class (though in **Java 25**, a compact source file declares that class implicitly).

### 1.1 Why Decompose Programs into Methods?

Writing an entire program inside `main()` creates two major problems as programs grow:

1. **Long, hard-to-read code**: Placing all logic in `main()` makes code difficult to follow and maintain. Separating logical sections with blank lines helps, and extracting cohesive tasks into methods makes each subprogram focused and readable.
2. **Code duplication**: For example, if you solve a prime-checking problem in one program and later need to sum all prime numbers less than `n` (such as `n = 6` → `2 + 3 + 5 = 10`), a `main()`-only approach forces you to rewrite or copy-paste the prime-checking logic and carefully rename variables. With a reusable `isPrime` method, you declare and define the logic **once** and call (invoke) it **many times** with different arguments.

```text
arg1 ──┐
arg2 ──┼──▶  Method f (code inside)  ──▶  return value
arg3 ──┘
```

### 1.2 Built-in Math Methods vs. User-Defined Methods

Java provides standard built-in methods in `java.lang.Math` (available without an explicit `import`):

* `Math.sin(x)` — trigonometric sine
* `Math.sqrt(x)` — square root
* `Math.pow(a, b)` — exponentiation ($a^b$)
* `Math.log(x)` — natural logarithm
* `Math.round(x)` — rounding to nearest integer

When built-in methods are not enough, you write **user-defined methods** in three conceptual steps:
1. **Declaration (prototype)**: Specify the method's name, return type, and parameters.
2. **Implementation (definition)**: Write the method body.
3. **Call (execution)**: Invoke the method by name with arguments.

---

## 2. Method Structure and Anatomy: Java 25 vs. Traditional Java

### 2.1 Version Comparison Summary

| Aspect | Java 25 (Compact Source Style) | Traditional Java (Class-Based Style) |
| --- | --- | --- |
| **Enclosing class** | Implicitly declared by the compact source file | Explicit `public class ClassName` (or `class`) |
| **Helper method modifiers** | Instance methods work directly without `static` (e.g., `int multiply(int a, int b)`) | Typically `static` so `main` can call them without an object (e.g., `public static int multiply(int a, int b)`) |
| **Entry point** | `void main()` | `public static void main(String[] args)` |
| **Console I/O** | `IO.println(...)`, `IO.readln(...)` | `System.out.print(...)` / `println(...)`, `Scanner` |
| **Multi-file organization** | Helper methods can live in separate classes and be called via `ClassName.method(...)` | Helper methods placed in a separate class (e.g., `Utilities.java`) and called via `Utilities.isPrime(n)` |

### 2.2 Java 25: Instance Methods in Compact Source Files

In **Java 25**, a compact source file implicitly defines a class, so helper methods can be written directly as instance methods alongside `void main()`:

```java
// Java 25 compact source file: Main.java
int multiply(int a, int b) {
    return a * b;
}

void main() {
    int result = multiply(5, 6);
    IO.println(result); // 30
}
```

### 2.3 Traditional Java: Explicit Class and `static` Methods

In **Traditional Java**, methods are declared inside an explicit class. Because `main` is `static`, helper methods called directly from `main` must also be `static`:

```java
// Classic class-based style: Main.java
import java.util.Scanner;

public class Main {
    public static int add(int num1, int num2) {
        int num3 = num1 + num2;
        return num3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = add(a, b);
        System.out.print(c);
    }
}
```

### 2.4 Anatomy of a Method Declaration

```java
private static double average(int total, int count) {
    return (double) total / count;
}
```

| Part | Example | Meaning |
| --- | --- | --- |
| **Access modifier** | `private` | Controls visibility |
| **Other modifier** | `static` | Belongs to the class, not an instance |
| **Return type** | `double` | Type of the returned result (`void` if none) |
| **Name** | `average` | Identifier used to invoke the method |
| **Parameters** | `int total, int count` | Typed inputs, separated by commas |
| **Body** | `{ ... }` | Statements executed when invoked |

* **Naming convention**: Follow variable naming rules (`lowerCamelCase`), and prefer **verbs** or action phrases (e.g., `findLargest`, `calculateTotal`, `isPrime`)—in contrast to variables, which generally use **nouns**.
* **Method signature**: For introductory non-generic methods, the signature consists of the **method name** and **ordered parameter types**—not the return type or parameter names.

### 2.5 Splitting Methods Across Multiple Files

In larger Java programs, reusable helper methods can be placed in a separate `.java` file as `public static` methods and invoked using `ClassName.methodName(...)`:

```java
// Utilities.java
public class Utilities {
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i < Math.sqrt(n) + 1; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
```

```java
// Solution.java (Traditional Java)
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean ans = Utilities.isPrime(n);
        if (ans) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
```

*(In Java 25, a compact source file can likewise call `Utilities.isPrime(n)` and print with `IO.println(...)`.)*

---

## 3. `void` Methods vs. Value-Returning Methods

### 3.1 `void` Methods

A `void` method does not return a value. It ends when execution reaches the closing brace `}` or an early `return;` statement:

```java
// Java 25
void printHeader(String title) {
    IO.println("=== " + title + " ===");
}
```

*(In Traditional Java, use `static void printHeader(String title)` with `System.out.println(...)`.)*

### 3.2 Value-Returning Methods

A value-returning method must declare its return type (such as `int`, `double`, `boolean`, or a class/array type) and return a compatible value on every normal completion path:

```java
boolean isPositive(int n) {
    return n > 0;
}
```

### 3.3 Parameters vs. Arguments

* **Parameter**: The variable declared in the method header (e.g., `int n`).
* **Argument**: The evaluated value supplied at the call site (e.g., `7`).

```java
// Java 25
void main() {
    printHeader("Inventory");
    boolean positive = isPositive(7);
    IO.println(positive);
}
```

If a method takes no parameters, use empty parentheses `()`. Return values can be assigned to variables, passed to another method, or used directly inside expressions.

### 3.4 Complete Examples: Prime Sum and Nearest Prime (Traditional Java)

**Sum of Primes Less Than `n`**:

```java
import java.util.Scanner;

public class PrimeSum {
    static boolean isPrime(int n) {
        boolean flag = true;
        if (n < 2) {
            flag = false;
        } else {
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    flag = false;
                }
            }
        }
        return flag;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i < n; i++) {
            if (isPrime(i)) {
                sum += i;
            }
        }
        System.out.println(sum);
    }
}
```

**Nearest Prime to `n`**:

```java
import java.util.Scanner;

public class NearestPrime {
    static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int n1 = n, n2 = n, ans = n;
        while (true) {
            if (isPrime(n1)) {
                ans = n1;
                break;
            } else {
                n1 -= 1;
            }
            if (isPrime(n2)) {
                ans = n2;
                break;
            } else {
                n2 += 1;
            }
        }
        System.out.print(ans);
    }
}
```

---

## 4. Access Modifiers and `static` vs. Instance

| Access Modifier | Same Class | Same Package | Subclass in Another Package | Other Package |
| --- | --- | --- | --- | --- |
| `public` | Yes | Yes | Yes | Yes (if declaring type/module is accessible) |
| `protected` | Yes | Yes | Yes (subject to protected-access rules) | No |
| *(none / package-private)* | Yes | Yes | No | No |
| `private` | Yes | No | No | No |

* Ordinary top-level classes can only be `public` or package-private.
* Start with the narrowest sensible access (e.g., `private` for internal helpers).
* `static` is independent of access control: a `static` method has no current instance (`this`) and operates on its arguments, static fields, or explicitly passed objects, whereas an instance method operates on a specific object instance.

---

## 5. Variable Scope and Java Language Constraints

**Scope** is the lexical region where a declared name is visible (related to, but distinct from, **lifetime**—how long storage exists).

### 5.1 Scope Levels

* **Class / member scope**: Fields and methods declared in a class are visible throughout its body in permitted contexts.
* **Method scope (local variables)**: Parameters and variables declared inside a method are local to that method and cannot be accessed outside it.
* **Loop scope**: A variable declared in a `for` initializer is scoped to that loop.
* **Block scope**: Declarations inside `{ ... }` cease to be visible after the closing brace.

```java
// Local variable isolation (Traditional Java)
public class ScopeDemo {
    static int add(int num1, int num2) {
        int num3 = num1 + num2;
        return num3;
    }

    public static void main(String[] args) {
        int a = 4;
        int b = 5;
        int c = add(a, b);
        // System.out.println(num1); // Compile-time error: cannot find symbol num1
        // System.out.println(num2); // Compile-time error: cannot find symbol num2
        // System.out.println(num3); // Compile-time error: cannot find symbol num3
        System.out.println(c);       // 9
    }
}
```

```java
// Class, method, loop, and block scopes (Java 25)
class Counter {
    private int count = 0;         // class/instance field (default-initialized to 0)

    void increment() {
        int step = 1;              // method-local
        for (int i = 0; i < 2; i++) {
            int amount = step;     // loop-local
            count += amount;
        }
        // i and amount are out of scope here.
        {
            int temporary = 3;     // block-local
            IO.println(temporary);
        }
        // temporary is out of scope here.
    }
}
```

Local variables must be **definitely assigned** before being read, whereas class fields receive default values.

### 5.2 Key Java Constraints Compared to C++ and Python

1. **No global variables**: Unlike C++ or Python, Java has **no global variables** declared outside all classes/methods. Shared state must be declared as fields (such as `static` fields) inside a class.
2. **No default parameter values**: Unlike C++ or Python, Java does **not** support default arguments in method headers (e.g., `int y = 2`). Instead, use **method overloading** to provide convenience variants.
3. **No multiple return values**: Unlike Python, Java does **not** allow a method to return multiple values directly at once. To return multiple values in Java, encapsulate them in a class, `record`, or array.

---

## 6. Parameter Passing: Pass-by-Value (Primitives vs. References)

Java **always passes arguments by value**. Every parameter receives a copy of the argument's value. However, the observable effect differs between **primitive types** (and immutable `String`) and **mutable reference types** (arrays, `ArrayList`, custom objects).

### 6.1 Primitive Parameters (Caller Variable Unchanged)

For primitives (`int`, `long`, `float`, `double`, `boolean`, `char`, etc.), the method receives a copy of the value. Modifying the parameter inside the method does **not** affect the caller's variable:

**Java 25**:

```java
void change(int n) {
    n = 99;
}

void main() {
    int original = 5;
    change(original);
    IO.println(original); // 5
}
```

**Traditional Java** (with `System.identityHashCode` illustrating value copy):

```java
public class L04 {
    static void f1(int a) {
        a = 5;
    }

    public static void main(String[] args) {
        int x = 10;
        f1(x);
        System.out.println(x); // 10 (unchanged)
    }
}
```

To update a primitive in the caller, return the new value and reassign it:

```java
int increased(int n) {
    return n + 1;
}

// Inside main:
int count = 5;
count = increased(count); // 6
```

### 6.2 Reference Parameters (Mutating Object vs. Reassigning Reference)

For reference types (`int[]`, `ArrayList`, or custom objects like `Product`), the copied value is a **reference** pointing to the same object in memory. Therefore:
* **Mutating the object's contents** (e.g., `a[0] = 5;`) **is visible** to the caller.
* **Reassigning the parameter itself** (e.g., `a = new int[] {100};`) only changes the local copy of the reference and does **not** affect the caller's variable.

**Traditional Java**:

```java
public class L04 {
    static void f2(int[] a) {
        a[0] = 5;
    }

    public static void main(String[] args) {
        int[] x = {1, 2, 3};
        f2(x);
        System.out.println(x[0]); // 5 (mutated through shared reference)
    }
}
```

**Java 25** (mutation vs. local reassignment):

```java
void update(int[] a) {
    a[0] = 50;             // mutates caller's array
    a = new int[] {100};   // only reassigns local reference
}

void main() {
    int[] numbers = {10, 20};
    update(numbers);
    IO.println(numbers[0]); // 50, not 100
}
```

---

## 7. Returning Arrays and Objects

Methods may return any reference type, including arrays and records:

```java
int[] createValues(int size) {
    if (size < 0) {
        throw new IllegalArgumentException("Negative size");
    }
    int[] values = new int[size];
    for (int i = 0; i < values.length; i++) {
        values[i] = i * 2;
    }
    return values;
}
```

Returning an existing array returns a reference to it rather than a deep copy; if a method must protect its internal state, return a copy instead.

---

## 8. Method Overloading

**Method overloading** allows multiple methods in the same class to share a name as long as their parameter lists differ in **number of parameters**, **parameter types**, or **type order**. Java resolves which overload to call at **compile time** (distinct from runtime *overriding*).

```java
// Traditional Java overloading example
public class OverloadDemo {
    public static int add(int x) {
        return x + 1;
    }

    public static int add(int x, int y) {
        return x * 10 + y;
    }

    public static double add(int x, double y) {
        return x + y;
    }

    public static void main(String[] args) {
        int x = 3;
        int y1 = 5;
        double y2 = 3.14;
        System.out.println(add(x));      // 4
        System.out.println(add(x, y1));  // 35
        System.out.println(add(x, y2));  // 6.14
    }
}
```

**Rules and Pitfalls**:
* Changing **only parameter names** (`add(int x)` vs. `add(int y)`) or **only the return type** (`int add(int x)` vs. `double add(int x)`) is a **compile-time error**, not overloading.
* Widening conversions can make multiple overloads applicable and cause **ambiguity**:

```java
void show(int a, float b) { }
void show(float a, int b) { }
// show(5, 6); // Compile-time error: reference to show is ambiguous
```

* Do not add a meaningless `boolean` parameter just to distinguish two overloads; give conceptually different operations distinct descriptive names.

---

## 9. Recursion (Introductory) and Javadoc

### 9.1 Recursion

A **recursive method** calls itself on a smaller or simpler subproblem until a **base case** is reached:

```java
long factorial(int n) {
    if (n < 0 || n > 20) {
        throw new IllegalArgumentException("n must be from 0 to 20");
    }
    if (n <= 1) {
        return 1L;
    }
    return n * factorial(n - 1);
}
```

```text
factorial(4)
  4 * factorial(3)
      3 * factorial(2)
          2 * factorial(1)
              1  (base case)
  = 24
```

* Each recursive call gets its own stack frame and parameters.
* A missing or unreachable base case exhausts the call stack and throws `StackOverflowError`.
* Simple counting problems are usually clearer with a loop, while nested structures naturally suit recursion. (The `n <= 20` guard prevents `long` overflow beyond $20!$.)

### 9.2 Javadoc Comments

Place a Javadoc comment (`/** ... */`) directly before a method declaration to document its contract, edge cases, and exceptions:

```java
/**
 * Computes the number of items per group.
 *
 * @param items the item count, non-negative
 * @param groups the number of groups, positive
 * @return the average number of items per group
 * @throws IllegalArgumentException if the arguments are invalid
 */
double itemsPerGroup(int items, int groups) {
    if (items < 0 || groups <= 0) {
        throw new IllegalArgumentException("Invalid counts");
    }
    return (double) items / groups;
}
```

* `@param`: describes an input parameter.
* `@return`: describes the returned result.
* `@throws`: documents exceptions thrown on invalid inputs.

---

## 10. Quick Reference

| Concept | Java 25 / General Syntax | Traditional Java Notes |
| --- | --- | --- |
| **No return value** | `void print() { ... }` | `static void print() { ... }` |
| **Return a value** | `int get() { return 1; }` | `static int get() { return 1; }` |
| **Pass parameters** | `double calculate(int n)` | Always pass-by-value (primitives copied; references share target object) |
| **Return an array** | `int[] create() { ... }` | Returns array reference (copy manually if protecting internal state) |
| **Method overloading** | Same name, different parameter count/types | Cannot differ only by return type or parameter names |
| **Multi-file helper** | `Utilities.isPrime(n)` | Place `public static` methods in `Utilities.java` |
| **Built-in math** | `Math.sqrt(n)`, `Math.pow(a, b)`, `Math.abs(x)` | Available automatically in `java.lang.Math` |
| **Recursion** | Base case + call on smaller subproblem | Guard against `StackOverflowError` and integer overflow |
