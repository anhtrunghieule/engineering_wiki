# 2D Arrays (Matrices) in Python

A **2D array** (or **matrix**) is a rectangular grid of values organized into **rows** and **columns**. A matrix with `nrows` rows and `ncols` columns holds `nrows * ncols` elements and is commonly used to represent grids, game boards, and graph adjacency matrices.

---

## 1. Creating a 2D Array in Python

In Python, a 2D array is represented as a **list of lists**—each row is a 1D list, and those row lists are grouped together inside an outer list. Unlike C++ (which requires fixed compile-time dimensions and explicit element types) and Java (which requires explicit types and `new` allocation), Python determines dimensions dynamically at runtime and needs no type declarations.

### Initializing Directly with Row Lists

```python
a1 = [1, 2, 3, 4]
a2 = [5, 6, 7, 8]
a3 = [9, 10, 11, 12]
a = [a1, a2, a3]
```

### Building Row by Row with `append()`

```python
a1 = [1, 2, 3, 4]
a2 = [5, 6, 7, 8]
a3 = [9, 10, 11, 12]

a = []
a.append(a1)
a.append(a2)
a.append(a3)
```

---

## 2. Determining Dimensions (`len()`)

Use the built-in `len()` function to inspect the number of rows and columns in a 2D list:

* **Number of rows**: `len(a)`
* **Number of columns** (in row `0`): `len(a[0])`

```python
a1 = [1, 2, 3, 4]
a2 = [5, 6, 7, 8]
a3 = [9, 10, 11, 12]
a = [a1, a2, a3]

print(len(a))      # 3 (rows)
print(len(a[0]))   # 4 (columns)
```

---

## 3. Accessing Elements and Indexing Rules

Use double bracket notation `a[i][j]` to access an element at row `i` and column `j`. Both row and column indices are zero-based:

* `i` (row index): `0` to `nrows - 1`
* `j` (column index): `0` to `ncols - 1`

### Valid Positive Indexing

```python
a1 = [10, 20, 30, 40]
a2 = [50, 60, 70, 80]
a3 = [90, 100, 110, 120]
a = [a1, a2, a3]

print(a[0][0])   # 10
print(a[2][1])   # 100
print(a[2][3])   # 120
```

### Out-of-Range Indexing (`IndexError`)

Accessing a row or column index outside the valid bounds raises an `IndexError: list index out of range`:

```python
print(a[3][0])    # IndexError: list index out of range
print(a[2][10])   # IndexError: list index out of range
print(a[4][7])    # IndexError: list index out of range
```

### Negative Indexing

Unlike C++ (which reads garbage memory) and Java (which throws `ArrayIndexOutOfBoundsException`), Python supports **negative indexing** to access rows or columns from the end:

```python
a1 = [10, 20, 30, 40]
a2 = [50, 60, 70, 80]
a3 = [90, 100, 110, 120]
a = [a1, a2, a3]

print(a[-1][0])    # 90  (last row, first column)
print(a[2][-2])    # 110 (row 2, second-to-last column)
print(a[-1][-3])   # 100 (last row, third-to-last column)
```

---

## 4. Traversing a 2D Array

Python provides two standard ways to iterate through all elements of a 2D list using nested `for` loops.

### Method 1: Traversing by Index

Use `range(len(a))` for rows and `range(len(a[i]))` for columns when you need the indices `i` and `j` (for example, to check positions or update elements):

```python
a1 = [10, 20, 30, 40]
a2 = [50, 60, 70, 80]
a3 = [90, 100, 110, 120]
a = [a1, a2, a3]

for i in range(len(a)):
    for j in range(len(a[i])):
        print(a[i][j], end=" ")
    print()
```

### Method 2: Traversing by Element

Iterate directly over each `row` in `a` and each element `x` in `row` when you only need to read values:

```python
a1 = [10, 20, 30, 40]
a2 = [50, 60, 70, 80]
a3 = [90, 100, 110, 120]
a = [a1, a2, a3]

for row in a:
    for x in row:
        print(x, end=" ")
    print()
```

