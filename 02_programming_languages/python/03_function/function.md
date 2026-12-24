# Functions in Python

A **function** is a named block of code containing multiple statements grouped together to perform a specific task. Instead of writing all logic in a single long top-level script, functions allow you to define a behavior once and call (invoke) it many times with different inputs.

---

## 1. Why Use Functions?

Writing an entire program in a single top-level block without functions leads to two major problems:

* **Long, Hard-to-Read Code**: Putting all logic in one place makes the program difficult to follow. Using blank lines to segment code and breaking logic into smaller subprograms (functions) keeps programs clean and readable.
* **Code Duplication and Maintenance Bugs**: Copying and pasting the same logic (such as prime-number checking) into multiple places requires updating variable names carefully and remembering to update every copy whenever you improve the algorithm—for example, optimizing a prime check loop from `n` down to `int(n ** 0.5) + 1`.

Using functions provides two key benefits:

* **Reduces Duplication**: Write the logic once and reuse it wherever needed, making future edits straightforward.
* **Modular Structure**: Splits a program into smaller, focused subprograms that are easier to write, test, and read.

Python provides many built-in functions (such as `input()`, `print()`, `sqrt()`, `sin()`, `log()`, and `round()`), and also lets you create your own **user-defined functions**.

---

## 2. Defining and Calling Functions

