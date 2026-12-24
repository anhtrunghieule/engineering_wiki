# Conditional Statements in Python

Conditional statements allow a program to make decisions and execute different blocks of code depending on whether specific conditions evaluate to true or false.

---

## 1. Conditional Branching (`if`, `elif`, `else`)

Python controls branching execution using `if`, `elif`, and `else` statements. Unlike C++ and Java, Python uses a colon (`:`) after each condition and relies on indentation rather than curly braces (`{ }`) or semicolons (`;`) to define code blocks.

### Two-Way Branching (`if` / `else`)

When there are two possible outcomes, use `if` for the primary condition and `else` for the fallback case:

```python
if(condition):
    # Statement 1
else:
    # Statement 2
```

### Multi-Way Branching (`if` / `elif` / `else`)

When handling three or more mutually exclusive cases, you can nest an `if` statement inside an `else` block, or write it more cleanly using `elif`:

```python
if(condition_1):
    # Statement 1
elif(condition_2):
    # Statement 2
else:
    # Statement 3
```

**Example — Checking the sign of an integer:**

```python
if(n > 0):
    print("Positive number")
elif(n == 0):
    print("Zero number")
else:
    print("Negative number")
```

### Nested `if` Statements

Conditional statements can be nested inside one another when a secondary check depends on an outer condition being true:

```python
if(a > 0):
    if(b > 0):
        print("YES")
```

### No `switch...case` Statement

Unlike C++ and Java, Python does **not** have a `switch...case` statement. Multi-branch selections are written using `if ... elif ... else` chains (or membership checks with `in`).

---

## 2. Boolean Expressions and Comparison Operators

A **boolean expression** evaluates to one of two values in Python's `bool` type: `True` or `False` (capitalized, unlike `true`/`false` in C++ and Java).

| Operator | Meaning | Example (`a = 10, b = 2`) | Result |
| :--- | :--- | :--- | :--- |
| `==` | Equal to | `a == b` | `False` |
| `!=` | Not equal to | `a != b` | `True` |
| `<` | Less than | `a < b` | `False` |
| `<=` | Less than or equal to | `a <= b` | `False` |
| `>` | Greater than | `a > b` | `True` |
| `>=` | Greater than or equal to | `a >= b` | `True` |

```python
a = 10
b = 2
print(a == b)
print(a != b)
print(a < b)
print(a <= b)
print(a > b)
print(a >= b)
print(a % 2 == 0)
```

### Equality (`==`) vs. Assignment (`=`)

In Python, equality comparison must use **two equals signs** (`==`). Writing a single equals sign inside an `if` condition (such as `if(a = 1):`) raises a syntax error, preventing accidental assignment bugs.

### Chained Comparisons

Python allows comparison operators to be chained together as a concise shorthand for combining conditions with `and`:

```python
print(1 < 2 < 3)          # Equivalent to: (1 < 2) and (2 < 3)
print(1 < 3 > 2)          # Equivalent to: (1 < 3) and (3 > 2)
```

### Membership Checks with `in`

Python supports the `in` operator to test whether a value belongs to a list or a `range`:

```python
x = 97
if(x in [0, 1, 2, 3, 4, 5, 6, 7, 8, 9]):
    print("1 digit")
elif(x in range(10, 100)):
    print("2 digits")
else:
    print("Dont know")
# Output: 2 digits
```

---

## 3. Logical Operators (`and`, `or`, `not`)

Logical operators combine or negate boolean expressions. Python uses English keywords (`and`, `or`, `not`) instead of the symbols `&&`, `||`, and `!` used in C++ and Java.

### `and` (Logical AND)

Returns `True` only if **both** `a` and `b` are `True`; otherwise returns `False`.

| `and` | `b = True` | `b = False` |
| :--- | :--- | :--- |
| `a = True` | **`True`** | `False` |
| `a = False` | `False` | `False` |

### `or` (Logical OR)

Returns `True` if **either** `a` or `b` (or both) is `True`; returns `False` only when both are `False`.

| `or` | `b = True` | `b = False` |
| :--- | :--- | :--- |
| `a = True` | `True` | `True` |
| `a = False` | `True` | **`False`** |

### `not` (Logical NOT)

Reverses a boolean value: returns `True` if `a` is `False`, and `False` if `a` is `True`.

```python
a = 10
b = 2
print((a > 0) and (b < 0))
print((a % 2 == 0) and (b % 2 == 0))
print((a > 0) or (b < 0))
print(not((a % 2 == 0) and (b % 2 == 0)))
```

---

## 4. Truthy vs. Falsey, Operator Precedence, and Short-Circuit Evaluation

### Truthy and Falsey Values

Conditions do not have to be explicit comparisons—any value can be evaluated in a boolean context:

