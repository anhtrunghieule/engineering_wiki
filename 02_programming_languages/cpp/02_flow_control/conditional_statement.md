# Conditional Statements in C++

This document summarizes all C++-related concepts, syntax, and illustrative code examples.

---

## 1. Conditional Statements (`if`, `else if`, `else`)

### 1.1 Two Cases (`if ... else`)

Used when there are two mutually exclusive branches based on a condition.

```cpp
if (condition) {
    Statement 1;
}
else {
    Statement 2;
}
```

### 1.2 Three or More Cases — Nested `if ... else`

```cpp
if (condition 1) {
    Statement 1;
}
else {
    if (condition 2) {
        Statement 2;
    }
    else {
        Statement 3;
    }
}
```

### 1.3 Three or More Cases — `else if`

```cpp
if (condition 1) {
    Statement 1;
}
else if (condition 2) {
    Statement 2;
}
else {
    Statement 3;
}
```

#### Example: Checking the Sign of an Integer

```cpp
if (n > 0) {
    cout << "Positive number";
}
else if (n == 0) {
    cout << "Zero number";
}
else {
    cout << "Negative number";
}
```

---

## 2. Boolean Expressions and Comparison Operators

Boolean expressions are built using comparison operators and evaluate to one of two values (`true` or `false`), represented by the **`bool`** data type in C++.

| Operator | Meaning |
| :--- | :--- |
| `a < b` | Less than |
| `a <= b` | Less than or equal to |
| `a > b` | Greater than |
| `a >= b` | Greater than or equal to |
| `a == b` | Equal to |
| `a != b` | Not equal to |

#### Example: Comparison Operators

```cpp
int a = 10;
int b = 2;
cout << (a == b);
cout << (a != b);
cout << (a < b);
cout << (a <= b);
cout << (a > b);
cout << (a >= b);
cout << (a % 2 == 0);
```

---

## 3. Logical Operators (`&&`, `||`, `!`)

* **AND (`a && b`)**: Returns `true` if both `a` and `b` are `true`; otherwise returns `false`.
* **OR (`a || b`)**: Returns `true` if either `a` or `b` is `true`; returns `false` only when both are `false`.
* **NOT (`!a`)**: Returns `true` if `a` is `false`, and `false` if `a` is `true`.

#### Truth Tables

| `a` | `b` | `a && b` | `a \|\| b` |
| :--- | :--- | :--- | :--- |
| `true` | `true` | **`true`** | `true` |
| `true` | `false` | `false` | `true` |
| `false` | `true` | `false` | `true` |
| `false` | `false` | `false` | **`false`** |

#### Example: Logical Operators

```cpp
int a = 10;
int b = 2;
cout << ((a > 0) && (b < 0));
cout << ((a % 2 == 0) && (b % 2 == 0));
cout << ((a > 0) || (b < 0));
cout << (!((a % 2 == 0) && (b % 2 == 0)));
```

---

## 4. Ternary Operator (`? :`)

The ternary operator provides a concise way to write a simple `if ... else` assignment.

```cpp
int a = 3;
int b = 5;
int c = 0;
c = a > b ? a : b;
cout << c << endl;
```

This is equivalent to:

```cpp
int a = 3;
int b = 5;
int c = 0;
if (a > b)
    c = a;
else
    c = b;
cout << c << endl;
```

---

## 5. The `switch` Statement

### 5.1 Basic `switch ... case` Syntax

```cpp
int x = 3;
switch (x)
{
    case 1:
        cout << "One" << endl;
        break;
    case 2:
        cout << "Two" << endl;
        break;
    case 3:
        cout << "Three" << endl;
        break;
    case 4:
        cout << "Four" << endl;
        break;
    default:
        cout << "Dont know" << endl;
        break;
}
// Output: Three
```

### 5.2 Restrictions on `switch`

* **Do NOT use `switch` for value ranges** (invalid syntax):

