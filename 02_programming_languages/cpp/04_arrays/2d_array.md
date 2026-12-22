# 2D Array in C++

This document summarizes all C++-related concepts, syntax rules, traversal and input methods, common 2D array processing techniques, and illustrative code examples.

---

## 1. Introduction & Applications

* A **2D array** (also called a **matrix**) stores elements arranged in rows and columns (e.g., a 3-row by 4-column matrix).
* **Common applications**:
  * Representing game boards (such as a Go board).
  * Representing weighted graphs using an adjacency matrix.

---

## 2. Creating a 2D Array in C++

### Declaration and Initialization
```cpp
int a[100][50];
int nrows = 3, ncols = 4;

int a[][4] =
{{1, 2, 3, 4},
 {5, 6, 7, 8},
 {9, 10, 11, 12}};
int nrows = 3, ncols = 4;
```

* **Key rules in C++**:
  * The number of rows and columns must be determined at **compile time**.
  * The data type of each element in the array (e.g., `int`) must be specified.
  * When initializing with values directly (`int a[][4] = ...`), the number of columns must be specified.

---

## 3. Determining 2D Array Dimensions in C++

C++ static 2D arrays do not store their active dimensions automatically. Use two accompanying integer variables — **`nrows`** (number of rows) and **`ncols`** (number of columns) — to track the actual size of the array.

```cpp
int a[][4] =
{{1, 2, 3, 4},
 {5, 6, 7, 8},
 {9, 10, 11, 12}};
int nrows = 3, ncols = 4;
cout << nrows << endl;
cout << ncols << endl;
```

---

## 4. Accessing Elements in a 2D Array

* Use indices to access an element: **`a[i][j]`**, with `0`-based indexing.
* For a 2D array with `nrows` rows and `ncols` columns (total `nrows * ncols` elements):
  * `i`: row index, from `0` to `nrows - 1`.
  * `j`: column index, from `0` to `ncols - 1`.

### Example 1: Valid Indices
```cpp
int a[][4] =
{{10, 20, 30, 40},
 {50, 60, 70, 80},
 {90, 100, 110, 120}};
int nrows = 3, ncols = 4;
cout << a[0][0] << endl;
cout << a[2][1] << endl;
cout << a[2][3] << endl;
```

### Example 2: Index Out of Range
In C++, accessing an index outside `[0, nrows - 1]` or `[0, ncols - 1]` does **not** raise an exception — it produces **garbage values** (undefined behavior).
```cpp
int a[][4] =
{{10, 20, 30, 40},
 {50, 60, 70, 80},
 {90, 100, 110, 120}};
int nrows = 3, ncols = 4;
cout << a[3][0] << endl;
cout << a[2][10] << endl;
cout << a[4][7] << endl;
// Garbage values (Giá trị rác)
```

### Example 3: Negative Indices
Unlike Python, negative indices are invalid in C++ and also return **garbage values**.
```cpp
int a[][4] =
{{10, 20, 30, 40},
 {50, 60, 70, 80},
 {90, 100, 110, 120}};
int nrows = 3, ncols = 4;
cout << a[-1][0] << endl;
cout << a[2][-2] << endl;
cout << a[-1][-3] << endl;
// Garbage values (Giá trị rác)
```

---

## 5. Traversing a 2D Array

### Traversing by Index
Use nested `for` loops: the outer loop iterates over rows `i` (`0` to `nrows - 1`), and the inner loop iterates over columns `j` (`0` to `ncols - 1`).

```cpp
int a[][4] =
{{10, 20, 30, 40},
 {50, 60, 70, 80},
 {90, 100, 110, 120}};
int nrows = 3, ncols = 4;
for(int i = 0; i < nrows; i++){
    for(int j = 0; j < ncols; j++){
        cout << a[i][j] << " ";
    }
    cout << endl;
}
```

### Traversing by Element (Range-based `for` Loop)
```cpp
int a[][4] = {{10, 20, 30, 40},
              {50, 60, 70, 80},
              {90, 100, 110, 120}};
for(auto& row: a){
    for(auto& x: row){
        cout << x << " ";
    }
    cout << endl;
}
```

---

## 6. Reading a 2D Array in C++

### Standard Row-by-Row Input
Reads `nrows` and `ncols`, then reads each row from left to right, top to bottom (`a[0][0]`, `a[0][1]`, ..., `a[2][3]`).

