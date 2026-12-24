# One-Dimensional Arrays (Lists) in Python

An **array** (represented by the `list` type in Python) stores a sequence of consecutive data elements under a single variable name—such as student heights, weights, or product information in a shopping cart. Using a list separates reading data from processing it, eliminating the impracticality of declaring separate variables (`x1`, `x2`, ..., `xn`) for unknown or large numbers of items.

---

## 1. Creating Lists and Checking Length

In Python, lists are dynamically sized and untyped compared to arrays in statically typed languages like C++ and Java:

* **No Element Type Declaration**: You do not need to declare the data type of elements stored in the list.
* **Runtime Sizing**: The number of elements is determined at runtime and can grow or shrink dynamically.
* **No Separate Size Variable**: You do not need to maintain a separate `n` variable to track the current length.
* **Built-in `len()` Function**: Use `len(a)` to retrieve the number of elements in list `a`.

```python
# Initialize a list with values
a = [10, 20, 30]
print(len(a))       # 3

# Build a list dynamically from an empty list
a = []
a.append(10)
a.append(20)
a.append(30)

# Create an empty list
empty = []
```

---

## 2. Accessing Elements and Indexing

Individual elements are accessed using the `[index]` operator. Indexing is **zero-based**, meaning a list of `n` elements has valid indices `0, 1, 2, ..., n - 2, n - 1`.

### Valid Indexing

```python
a = [10, 20, 30, 40]
print(a[0])         # 10
print(a[3])         # 40
a[3] = 77           # Modify element at index 3
```

### Out-of-Range Indexing

Accessing an index outside `0` to `len(a) - 1` raises an `IndexError` at runtime rather than reading garbage memory:

```python
a = [10, 20, 30, 40]
print(a[4])         # IndexError: list index out of range
print(a[10])        # IndexError: list index out of range
```

---

## 3. Iterating Through a List

Python provides two primary ways to traverse all elements in a list.

### Method 1: Index-Based Traversal

Use `range(len(a))` when you need the index `i` (for example, to update elements in place or track positions):

```python
a = [10, 20, 30, 40]
for i in range(len(a)):
    print(a[i])
```

### Method 2: Value-Based Traversal

Iterate directly over the elements when you only need to read each value:

```python
a = [10, 20, 30, 40]
for x in a:
    print(x)
```

---

## 4. Reading Lists from Input

### Reading Known Count on a Single Line

When the number of elements `n` is given followed by `n` space-separated integers on one line, combine `map()` and `input().split()` inside `list()`:

```python
n = int(input())
a = list(map(int, input().split()))
```

### Reading Unknown Count Until a Sentinel Value

When elements are entered one per line and terminated by a sentinel value (such as `0`), use an infinite `while True` loop with `break` and `.append()`:

```python
a = []
while True:
    x = int(input())
    if x == 0:
        break
    a.append(x)
```

---

## 5. Copying and Slicing Lists

### Reference Assignment vs. Proper Copying

Assigning `b = a` does **not** copy the list data; both `a` and `b` point to the exact same list in memory. Modifying `b` will also modify `a`:

```python
# Incorrect copy: b and a share the same underlying list
a = [10, 20, 30]
print(a[0])         # 10
b = a
b[0] = 100
print(a[0])         # 100
```

To create an independent copy, use the slicing operator `[:]`:

```python
# Correct copy: b is a new, independent list
a = [10, 20, 30]
print(a[0])         # 10
b = a[:]
b[0] = 100
print(a[0])         # 10
```

### Slicing Subsequences

Python's slicing syntax `a[begin:end]` extracts a contiguous range of elements from index `begin` up to `end - 1` into a new list. Changes to the sliced list do not affect the original list:

```python
a = [10, 20, 30, 40, 50, 60]

a12 = a[1:3]        # [20, 30] (indices 1 to 2)
a03 = a[:4]         # [10, 20, 30, 40] (indices 0 to 3)
a35 = a[3:]         # [40, 50, 60] (index 3 to end)
a05 = a[:]          # [10, 20, 30, 40, 50, 60] (full copy)
```

---

## 6. Modifying Lists (Append, Insert, Remove)

### Appending to the End (`append()`)

```python
a = [10, 20, 30]
a.append(40)        # [10, 20, 30, 40]
a.append(50)        # [10, 20, 30, 40, 50]
```