```cpp
int x = 1;
switch (x)
{
    case x >= 0 && x <= 9:
        cout << "1 digit" << endl;
        break;
    case 11, 12, 13, 14, 15:
        cout << "2 digits" << endl;
        break;
    default:
        cout << "Dont know" << endl;
        break;
}
```

* **Do NOT use `switch` with floating-point numbers**:

```cpp
double x = 3.14;
switch (x)
{
    case 2.71:
        cout << "E" << endl;
        break;
    case 3.14:
        cout << "PI" << endl;
        break;
    default:
        cout << "Dont know" << endl;
        break;
}
```

### 5.3 Missing `break` (Fall-Through)

If `break;` is omitted, execution continues into the following `case` blocks until a `break;` or the end of the `switch` is reached.

```cpp
int x = 3;
switch (x)
{
    case 1:
        cout << "One" << endl;
    case 2:
        cout << "Two" << endl;
    case 3:
        cout << "Three" << endl;
    case 4:
        cout << "Four" << endl;
        break;
    default:
        cout << "Dont know" << endl;
        break;
}
// Output:
// Three
// Four
```

### 5.4 Leveraging Fall-Through to Group Cases

You can intentionally omit `break;` to handle multiple cases with the same logic:

```cpp
int x = 1;
switch (x)
{
    case 1:
    case 3:
        cout << "Odd" << endl;
        break;
    case 2:
    case 4:
        cout << "Even" << endl;
        break;
    default:
        cout << "Dont know" << endl;
        break;
}
// Output: Odd
```

---

## 6. Important Notes & Common Pitfalls

### Note 1: Do Not Put `;` After `if`, `else if`, or `else`

```cpp
// Wrong: the semicolon ends the if statement early
if (a > b);
{
    cout << a;
}

// Correct:
if (a > b)
{
    cout << a;
}
```

### Note 2: Do Not Write a Condition After `else`

Writing a condition after `else` causes a syntax error.

```cpp
// Syntax error:
if (a > b) {
    cout << a;
}
else (b >= a) {
    cout << b;
}
```

### Note 3: Be Careful with the "Opposite" (`else`) Case

Make sure the `else` branch truly covers only what you intend (for example, when `a == 0`, it is neither positive nor negative).

```cpp
if (a > 0) {
    cout << "So duong";
}
else {
    cout << "So am"; // Incorrect when a == 0
}
```

### Note 4: Watch Out for Boundary Conditions

If a student passes with a score of 5 or above (`>= 5`), using `>` misses the boundary `mark = 5`.

```cpp
if (mark > 5) { // Misses mark = 5
    cout << "Passed";
}
else {
    cout << "Failed";
}
```

### Note 5: Equality Comparison Uses `==`, Not `=`

In C++, `if (a = 1)` assigns `1` to `a` and evaluates to `true` instead of comparing `a` with `1`.

```cpp
int a = 5;
if (a = 1) {
    cout << "One";
}
// Output: One
```

### Note 6: Nested `if` Statements

`if` statements can be nested inside one another:

```cpp
if (a > 0) {
    if (b > 0) {
        cout << "YES";
    }
}
```

### Note 7: Omitting Curly Braces `{ }`

If an `if` or `else` block contains only a single statement, `{` and `}` may be omitted in C++:

```cpp
if (a > b)
    cout << a << endl;
else
    cout << b << endl;
```

### Note 8: Dangling `else` (`else` Pairs with the Nearest `if`)

When braces are omitted, `else` always belongs to the nearest preceding `if`. **Best practice**: always include `{` and `}` even when there is only one statement.

```cpp
// With a = 3, b = -5:
if (a > 0)
    if (b > 0)
        cout << "Statement 1";
else
    cout << "Statement 2"; // Pairs with if (b > 0), not if (a > 0)
```

### Note 9: Prefer `if ... else if ... else` Over Separate `if`s When Mutually Exclusive

Using `else if` reduces redundant evaluations, prevents logic errors, and ensures an `if` has a corresponding `else` where appropriate.

### Note 10: Separate `if`s vs `else if` for Independent Conditions