```cpp
/* Example Input:
3 4
10 20 30 40
50 60 70 80
90 100 110 120
*/
int a[100][100];
int nrows, ncols;
cin >> nrows >> ncols;
for(int i = 0; i < nrows; i++){
    for(int j = 0; j < ncols; j++){
        cin >> a[i][j];
    }
}
```

### Quiz: Column-by-Column Input
Swapping the loop order (`for j` outside, `for i` inside) fills the matrix **top-to-bottom, column-by-column** (`a[0][0]`, `a[1][0]`, `a[2][0]`, `a[0][1]`, ...).

```cpp
int a[100][100];
int nrows, ncols;
cin >> nrows >> ncols;
for(int j = 0; j < ncols; j++){
    for(int i = 0; i < nrows; i++){
        cin >> a[i][j];
    }
}
```

---

## 7. 2D Array Processing Techniques & Exercises

### Row Sums (Processing Each Row)
* **Technique**: When processing a specific row `i`, treat `a[i]` as a 1D array of `ncols` elements and iterate `j` from `0` to `ncols - 1`.
* **Task**: Compute the sum of each row in an integer matrix.

```cpp
int main() {
    int nrows, ncols;
    int a[1000][1000];
    cin >> nrows >> ncols;
    for (int i = 0; i < nrows; i++) {
        for (int j = 0; j < ncols; j++) {
            cin >> a[i][j];
        }
    }
    for (int i = 0; i < nrows; i++) {
        int sum = 0;
        for (int j = 0; j < ncols; j++) {
            sum = sum + a[i][j];
        }
        cout << i << ": " << sum << endl;
    }
    return 0;
}
```

### All-Negative Columns (Processing Each Column)
* **Technique**: Outer loop iterates over columns `j` (`0` to `ncols - 1`), and inner loop iterates over rows `i` (`0` to `nrows - 1`).
* **Algorithm**: Combine with the **flag technique**:
  1. For each column `j`, initialize `flag = true`.
  2. Check each element `a[i][j]`: if `a[i][j] >= 0`, set `flag = false`.
  3. Print `j` if `flag` remains `true`.

### Counting Primes on the Border (Processing the 4 Borders)
* **Technique**: Process the outer edges of the matrix without double-counting the 4 corners:
  1. **Loop 1 (`j` from `0` to `ncols - 1`)**: Check elements on the top row `a[0][j]` and bottom row `a[nrows - 1][j]`.
  2. **Loop 2 (`i` from `1` to `nrows - 2`)**: Check elements on the left column `a[i][0]` and right column `a[i][ncols - 1]` (skipping corners `0` and `nrows - 1`).
  3. Use `isPrime(...)` with a `count` variable.

### Primes on the Main Diagonal (Square Matrix)
* A matrix with equal numbers of rows and columns (`n x n`) is a **square matrix**.
* **Main diagonal**: Elements where column index equals row index (**`j = i`**, i.e., `a[i][i]`).
* **Algorithm**: Loop `i` from `0` to `n - 1`; if `a[i][i]` is prime, increment `count`.

### Product of Primes on the Secondary Diagonal
* **Secondary diagonal**: Elements where **`j = n - 1 - i`** (i.e., `a[i][n - i - 1]`).
* **Algorithm**: Loop `i` from `0` to `n - 1`; if `a[i][n - i - 1]` is prime, multiply it into `ans`.

---

## 8. Quick Reference Summary

| Syntax | Purpose |
| :--- | :--- |
| `int a[3][4] = {{...}, {...}, {...}};` | Declare and initialize a 2D array (rows × columns). |
| `sizeof(a) / sizeof(a[0])` | Number of rows. |
| `sizeof(a[0]) / sizeof(a[0][0])` | Number of columns. |
| `a[i][j]` | Element at row `i`, column `j` (no bounds check). |
| `for (i...) for (j...)` | Traverse / read row by row (swap loops for column by column). |
| `for (auto &row : a) for (int x : row)` | Range-based traversal. |
| `i == 0 \|\| i == m - 1 \|\| j == 0 \|\| j == n - 1` | Element lies on the border. |
| `a[i][i]` | Main diagonal of a square matrix. |
| `a[i][n - 1 - i]` | Secondary diagonal of a square matrix. |