Working with a function involves three concepts: **declaration/prototype** (introducing the function's name and parameters), **definition/implementation** (writing the code inside), and **function call/execution** (running the function).

### Python Function Syntax

```python
def nameOfFunction(arg1, arg2):
    # Processing statements
    return result
```

* **`nameOfFunction`**: Follows the same naming rules as variables, and should typically use a **verb** (whereas variable names typically use nouns).
* **`arg1, arg2`**: Input parameters passed to the function.
* **`return`**: Ends the function execution and sends the computed value back to the caller.
* **No Explicit Return or Parameter Types**: Unlike C++ and Java (which require declaring return types such as `int` or `void`, as well as parameter types), Python does not require type declarations in the function header.

### Example: Adding Two Integers

```python
# Define the function
def add(num1, num2):
    num3 = num1 + num2
    return num3

# Call the function
a = int(input())
b = int(input())
c = add(a, b)
print(c)
```

### Common Mistake: Printing Instead of Returning

If a function is meant to compute and return a value to the caller, it should use `return` rather than `print()`. Printing inside the function produces no return value for the caller to store or reuse:

```python
# Incorrect if the caller expects a returned result
def add(num1, num2):
    num3 = num1 + num2
    print(num3)

a = int(input())
b = int(input())
add(a, b)
```

### Example: Reusing `isPrime(n)`

Once a helper function like `isPrime(n)` is defined, it can be reused directly in different tasks—such as summing all prime numbers less than `n` or finding the nearest prime number to `n`.

```python
def isPrime(n):
    flag = True
    if(n < 2):
        flag = False
    else:
        for i in range(2, n, 1):
            if(n % i == 0):
                flag = False
    return flag

# Example 1: Sum of primes less than n
n = int(input())
total = 0
for i in range(1, n):
    if(isPrime(i) == True):
        total += i
print(total)
```

```python
# Example 2: Find the nearest prime number to n
n = int(input())
n1 = n
n2 = n
ans = 0
while(1 < 2):
    if(isPrime(n1) == True):
        ans = n1
        break
    else:
        n1 -= 1
    if(isPrime(n2) == True):
        ans = n2
        break
    else:
        n2 += 1
print(ans)
```

---

## 3. Variable Scope: Local vs. Global Variables

### Local Variables

Every variable created inside a function (including its parameters) is a **local variable** and exists only within that function's block. Trying to access a local variable outside its function causes a runtime `NameError`:

```python
def add(num1, num2):
    num3 = num1 + num2
    return num3

a = 4
b = 5
c = add(a, b)
print(num1)
print(num2)
print(num3)
# Runtime error:
# NameError: name 'num1' is not defined
# NameError: name 'num2' is not defined
# NameError: name 'num3' is not defined
```

### Global Variables

A **global variable** is declared outside of all functions. Functions can read global variables directly, but to **modify** a global variable inside a function, you must declare it with the `global` keyword:

```python
# Reading a global variable inside a function
x = 8

def testGlobal():
    print(x + 2)

testGlobal()    # 10
print(x * 2)    # 16
```

```python
# Modifying a global variable inside a function
x = 8

def testGlobal():
    global x
    x = 10

print(x)        # 8
testGlobal()
print(x)        # 10
```

---

## 4. Parameters, Default Values, and Keyword Arguments

### Default Arguments

Python allows you to assign default values to parameters in the function definition. If the caller omits those arguments, the default values are used:

```python
def powerOf(x, y = 2):
    return x ** y

print(powerOf(3))       # 9 (uses default y = 2)
print(powerOf(3, 4))    # 81
```

### Function Overloading

Unlike C++ and Java, **Python does not support function overloading** (defining multiple functions with the same name but different parameter counts or types). Instead, you can achieve similar flexibility using default parameters:

```python
def add(x, y = 0, z = 0):
    return x + y + z

x = 3
y = 5
z = 7
print(add(x))           # 3
print(add(x, y))        # 8
print(add(x, y, z))     # 15
```

### Keyword Arguments

Instead of passing arguments strictly by position, Python lets you pass arguments by name using `key = value` syntax. Positional arguments can precede keyword arguments, but a positional argument **cannot** appear after a keyword argument:

```python
def subtract(a, b):
    return a - b

ans1 = subtract(10, 5)
ans2 = subtract(a=10, b=5)
ans3 = subtract(b=5, a=10)
ans4 = subtract(10, b=5)
# ans5 = subtract(a=10, 5)   # SyntaxError: positional argument follows keyword argument
print(ans1, ans2, ans3, ans4)
```

---

## 5. Modifying Parameter Values (Immutable vs. Mutable Types)

How a function affects the caller's variables depends on whether the passed data type is **immutable** or **mutable**:

* **Immutable types** (`int`, `float`, `string`, `tuple`): Reassigning the parameter inside the function does **not** change the original variable outside the function.
* **Mutable types** (`list`, custom objects): Modifying the contents of the parameter inside the function **does** change the original object outside the function.

### Immutable Type Example

Reassigning `a = 5` inside `f1` binds `a` to a new object (with a new `id()`), leaving `x` outside untouched:

```python
def f1(a):
    print(f"Inside f1()-1: {id(a)}")
    a = 5
    print(f"Inside f1()-2: {id(a)}")

x = 10
print(f"Before f1(): {id(x)}")
f1(x)
print(f"After f1(): {id(x)}")
print(x)
# x will still be 10
```

### Mutable Type Example

Modifying an element (`a[0] = 5`) mutates the shared list object in place, so `id(a)` and `id(x)` remain identical and `x[0]` changes outside the function:

```python
def f2(a):
    print(f"Inside f2()-1: {id(a)}")
    a[0] = 5
    print(f"Inside f2()-2: {id(a)}")

x = [1, 2, 3]
print(f"Before f2(): {id(x)}")
f2(x)
print(f"After f2(): {id(x)}")
print(x[0])
# x[0] will be changed to 5
```

---

## 6. Returning Multiple Values and Splitting Code Across Files

### Returning Multiple Values

Unlike C++ and Java, Python allows a function to return multiple values at once, which can be unpacked directly by the caller:

```python
def swap(x, y):
    temp = x
    x = y
    y = temp
    return x, y

a = 3
b = 5
a, b = swap(a, b)
print(a, b)     # 5 3
```

You can also write `return y, x` directly, or swap two variables in Python without a function using `a, b = b, a`.

### Splitting Functions into Separate Files

To keep large programs organized, functions can be placed in a separate `.py` file (module) and imported into your main script:

```python
# Utilities.py
def isPrime(n):
    if(n < 2):
        return False
    for i in range(2, int(n ** 0.5) + 1):
        if(n % i == 0):
            return False
    return True
```

```python
# Solution.py
from Utilities import isPrime

n = int(input())
ans = isPrime(n)
if(ans):
    print("YES")
else:
    print("NO")
```

---

## 7. Type Hinting

Although Python does not require declaring types for variables, parameters, or return values, **type hinting** (available from Python 3.5+) lets you annotate expected types. This improves code readability and helps static type checkers catch type mismatches early.

```python
def add(num1: int, num2: int) -> int:
    num3 = num1 + num2
    return num3

a = 3
b = 5
c = add(a, b)
print(type(a), type(b), type(c), c)
# <class 'int'> <class 'int'> <class 'int'> 8
```

### Runtime Behavior and Floating-Point Precision

Type hints are **not enforced at runtime**—if arguments of another type are passed, Python will still execute the function:

```python
x = 1.1
y = 2.2
z = add(x, y)
print(type(x), type(y), type(z), z)
# <class 'float'> <class 'float'> <class 'float'> 3.3000000000000003

print("Equal" if z == 3.3 else "Not equal")              # Not equal
epsilon = 1e-9
print("Equal" if abs(z - 3.3) < epsilon else "Not equal") # Equal
```

Passing strings like `"Thanh"` and `"Ho"` to `add(s1, s2)` also runs and returns `"ThanhHo"`.

### Complex Type Hints with `typing`

For collections and optional return values, Python provides type helpers in the `typing` module (`List`, `Tuple`, `Dict`, `Optional`):

```python
from typing import List, Tuple, Dict, Optional

def f1(a: float) -> float:
    return a + 1

def f2(a: str) -> int:
    return len(a)

def f3(a: List[int]) -> int:
    total: int = 0
    for i in range(len(a)):
        total += a[i]
    return total

def f4(a: List[int]) -> Optional[int]:
    if(len(a) > 0):
        return a[0]
    else:
        return None
```

---

## 8. Key Terminology

* **Function Structure & Lifecycle**: Function, Subprogram, Function prototype / declaration, Function definition / implementation, Function call / execution, Return value.
* **Parameters & Scope**: Parameter, Argument, Local variable, Global variable, Default argument, Keyword argument, Function overloading.
* **Data Behavior & Typing**: Immutable, Mutable, Type hinting.

---

## 9. Quick Reference

| Concept | Python Syntax |
| :--- | :--- |
| **Define a function** | `def add(a, b): return a + b` |
| **Call a function** | `c = add(a, b)` |
| **Local variable** | Defined inside a function; raises `NameError` if accessed outside |
| **Modify global variable** | `global x` inside the function before assigning to `x` |
| **Default argument** | `def powerOf(x, y = 2): return x ** y` |
| **Keyword argument** | `subtract(b=5, a=10)` or `subtract(10, b=5)` |
| **Immutable vs. mutable** | `int`, `float`, `str`, `tuple` stay unchanged outside; `list` and objects mutate in place |
| **Return multiple values** | `return x, y` and unpack with `a, b = swap(a, b)` |
| **Import from another file** | `from Utilities import isPrime` |
| **Type hinting** | `def add(num1: int, num2: int) -> int:` |
| **Collection / optional hints** | `from typing import List, Tuple, Dict, Optional` |