When conditions are independent (e.g., checking `a > 0`, `b > 0`, and `c > 0`), using `else if` is **wrong** because once `a > 0` is true, `b` and `c` are never checked.

```cpp
// Correct (checks each variable independently):
if (a > 0) {
    cout << "a is positive";
}
if (b > 0) {
    cout << "b is positive";
}
if (c > 0) {
    cout << "c is positive";
}

// WRONG when conditions are independent:
if (a > 0) {
    cout << "a is positive";
}
else if (b > 0) {
    cout << "b is positive";
}
else {
    cout << "c is positive";
}
```

### Note 11: Rewriting `||` Using `else if`

If you are not yet comfortable with `||`, you can split it into `if ... else if`:

```cpp
if (mark < 5 || copy == true) {
    cout << "Failed";
}
```

Can be rewritten as:

```cpp
if (mark < 5) {
    cout << "Failed";
}
else if (copy == true) {
    cout << "Failed";
}
```

### Note 12: Truthy vs. Falsey & Using Expressions Directly in `if`

* **Truthy** (evaluates to `true`): `true`, non-zero numbers, non-`NULL` pointers.
* **Falsey** (evaluates to `false`): `false`, `0`, `NULL` pointers.

```cpp
bool a = true;
if (a) {
    cout << "1";
}
else {
    cout << "2";
}
```

```cpp
int a = 5;
if (a) {
    cout << "1";
}
else {
    cout << "2";
}
```

```cpp
int a = 5, b = -10;
if (2 * a + b) {
    cout << "1";
}
else {
    cout << "2";
}
```

### Note 13: Operator Precedence & Using Parentheses `()`

Order of precedence (highest to lowest):
1. Negation (`!`)
2. Multiplication, division, modulo (`*`, `/`, `%`)
3. Addition, subtraction (`+`, `-`)
4. Comparison operators (`<`, `<=`, `>`, `>=`, `==`, `!=`)
5. Logical AND (`&&`)
6. Logical OR (`||`)
7. Assignment (`=`)

Always use `()` to avoid unintended evaluation order:

```cpp
int time = 36;
int limit = 60;

!time > limit;    // (!36) > 60 -> false > 60 -> 0 > 60 -> false
!(time > limit);  // !(36 > 60) -> !false -> true
```

### Note 14: Minimize Use of the Negation Operator `!`

Overusing `!` can make code harder to read. Prefer direct comparisons:

```cpp
!(count == 12);
// Rewrite as:
count != 12;
```

### Note 15: Short-Circuit Evaluation

C++ can determine the `true`/`false` result of a logical expression without evaluating the entire expression, which also prevents run-time errors such as division by zero:

```cpp
int kids = 0;
int pieces = 100;
if ((kids != 0) && (pieces / kids >= 2)) {
    cout << ">= 2 pieces/kid";
}
```

### Note 16: Simplifying Conditions with `else if`

Because `else if` only runs when the previous condition is `false`, redundant bounds can be omitted:

```cpp
if (mark >= 9) {
    cout << "Outstanding";
}
else if (mark < 9 && mark >= 8) {
    cout << "Excellent";
}
```

Can be simplified to:

```cpp
if (mark >= 9) {
    cout << "Outstanding";
}
else if (mark >= 8) {
    cout << "Excellent";
}
```

---

## 7. Quick Reference Summary

| Syntax | Purpose |
| :--- | :--- |
| `if (c) { ... } else { ... }` | Choose between two cases. |
| `if (...) {} else if (...) {} else {}` | Choose among three or more mutually exclusive cases. |
| `==` `!=` `<` `<=` `>` `>=` | Comparison operators (equality is `==`, not `=`). |
| `&&` / `\|\|` / `!` | Logical AND / OR / NOT (short-circuit evaluation). |
| `cond ? a : b` | Ternary operator: pick a value based on a condition. |
| `switch (x) { case 1: ...; break; default: ...; }` | Branch on an integral/`char`/enum value. |
| `case 1: case 2: ...; break;` | Fall-through to group cases that share one action. |
| `if (n)` | Non-zero values are truthy, `0` is falsey. |