* **Truthy** (evaluates to `True`): `True`, non-zero numbers, and non-`None` references.
* **Falsey** (evaluates to `False`): `False`, `0`, and `None`.

### Order of Precedence

When an expression contains multiple operators, Python evaluates them in the following order (from highest precedence to lowest):

1. Negation (`not`)
2. Multiplication, division, and modulo (`*`, `/`, `%`)
3. Addition and subtraction (`+`, `-`)
4. Comparison operators (`<`, `<=`, `>`, `>=`, `==`, `!=`)
5. Logical AND (`and`)
6. Logical OR (`or`)
7. Assignment (`=`)

Use parentheses `()` whenever grouping could be ambiguous or to make complex conditions easier to read.

### Short-Circuit Evaluation

**Short-circuit evaluation** means Python stops evaluating a compound boolean expression as soon as the final `True`/`False` result is determined:

* In `A or B`, if `A` is `True`, `B` is not evaluated because the result is already `True`.
* In `A and B`, if `A` is `False`, `B` is not evaluated because the result is already `False`.

This behavior prevents runtime errors such as division by zero:

```python
kids = 0
pieces = 100
if((kids != 0) and (pieces / kids >= 2)):
    print(">= 2 pieces/kid")
```

Because `kids != 0` is `False`, Python skips evaluating `pieces / kids >= 2`, avoiding a zero-division error.

---

## 5. Ternary Operator (Conditional Expression)

For simple `if`/`else` assignments, Python provides a single-line **ternary operator** (conditional expression):

```python
a = 3
b = 5
c = a if a > b else b
print(c)
```

This is equivalent to writing:

```python
a = 3
b = 5
c = 0
if(a > b):
    c = a
else:
    c = b
print(c)
```

---

## 6. Common Pitfalls and Best Practices

* **Do not put a condition after `else:`**: Writing `else (b >= a):` causes a syntax error. Only `if` and `elif` take conditions; `else:` handles everything remaining.
* **Watch out for the "opposite" case**: The opposite of `a > 0` is `a <= 0` (which includes `0`), not strictly negative numbers. Handle zero explicitly when needed.
* **Check boundary values carefully**: If a passing score is "5 or higher," use `mark >= 5` rather than `mark > 5` so that `mark = 5` is not misclassified.
* **Prefer `if ... elif ... else` over separate `if` statements**: When conditions are mutually exclusive, `elif` reduces unnecessary evaluations and prevents multiple branches from running unexpectedly.
* **Simplify redundant `elif` conditions**: After `if(mark >= 9):`, the `elif` branch already guarantees `mark < 9`, so you can write `elif(mark >= 8):` instead of `elif(mark < 9 and mark >= 8):`.
* **Indentation prevents dangling `else` bugs**: Because Python requires explicit indentation for every block, an `else` always aligns visually and logically with its matching `if`.
* **Avoid unnecessary `not` operators**: Prefer direct comparisons such as `count != 12` instead of `not(count == 12)` for clearer code.
* **Alternative to `or`**: If a condition with `or` feels harder to follow, you can split it into an `if ... elif` chain:

```python
if(mark < 5):
    print("Failed")
elif(copy == True):
    print("Failed")
```

---

## 7. Key Terminology

* **Conditional statement**: A control structure (`if`, `elif`, `else`) that executes code based on whether a condition is true or false.
* **Boolean expression**: An expression that evaluates to `True` or `False` (Python's `bool` type).
* **Order of precedence**: The rules determining the sequence in which operators in an expression are evaluated.
* **Short-circuit evaluation**: Stopping the evaluation of a logical expression as soon as its truth value is known.
* **Ternary operator**: A compact conditional expression (`value_if_true if condition else value_if_false`) that selects between two values.

---

## 8. Quick Reference

| Concept | Python Syntax |
| :--- | :--- |
| **Two-way branch** | `if(cond): ... else: ...` |
| **Multi-way branch** | `if(cond1): ... elif(cond2): ... else: ...` |
| **Nested `if`** | `if(a > 0):` followed by indented `if(b > 0): ...` |
| **Boolean type & literals** | `bool`: `True`, `False` |
| **Comparison operators** | `==`, `!=`, `<`, `<=`, `>`, `>=` |
| **Chained comparison** | `1 < 2 < 3` (same as `(1 < 2) and (2 < 3)`) |
| **Membership check** | `x in [0, 1, 2]` or `x in range(10, 100)` |
| **Logical operators** | `and`, `or`, `not` |
| **Truthy / Falsey** | Truthy: `True`, non-zero, non-`None`; Falsey: `False`, `0`, `None` |
| **Ternary operator** | `c = a if a > b else b` |
| **Switch statement** | Not supported in Python (use `if / elif / else` or `in`) |