### Inserting at Any Position (`insert()`)

`a.insert(k, x)` inserts value `x` at index `k`, shifting subsequent elements to the right. Its time complexity is $O(n)$ (best case: `append()` at the end; worst case: inserting at index `0` / prepending):

```python
a = [7, -2, 99, 10]
x = 100
k = 1
if k >= 0 and k <= len(a):
    a.insert(k, x)  # [7, 100, -2, 99, 10]
```

### Removing an Element by Index (`pop()`)

`a.pop(k)` removes the element at index `k` and shifts subsequent elements to the left:

```python
a = [7, 100, -2, 99, 10]
k = 2
if k >= 0 and k <= len(a) - 1:
    a.pop(k)        # [7, 100, 99, 10]
```

---

## 7. Passing Lists as Function Parameters

Lists are **mutable**. When a list is passed as an argument to a function, modifying its elements (`l[i] *= 2`) directly changes the original list outside the function:

```python
def inc(l):
    for i in range(len(l)):
        l[i] *= 2

lst = [10, 20, 30]
for x in lst:
    print(x, end=" ")       # 10 20 30

inc(lst)
for x in lst:
    print(x, end=" ")       # 20 40 60
```

---

## 8. List Comprehension

**List comprehension** provides a concise syntax to build a new list from an iterable, executing significantly faster than an equivalent standard loop:

```python
new_list = [expression for item in iterable if condition]
```

**Common Patterns:**

```python
# Squares of numbers from 1 to 5
squares = [x**2 for x in range(1, 6)]
print(squares)              # [1, 4, 9, 16, 25]

# Filter even numbers from a list
numbers = [1, 2, 3, 4, 5, 6]
even_numbers = [x for x in numbers if x % 2 == 0]
print(even_numbers)         # [2, 4, 6]

# Assign "Even" or "Odd" based on value
labels = ["Even" if x % 2 == 0 else "Odd" for x in range(1, 6)]
print(labels)               # ['Odd', 'Even', 'Odd', 'Even', 'Odd']

# Generate all (x, y) pairs from two lists
list1 = [1, 2, 3]
list2 = ['a', 'b']
pairs = [(x, y) for x in list1 for y in list2]
print(pairs)                # [(1, 'a'), (1, 'b'), (2, 'a'), (2, 'b'), (3, 'a'), (3, 'b')]
```

---

## 9. Core List Processing Techniques

The following four algorithmic patterns form the foundation for solving problems with one-dimensional lists:

* **Accumulating a Sum**: Initialize `ans = 0`, iterate over `range(n)`, and add each `a[i]` to `ans`.
* **Sentinel Technique (Max / Min)**: Initialize a sentinel variable with the first element (`ans = a[0]`), iterate through the list, and update `ans = a[i]` whenever `a[i] > ans` (or `<` for minimum).
* **Flag Technique (Universal Condition Check)**: Initialize a boolean flag (for example, `allPositive = True`), loop through the elements, and set the flag to `False` if any element violates the condition (for example, `a[i] == 0`).
* **Counting Technique**: Initialize `count = 0`, iterate through each element `x` in `a`, and increment `count += 1` whenever `x` satisfies the target condition (for example, `isPrime(x)`).

---

## 10. Quick Reference

| Concept | Python Syntax |
| :--- | :--- |
| **Create a list** | `a = [10, 20, 30]` or `a = []` |
| **List length** | `len(a)` |
| **Access / update element** | `a[0]`, `a[i] = val` (0-based; `IndexError` if out of range) |
| **Iterate by index** | `for i in range(len(a)): ...` |
| **Iterate by value** | `for x in a: ...` |
| **Read list on one line** | `a = list(map(int, input().split()))` |
| **Read until sentinel (`0`)** | `while True: x = int(input()); if x == 0: break; a.append(x)` |
| **Copy a list** | `b = a[:]` (avoid `b = a`, which shares the reference) |
| **Slice a list** | `a[begin:end]`, `a[:end]`, `a[begin:]`, `a[:]` |
| **Append to end** | `a.append(x)` |
| **Insert at index `k`** | `a.insert(k, x)` |
| **Remove at index `k`** | `a.pop(k)` |
| **Pass list to function** | `def f(l): l[i] *= 2` (mutates the original list) |
| **List comprehension** | `[expr for item in iterable if condition]` |
