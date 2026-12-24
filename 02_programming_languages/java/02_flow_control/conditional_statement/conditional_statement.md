# Conditional Statements in Java (Java 25 vs. Traditional Java)

## 1. Conditional Logic, Boolean Expressions, and Operators

A program normally executes statements sequentially from top to bottom. **Selection** allows a program to choose an execution path based on a condition:

```text
values → relational operators → boolean expressions → conditional statement → selected path
```

### 1.1 Relational Operators and `boolean` Expressions

Boolean expressions are formed using relational (comparison) operators. In Java, every comparison returns a `boolean` value (`true` or `false`).

| Operator | Meaning | Example |
| --- | --- | --- |
| `==` | Equality | `4 == 4` → `true` |
| `!=` | Inequality | `4 != 2` → `true` |
| `>` | Greater than | `4 > 2` → `true` |
| `<` | Less than | `4 < 2` → `false` |
| `>=` | Greater than or equal | `4 >= 4` → `true` |
| `<=` | Less than or equal | `4 <= 3` → `false` |

> **Java Requirement:** A condition in Java must evaluate strictly to a `boolean`. Unlike C++ or Python, numeric values cannot be used as conditions—writing `if (1)` is a compile-time error in Java.

**Traditional Java Example (`System.out.println`)**:

```java
int a = 10;
int b = 2;
System.out.println(a == b);      // false
System.out.println(a != b);      // true
System.out.println(a < b);       // false
System.out.println(a <= b);      // false
System.out.println(a > b);       // true
System.out.println(a >= b);      // true
System.out.println(a % 2 == 0);  // true
```

*(In **Java 25** compact source files, replace `System.out.println(...)` with `IO.println(...)`.)*

### 1.2 Logical Operators and Truth Tables

Logical operators combine or negate `boolean` expressions:

* **`&&` (Logical AND)**: Returns `true` only if both operands are `true`; otherwise `false`.
* **`||` (Logical OR)**: Returns `true` if at least one operand is `true`; returns `false` only if both are `false`.
* **`!` (Logical NOT)**: Inverts a boolean value (`!true` → `false`, `!false` → `true`).

| `A` | `B` | `A && B` (AND) | `A \|\| B` (OR) | `!A` (NOT) |
| --- | --- | --- | --- | --- |
| `false` | `false` | `false` | `false` | `true` |
| `false` | `true` | `false` | `true` | `true` |
| `true` | `false` | `false` | `true` | `false` |
| `true` | `true` | `true` | `true` | `false` |

**Traditional Java Example**:

```java
int a = 10;
int b = 2;
System.out.println((a > 0) && (b < 0));           // false
System.out.println((a % 2 == 0) && (b % 2 == 0)); // true
System.out.println((a > 0) || (b < 0));           // true
System.out.println(!((a % 2 == 0) && (b % 2 == 0))); // false
```

**Java 25 / Modern Java Example**:

```java
boolean eligible = age >= 18 && hasTicket;
boolean closed = isWeekend || isHoliday;
boolean available = !closed;
```

### 1.3 Order of Precedence and Parentheses

When combining arithmetic, relational, and logical operators, Java evaluates them in the following order (highest to lowest):

1. Logical NOT (`!`)
2. Multiplication, division, remainder (`*`, `/`, `%`)
3. Addition, subtraction (`+`, `-`)
4. Relational comparisons (`<`, `<=`, `>`, `>=`, `==`, `!=`)
5. Logical AND (`&&`)
6. Logical OR (`||`)
7. Assignment (`=`)

Always use parentheses `()` to make intent explicit and prevent type errors:

```java
int time = 36;
int limit = 60;

// !time > limit;    // Compile-time error in Java: cannot apply '!' to int or compare boolean with int
!(time > limit);     // !(false) -> true
```

### 1.4 Short-Circuit Evaluation

Java evaluates `&&` and `||` from left to right and stops as soon as the final result is determined:

* For `a && b`: if `a` is `false`, `b` is **not** evaluated (the result is already `false`).
* For `a || b`: if `a` is `true`, `b` is **not** evaluated (the result is already `true`).

This prevents runtime errors such as division by zero or null-pointer dereferences.

**Traditional Java Example (Preventing Division by Zero)**:

```java
int kids = 0;
int pieces = 100;
if ((kids != 0) && (pieces / kids >= 2)) {
    System.out.print(">= 2 pieces/kid");
}
```

**Java 25 Example (Preventing `NullPointerException`)**:

```java
String title = null;
if (title != null && !title.isBlank()) {
    IO.println(title);
}
```

In both examples, the right-hand expression is safely skipped when the left-hand guard is `false`.

---

## 2. `if`, `else if`, and `else` Statements (Java 25 vs. Traditional Java)

Both Java 25 and Traditional Java use the same `if`, `else if`, and `else` control-flow syntax. They differ in how output and program entry points are written (`IO.println` in Java 25 compact source files vs. `System.out.print` / `System.out.println` inside a class in Traditional Java).

### 2.1 Single-Branch `if`

Executes a block only when the condition evaluates to `true`.

**Java 25**:

```java
if (temperature < 0) {
    IO.println("Freezing");
}
```

### 2.2 Two-Branch `if / else`

Chooses between two mutually exclusive paths:

```text
if (condition) → True  → Execute block 1
               → False → Execute block 2
```

**Java 25**:

```java
if (balance >= cost) {
    IO.println("Payment possible");
} else {
    IO.println("Insufficient balance");
}
```

**Traditional Java**:

```java
if (a > b) {
    System.out.println(a);
} else {
    System.out.println(b);
}
```

In Traditional Java (and C++-style code), if an `if` or `else` body contains only a single statement, braces `{ }` may be omitted:

```java
if (a > b)
    System.out.println(a);
else
    System.out.println(b);
```

However, **always using braces `{ }` is recommended** for clarity and to prevent bugs when adding statements later.

### 2.3 Multi-Branch `if / else if / else`

Checks conditions sequentially from top to bottom. Only the **first** matching block executes; the final `else` is optional.

**Java 25 (Grade Classification)**:

```java
int level = 73;
if (level >= 90) {
    IO.println("Excellent");
} else if (level >= 60) {
    IO.println("Sufficient");
} else {
    IO.println("Needs review");
}
```

**Traditional Java (Integer Sign Check)**:

```java
if (n > 0) {
    System.out.print("Positive number");
} else if (n == 0) {
    System.out.print("Zero number");
} else {
    System.out.print("Negative number");
}
```

#### Simplifying Conditions in `else if` Chains

Because an `else if` branch only runs when previous conditions were `false`, you do not need to repeat the negated upper bound:

```java
// Redundant condition
if (mark >= 9) {
    System.out.print("Outstanding");
} else if (mark < 9 && mark >= 8) {
    System.out.print("Excellent");
}

// Simplified equivalent
if (mark >= 9) {
    System.out.print("Outstanding");
} else if (mark >= 8) {
    System.out.print("Excellent");
}
```

#### Independent `if` Statements vs. `else if` Chains

If multiple independent conditions should all be checked and executed when true, use **separate `if` statements**, not an `else if` chain:

```java
// Correct for independent checks (e.g., checking all positive variables)
if (a > 0) {
    System.out.println("a is positive");
}
if (b > 0) {
    System.out.println("b is positive");
}
if (c > 0) {
    System.out.println("c is positive");
}
```

Using `else if` here would stop after the first positive variable and miss the others.

### 2.4 Nested `if` Statements vs. Combined Conditions

An `if` statement can be placed inside another `if` statement to represent a multi-stage decision.

**Traditional Java (Nested `if`)**:

```java
if (a > 0) {
    if (b > 0) {
        System.out.print("YES");
    }
}
```

**Java 25 (Nested `if`)**:

```java
if (signedIn) {
    if (isAdmin) {
        IO.println("Admin menu");
    }
}
```

When the outer `if` has no separate work to do, combining conditions with `&&` is equivalent and cleaner:

```java
if (signedIn && isAdmin) {
    IO.println("Admin menu");
}
```

Nesting is useful when the outer branch has its own behavior, but avoid deeply nested code.

---

## 3. Common Pitfalls and Best Practices

1. **Do not put a semicolon `;` after `if`, `else if`, or `else`**:
   A misplaced `;` creates an empty controlled statement, causing the following block to execute unconditionally.

   ```java
   // Wrong: prints 'a' even when a <= b
   if (a > b);
   {
       System.out.print(a);
   }

   // Correct
   if (a > b) {
       System.out.print(a);
   }
   ```

