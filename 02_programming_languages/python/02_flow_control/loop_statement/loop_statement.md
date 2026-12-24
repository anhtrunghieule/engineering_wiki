# Loop Statements in Python

Loop statements allow a program to execute a block of code repeatedly as long as a specified condition remains true. In each cycle, the program evaluates the condition: if it is `True`, the loop body runs and control returns to re-evaluate the condition; if it is `False`, the loop terminates and execution continues with the statements following the loop.

---

## 1. Loop Statements in Python

Unlike C++ and Java—which provide three loop constructs (`for`, `while`, and `do...while`)—Python provides **two** loop statements: `for` and `while`.

| Feature | C++ / Java | Python |
| :--- | :--- | :--- |
| **Available loops** | `for`, `while`, `do...while` | `for`, `while` |
| **Block delimiters** | Curly braces `{ }` | Colon `:` and indentation |
| **Semicolons** | Required inside `for(...)` and `do...while(...);` | Not used |
| **Indentation** | Optional (style only) | Mandatory (defines loop body) |

---

## 2. The `for` Loop and `range()`

The `for` loop is typically used when the starting value (`begin`), stopping boundary (`end`), and increment (`step`) are known in advance.

```python
for i in range(begin, end, step):
    # Loop body (indented)
```

* Do not use curly braces `{ }` or semicolons `;`.
* End the `for` header line with a colon (`:`).
* Indent all statements inside the loop body consistently (typically 1 tab or 4 spaces).

### Using `range()`

Python's `range()` function generates a sequence of integers controlled by up to three arguments:

#### 1. `range(end)`
Starts at `0`, stops before `end` (`i < end`), and increments by `1` (`step = 1`):

```python
for i in range(5):
    print(i)
# Output: 0, 1, 2, 3, 4 (each on a new line)
```

#### 2. `range(begin, end)`
Starts at `begin`, stops before `end` (`i < end`), and increments by `1`:

```python
for i in range(1, 5):
    print(i)
# Output: 1, 2, 3, 4 (each on a new line)
```

#### 3. `range(begin, end, step)`
Starts at `begin`, stops before `end`, and changes by `step` on each iteration:

```python
for i in range(1, 10, 2):
    print(i)
# Output: 1, 3, 5, 7, 9 (each on a new line)
```

### Special `range()` Cases and Limitations

* **Empty range**: If `begin >= end` with a positive step, the condition `i < end` is immediately `False` and the loop body does not run:
  ```python
  for i in range(10, 1):
      print(i)
  # Output: (nothing)
  ```
* **Counting backward (`step < 0`)**: Use a negative step to decrement the loop variable; the loop continues while `i > end`:
  ```python
  for i in range(5, 1, -1):
      print(i)
  # Output: 5, 4, 3, 2 (each on a new line)
  ```
* **No floating-point support**: `range()` only accepts integers; passing `float` values raises an error:
  ```python
  for i in range(0.5, 1.0, 0.1):
      print(i)
  # Error: 'float' object cannot be interpreted as an integer
  ```

---

## 3. The `while` Loop and Infinite Loops

The `while` loop is used when the step size or exact number of iterations is not fixed in advance, and repetition depends on a condition remaining true.

```python
while(condition):
    # Loop body (indented)
```

*(Parentheses around `condition` are optional in Python: `while condition:` works identically.)*

**Example — Extracting and printing digits of an integer `n`:**

```python
while(n > 0):
    digit = n % 10
    print(digit, end=" ")
    n = n // 10
```

Here, `//` performs floor (integer) division so `n` decreases by a factor of 10 on each iteration until `n` becomes `0` (`0 > 0` is `False`).

### Emulating `do...while` in Python

Python does **not** have a `do...while` statement (a post-test loop that executes the body first and checks the condition afterward). To achieve the same behavior—such as repeatedly prompting until a positive integer `n` is entered—initialize the variable so the `while` condition is `True` on entry:

```python
n = 0
while(n <= 0):
    n = int(input())
```

### Infinite Loops