---

## 5. Reading a 2D Array from Keyboard Input

When input starts with the matrix dimensions `nrows` and `ncols` on the first line, followed by `nrows` lines of space-separated integers:

```text
3 4
10 20 30 40
50 60 70 80
90 100 110 120
```

Read `nrows` and `ncols` with `map(int, input().split())`, then read each row as a list and append it to `a`:

```python
nrows, ncols = map(int, input().split())
a = []
for i in range(nrows):
    temp = list(map(int, input().split()))
    a.append(temp)
```

---

## 6. Core 2D Array Processing Techniques

### Row-by-Row Processing

When analyzing or aggregating values one row at a time, keep the outer loop on rows (`i` from `0` to `nrows - 1`) and the inner loop on columns (`j` from `0` to `ncols - 1`). Each `a[i]` can be treated as a 1D list:

```python
a = []
nrows, ncols = map(int, input().split())
for i in range(nrows):
    tmp = list(map(int, input().split()))
    a.append(tmp)

for i in range(nrows):
    row_sum = 0
    for j in range(ncols):
        row_sum += a[i][j]
    print("{0}: {1}".format(i, row_sum))
```

### Column-by-Column Processing

When checking or processing each column independently, swap the loop order: place the outer loop on columns (`j` from `0` to `ncols - 1`) and the inner loop on rows (`i` from `0` to `nrows - 1`).

```python
for j in range(ncols):
    flag = True
    for i in range(nrows):
        if a[i][j] >= 0:
            flag = False
    if flag:
        print(j)
```

### Border (Boundary) Processing

To process only the outer perimeter of a matrix without duplicating the four corners:

1. Traverse the **top row** (`i = 0`) and **bottom row** (`i = nrows - 1`) across all columns `j` from `0` to `ncols - 1`.
2. Traverse the **left column** (`j = 0`) and **right column** (`j = ncols - 1`) only across interior rows `i` from `1` to `nrows - 2`.

### Square Matrix Diagonals

When a matrix has equal numbers of rows and columns (`nrows == ncols == n`), it is a **square matrix** with two diagonals that can each be traversed in a single loop (`i` from `0` to `n - 1`):

* **Main diagonal**: Elements where `j = i`, accessed as `a[i][i]`.
* **Secondary diagonal**: Elements where `j = n - 1 - i`, accessed as `a[i][n - 1 - i]`.

---

## 7. Key Terminology

* **Matrix / 2D Array**: A grid of elements arranged in rows (`nrows`) and columns (`ncols`).
* **Index**: Zero-based row (`i`) and column (`j`) position used in `a[i][j]`.
* **Square Matrix**: A matrix where `nrows == ncols`.
* **Main Diagonal**: Elements where row index equals column index (`a[i][i]`).
* **Secondary Diagonal**: Elements where `j = n - 1 - i` (`a[i][n - 1 - i]`).
* **Border / Boundary**: The first row, last row, first column, and last column of a matrix.

---

## 8. Quick Reference

| Concept | Python Syntax |
| :--- | :--- |
| **Create a 2D list** | `a = [[1, 2, 3], [4, 5, 6]]` |
| **Build dynamically by row** | `a = []` then `a.append(row)` |
| **Number of rows** | `len(a)` |
| **Number of columns (row 0)** | `len(a[0])` |
| **Access element** | `a[i][j]` (zero-based; supports negative indices like `a[-1][0]`) |
| **Read `nrows × ncols` matrix** | `nrows, ncols = map(int, input().split())` then loop `a.append(list(map(int, input().split())))` |
| **Traverse by index** | `for i in range(len(a)): for j in range(len(a[i])): ...` |
| **Traverse by element** | `for row in a: for x in row: ...` |
| **Column-by-column loop** | `for j in range(ncols): for i in range(nrows): ...` |
| **Main diagonal (`n × n`)** | `a[i][i]` for `i in range(n)` |
| **Secondary diagonal (`n × n`)** | `a[i][n - 1 - i]` for `i in range(n)` |