2. **Do not write a condition after `else`**:
   `else` takes no condition; adding one causes a syntax error. Use `else if` instead.

   ```java
   // Wrong: syntax error
   if (a > b) {
       System.out.print(a);
   } else (b >= a) {
       System.out.print(b);
   }
   ```

3. **Be careful with the complement (`else`) case**:
   The logical opposite of `a > 0` ("positive") is `a <= 0` ("zero or negative"), **not** `a < 0` ("negative").

   ```java
   // Bug when a == 0: prints "So am" (Negative number)
   if (a > 0) {
       System.out.print("So duong");
   } else {
       System.out.print("So am");
   }
   ```

4. **Check boundary values carefully**:
   If a student passes with a score of `5` or higher, use `>=` rather than `>`.

   ```java
   // Bug when mark == 5: prints "Failed"
   if (mark > 5) {
       System.out.print("Passed");
   } else {
       System.out.print("Failed");
   }
   ```

5. **Use `==` for equality comparison, not `=`**:
   `=` is assignment and `==` is comparison. In Java, writing `if (a = 1)` is a compile-time error because `a = 1` evaluates to `int`, not `boolean`.

6. **Minimize unnecessary negation (`!`)**:
   Negated conditions are harder to read. Prefer positive comparisons where possible:
   * Replace `!(count == 12)` with `count != 12`.

7. **No Truthy/Falsey conversion in Java**:
   Unlike C++ or Python—where non-zero numbers are truthy and `0` or `NULL`/`None` are falsey—Java requires explicit `boolean` expressions in `if` conditions.

---

## 4. Conditional (Ternary) Operator (`?:`)

The ternary operator is an **expression** that evaluates a condition and returns one of two values:

```text
condition ? valueWhenTrue : valueWhenFalse
```

Only the selected branch is evaluated.

**Traditional Java (Comparing Ternary vs. `if / else`)**:

```java
// Using ternary operator
int a = 3;
int b = 5;
int c = 0;
c = a > b ? a : b;
System.out.println(c); // 5

// Equivalent if / else
if (a > b)
    c = a;
else
    c = b;
System.out.println(c); // 5
```

**Java 25 Example**:

```java
String message = count == 0 ? "Empty" : "Not empty";
```

Use the ternary operator for concise value selection; prefer `if / else` for multi-step logic and avoid nested ternary chains that obscure readability.

---

## 5. `switch` Statements and Expressions: Java 25 vs. Traditional Java

A `switch` chooses among discrete constant alternatives for a single selector. Supported selector types in introductory Java include `int`, `byte`, `short`, `char`, their wrapper types, `String`, and `enum`s.

> **Important Restrictions:** Do **not** use `switch` for value ranges (such as `x >= 0 && x <= 9`) or floating-point numbers (`double`, `float`). Use `if / else if / else` chains for numeric ranges or compound boolean logic.

### 5.1 Comparison: Traditional `switch` vs. Modern `switch` Expression

| Feature | Traditional Colon-Style `switch` Statement | Modern Arrow-Rule `switch` Expression (Java 14+ / Java 25) |
| --- | --- | --- |
| **Falls through?** | Yes (if `break` is omitted) | No |
| **Produces a value?** | No (it is a statement) | Yes (can be assigned to a variable) |
| **Group alternatives** | Stacked `case` labels | Comma-separated labels (e.g., `case 3, 4 ->`) |
| **Terminate an arm** | Usually `break;` | No `break` needed |
| **Exhaustiveness** | `default` optional | Must cover all possible selector values (or throw) |

### 5.2 Traditional `switch` Statement

Uses colon labels (`case value:`), `break` to exit the `switch`, and an optional `default` branch when no case matches.

**Traditional Java (`switch` with `break`)**:

```java
int mode = 2;
switch (mode) {
    case 1:
        System.out.println("Read");
        break;
    case 2:
        System.out.println("Write");
        break;
    default:
        System.out.println("Unknown mode");
}
```

#### Fall-Through Behavior and Missing `break`