A loop whose condition never becomes `False` runs forever. Intentional infinite loops (`while True:` or `while(1 < 2):`) are useful when combined with `break`, whereas accidental infinite loops (such as forgetting to update the loop variable or running `while True:` without an exit condition) will hang the program:

```python
# DO NOT RUN THIS CODE (uncontrolled infinite loop)
while True:
    print('Uh Oh infinite Loop!')
```

---

## 4. Loop Control: `break` and `continue`

Python provides two statements to alter the normal flow inside a `for` or `while` loop:

### `break`

`break` immediately terminates the current loop and resumes execution after the loop:

```python
for i in range(1, 10):
    if i % 2 == 0:
        break
    print(i, end=" ")
# Output: 1
```

### `continue`

`continue` skips the remaining statements in the current iteration and jumps directly to the next iteration:

```python
for i in range(1, 10):
    if i % 2 == 0:
        continue
    print(i, end=" ")
# Output: 1 3 5 7 9
```

---

## 5. Common Loop Processing Techniques

### 1. Reading a Sequence of Known Length

Read the count `n` first, then use `for i in range(n):` to read each value:

```python
n = int(input())
for i in range(n):
    x = int(input())
```

### 2. Reading a Sequence Until a Stop Value

Use an infinite loop (`while True:` or `while(1 < 2):`) and exit with `break` when the termination value (such as `0`) is encountered:

```python
while(True):
    x = int(input())
    if(x == 0):
        break
    # Process x when x != 0
```

### 3. Accumulating a Sum

Initialize an accumulator variable `ans = 0` before the loop, then add each value `ans += x` inside the loop:

```python
ans = 0
for i in range(n):
    x = int(input())
    ans += x
print(ans)
```

### 4. Counting Elements Matching a Condition

Initialize `count = 0` before the loop and increment `count += 1` whenever an element satisfies the condition (for example, `x % 3 == 0`).

### 5. Sentinel Technique (Finding Minimum or Maximum)

Initialize a sentinel variable to an extreme value outside the expected data range (for example, `max_val = 0` when all inputs are positive integers) and update it whenever a more extreme value is read:

```python
n = int(input())
max_val = 0
for i in range(n):
    x = int(input())
    if(x > max_val):
        max_val = x
print(max_val)
```

### 6. Flag Technique (Checking "All" vs. "At Least One")

A boolean `flag` tracks whether a property holds across a sequence:

* **Checking if ALL elements satisfy a condition** (e.g., every number is divisible by 3): Start with `flag = True`. If any counterexample is found, set `flag = False` and `break`:

  ```python
  n = int(input())
  flag = True
  for i in range(n):
      x = int(input())
      if(x % 3 != 0):
          flag = False
          break
  if(flag == True):
      print("YES")
  else:
      print("NO")
  ```

* **Checking if AT LEAST ONE element satisfies a condition** (e.g., at least one number is divisible by 5): Start with `flag = False`. If any matching element is found, set `flag = True`.

---

## 6. Key Terminology

* **Loop Control**: Loop, `for` loop, `while` loop, Iteration, Infinite loop, Condition, `range()`, `break`, `continue`.
* **Loop Patterns**: Accumulator, Counter, Sentinel, Flag (`True` / `False`).

---

## 7. Quick Reference

| Concept | Python Syntax |
| :--- | :--- |
| **`for` loop (`0` to `n - 1`)** | `for i in range(n):` |
| **`for` loop (`begin` to `end - 1`)** | `for i in range(begin, end):` |
| **`for` loop with custom `step`** | `for i in range(begin, end, step):` |
| **Counting backward** | `for i in range(5, 1, -1):` |
| **`while` loop** | `while condition:` |
| **Infinite loop** | `while True:` |
| **Emulating `do...while`** | `n = 0` then `while n <= 0: n = int(input())` |
| **Exit loop immediately** | `break` |
| **Skip current iteration** | `continue` |
| **Read `n` numbers** | `n = int(input())` then `for i in range(n): x = int(input())` |
| **Read until sentinel `0`** | `while True: x = int(input()); if x == 0: break` |
| **Boolean flag check** | `flag = True` (all) or `flag = False` (exists) |