If `break` is omitted, execution **falls through** into the next `case` until a `break` or the end of the `switch` is reached.

* **Accidental fall-through**: If `x = 3` and `case 3` lacks a `break`, both `"Three"` and `"Four"` are printed:

  ```java
  int x = 3;
  switch (x) {
      case 1:
          System.out.println("One");
      case 2:
          System.out.println("Two");
      case 3:
          System.out.println("Three");
      case 4:
          System.out.println("Four");
          break;
      default:
          System.out.println("Dont know");
          break;
  }
  // Output:
  // Three
  // Four
  ```

* **Intentional fall-through (grouping cases)**: Stack multiple `case` labels together to share the same body:

  ```java
  int x = 1;
  switch (x) {
      case 1:
      case 3:
          System.out.println("Odd");
          break;
      case 2:
      case 4:
          System.out.println("Even");
          break;
      default:
          System.out.println("Dont know");
          break;
  }
  // Output: Odd
  ```

### 5.3 Modern `switch` Rules and Expressions (Java 14+ / Java 25)

Arrow rules (`->`) never fall through and require no `break`. They can be used both in `switch` statements and in `switch` expressions that return a value.

**Java 25 `switch` Expression**:

```java
String action = switch (mode) {
    case 1 -> "Read";
    case 2 -> "Write";
    case 3, 4 -> "Manage";
    default -> "Unknown";
};
```

When an arrow arm needs multiple statements inside a block `{ ... }`, use `yield` to return the resulting value:

```java
int price = switch (category) {
    case "basic" -> 10;
    case "premium" -> {
        int base = 20;
        yield base + 5;
    }
    default -> 0;
};
```

Every `switch` expression must be **exhaustive**—every possible selector value must produce a result or throw an exception.

---

## 6. Enumerations (`enum`) in Java 25

An `enum` defines a closed, fixed set of named constants. Using an `enum` prevents invalid arbitrary integers or strings from representing a category.

**Java 25 Example (`enum` with Exhaustive `switch`)**:

```java
enum Status {
    NEW, ACTIVE, CLOSED
}

void main() {
    Status status = Status.ACTIVE;
    String label = switch (status) {
        case NEW -> "Waiting";
        case ACTIVE -> "Running";
        case CLOSED -> "Finished";
    };
    IO.println(label); // Running
}
```

* Because the `switch` expression covers every constant declared in `Status`, no `default` branch is required.
* Enum constants can be compared directly using `==`.
* An `enum` variable is a reference type and can be `null`, so handle `null` if your model allows it.

---

## 7. Reference Equality vs. Value Equality

* **Primitive types**: `==` compares actual values.
* **Object references** (such as `String`): `==` tests whether two variables point to the **same object in memory** (or are both `null`), **not** whether their text contents are equal.
* **Comparing `String` contents**: Always use `.equals(...)` or `.equalsIgnoreCase(...)`.

**Java 25 Example**:

```java
String command = new String("open");
IO.println(command == "open");        // false (different String objects)
IO.println("open".equals(command));   // true  (same text content)
```

*(In **Traditional Java**, replace `IO.println(...)` with `System.out.println(...)`.)*

Placing the constant string literal first (`"open".equals(command)`) safely returns `false` instead of throwing a `NullPointerException` if `command` is `null`.

---

## 8. Quick Reference

| Requirement | Construct |
| --- | --- |
| **Execute only if true** | `if (condition) { ... }` |
| **Two alternatives** | `if (...) { ... } else { ... }` |
| **Ordered distinct conditions** | `if (...) { ... } else if (...) { ... } else { ... }` |
| **Select a value** | Ternary `cond ? a : b` or `switch` expression |
| **One selector with discrete constants** | Traditional `switch` (with `break`) or arrow `switch` |
| **Fixed domain of named constants** | `enum` |
| **String content equality** | `"literal".equals(str)` |

**Common Mistakes Checklist**:
* Using `=` instead of `==`.
* Wrong boundary operators (`>` vs. `>=`) or incomplete `else` complements.
* Comparing `String` content with `==` instead of `.equals()`.
* Forgetting `break` in a traditional colon-style `switch`.
* Placing a semicolon `;` after `if (condition)`.
* Deeply nested `if` blocks where `&&` or `else if` is clearer.
