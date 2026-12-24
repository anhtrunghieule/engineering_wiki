# Two-Dimensional Arrays in Java (Java 25 vs. Traditional Java)

## 1. Concept and Applications of 2D Arrays

In Java, a **two-dimensional array** (often called a **2D array** or **matrix**) is represented as an **array of arrays**—an outer array whose elements are themselves 1D array references. Although commonly pictured as a rectangular grid of rows and columns, each row can technically have a different length.

```text
             column 0    column 1    column 2
row 0             10          20          30
row 1             40          50          60

matrix.length = 2
matrix[0].length = 3
matrix[1][2] = 60
```

A rectangular matrix with `nrows` rows and `ncols` columns contains `nrows * ncols` elements, while a **jagged (ragged) matrix** has a total element count equal to the sum of its individual row lengths.

### Common Applications

* **Mathematical matrices and data tables**: Storing numerical grids, spreadsheet-like tables, or row/column coordinate data.
* **Game boards and spatial grids**: Representing board games (such as Go or chess), pixel grids for images, or 2D maps.
* **Graph representations (Adjacency Matrix)**: Modeling directed or weighted graphs where entry `matrix[u][v]` stores the edge weight from vertex `u` to vertex `v` (for example, `0` when no direct edge exists, `12` from node `1` to node `2`, `-2` from node `1` to node `3`, and so on).

---

## 2. Version Comparison: Java 25 vs. Traditional Java

| Feature | Java 25 (Compact Source Style) | Traditional Java (Class-Based Style) |
| --- | --- | --- |
| **Program wrapper** | Implicit class in a compact source file with `void main()` | Explicit `public class ClassName` with `public static void main(String[] args)` |
| **Allocation style** | Commonly direct `new int[rows][cols]` or initializer list | Often row-by-row `a = new int[nrows][];` followed by `a[i] = new int[ncols];` (or `new int[rows][cols]`) |
| **Console input** | `IO.readln()` / `IO.readln(prompt)` + `Integer.parseInt(...)` | `Scanner sc = new Scanner(System.in);` + `sc.nextInt()` |
| **Console output** | `IO.println(...)` and `Arrays.deepToString(...)` | `System.out.printf(...)` and `System.out.println(...)` |
| **Helper methods** | Instance methods in compact source files (no `static` needed) | `static` methods inside a class |

---

## 3. Declaration, Allocation, and Dimensions

Unlike C++, where array dimensions must generally be fixed at compile time, Java allows the number of rows and columns to be determined at **runtime**, while requiring the element type (such as `int`) to be specified.

### 3.1 Initializer Lists (Both Versions)

You can declare and populate a 2D array directly using nested braces:

```java
int[][] matrix = {
    {10, 20, 30},
    {40, 50, 60}
};
```

### 3.2 Rectangular Allocation: Java 25 vs. Traditional Java

#### Java 25 Style (Direct Rectangular Allocation)

```java
int[][] table = new int[2][3]; // 2 rows, 3 int slots each; all elements start at 0
```

#### Traditional Java Style (Outer Array First, Then Each Row)

In class-based programs, you can allocate the outer array of row references first and then allocate each row inside a loop:

```java
int[][] a;
int nrows = 3;
int ncols = 4;
a = new int[nrows][];
for (int i = 0; i < nrows; i++) {
    a[i] = new int[ncols];
}
```

> **Dimension order check**: In `a = new int[n][];` followed by `for (int i = 0; i < n; i++) a[i] = new int[m];`, the matrix has **`n` rows** and **`m` columns** (the first dimension is always the row count, and the second is the column count).

### 3.3 Jagged (Ragged) Arrays

Because each row is an independent 1D array, rows do not all have to be the same length:

```java
// Literal jagged array
int[][] jagged = {
    {1, 2},
    {3, 4, 5},
    {6}
};

// Manual row-by-row allocation
int[][] rows = new int[2][];
rows[0] = new int[3];
rows[1] = new int[1];
```

**Important `null` rule**: When only the outer array is allocated (`new int[2][]`), each row reference starts as `null`. You must allocate `rows[i]` before indexing it or reading `rows[i].length`, otherwise Java throws a `NullPointerException`.

#### Dynamic Triangular Jagged Patterns

You can size each row dynamically based on the row index `i`:

```java
// Lower-left triangular shape: row 0 has length 1, row 1 has length 2, row 2 has length 3
int[][] a = new int[3][];
for (int i = 0; i < a.length; i++) {
    a[i] = new int[i + 1];
}
// a[1].length == 2
```

```java
// Upper-left triangular shape (3 cells in row 0, 2 in row 1, 1 in row 2)
int nrows = 3;
int[][] b = new int[nrows][];
for (int i = 0; i < nrows; i++) {
    b[i] = new int[nrows - i];
}
```

### 3.4 Determining Matrix Dimensions

Java arrays store their own lengths via the `.length` field:

```java
// Java 25
IO.println(matrix.length);     // number of rows
IO.println(matrix[0].length);  // number of columns in row 0

// Traditional Java
System.out.println(a.length);     // number of rows
System.out.println(a[0].length);  // number of columns in row 0
```

For jagged matrices, always check `matrix[row].length` for the specific row rather than assuming every row has length `matrix[0].length`.

---

## 4. Accessing, Modifying, and Index Bounds

Both row and column indices are **zero-based**:
* Row index `i` ranges from `0` to `a.length - 1` (`0` to `nrows - 1`).
* Column index `j` ranges from `0` to `a[i].length - 1` (`0` to `ncols - 1`).

```java
int[][] matrix = {
    {10, 20, 30},
    {40, 50, 60}
};

int value = matrix[1][2];   // 60
matrix[0][1] = 99;          // updates element at row 0, col 1

int[] firstRow = matrix[0]; // reference to the same row 0 array
firstRow[0] = 77;           // also changes matrix[0][0] to 77
```

Always validate the row bound first (`row >= 0 && row < matrix.length`), then the column bound for that row (`col >= 0 && col < matrix[row].length`).

### Out-of-Range and Negative Indices

Unlike C++ (which silently reads garbage memory) or Python (which supports negative indices from the end and raises `IndexError` when out of range), **Java strictly enforces bounds on every index access** in both Java 25 and Traditional Java:

```java
int[][] a = {
    {10, 20, 30, 40},
    {50, 60, 70, 80},
    {90, 100, 110, 120}
};

// All of the following throw ArrayIndexOutOfBoundsException at runtime:
// a[3][0]    // row index 3 >= 3
// a[2][10]   // column index 10 >= 4
// a[4][7]    // row index 4 >= 3
// a[-1][0]   // negative row index
// a[2][-2]   // negative column index
// a[-1][-3]  // negative row and column indices
```

---

## 5. Console Input and Traversal: Java 25 vs. Traditional Java

### 5.1 Reading a 2D Array from Standard Input

#### Traditional Java (`Scanner`)

Given input where the first line contains `nrows` and `ncols`, followed by `nrows` lines of `ncols` integers:

```text
3 4
10 20 30 40
50 60 70 80
90 100 110 120
```

```java
import java.util.Scanner;

public class ReadMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nrows = sc.nextInt();
        int ncols = sc.nextInt();

        int[][] a = new int[nrows][];
        for (int i = 0; i < nrows; i++) {
            a[i] = new int[ncols];
        }

        // Row-major input: reads left-to-right, top-to-bottom
        for (int i = 0; i < nrows; i++) {
            for (int j = 0; j < ncols; j++) {
                a[i][j] = sc.nextInt();
            }
        }
    }
}
```

#### Column-Major vs. Row-Major Reading Order

If you swap the nested loops so `j` (column) is the outer loop and `i` (row) is the inner loop, the input values fill the matrix **top-to-bottom, column by column** instead of left-to-right, row by row:

```java
for (int j = 0; j < ncols; j++) {
    for (int i = 0; i < nrows; i++) {
        a[i][j] = sc.nextInt();
    }
}
```

#### Java 25 (`IO.readln`)

In a Java 25 compact source file, `IO.readln` reads full lines as strings, which can be split on whitespace and parsed:

```java
void main() {
    String[] dims = IO.readln("Rows and cols: ").trim().split("\\s+");
    int nrows = Integer.parseInt(dims[0]);
    int ncols = Integer.parseInt(dims[1]);

    int[][] matrix = new int[nrows][ncols];
    for (int i = 0; i < nrows; i++) {
        String[] tokens = IO.readln().trim().split("\\s+");
        for (int j = 0; j < ncols; j++) {
            matrix[i][j] = Integer.parseInt(tokens[j]);
        }
    }
}
```

### 5.2 Nested Indexed Loops

Use indexed loops whenever you need row/column coordinates (`row`, `col`), want to modify elements in place, or are traversing specific matrix regions.

#### Java 25

```java
for (int row = 0; row < matrix.length; row++) {
    for (int col = 0; col < matrix[row].length; col++) {
        IO.println(matrix[row][col]);
    }
}
```

Using `matrix[row].length` is safe for initialized jagged arrays. If rows might be `null`, guard against `matrix[row] != null` first.

#### Traditional Java

```java
int[][] a = {
    {10, 20, 30, 40},
    {50, 60, 70, 80},
    {90, 100, 110, 120}
};

for (int i = 0; i < a.length; i++) {
    for (int j = 0; j < a[i].length; j++) {
        System.out.printf("%d ", a[i][j]);
    }
    System.out.println();
}
```

### 5.3 Nested Enhanced `for` (For-Each) Loops

Use enhanced `for` loops when reading elements without needing their indices. The outer loop yields each `int[]` row reference, and the inner loop yields each `int` value.

#### Java 25

```java
int sum = 0;
for (int[] row : matrix) {
    for (int value : row) {
        sum += value;
    }
}
IO.println(sum);
```

#### Traditional Java

```java
for (int[] row : a) {
    for (int x : row) {
        System.out.printf("%d ", x);
    }
    System.out.println();
}
```

*(Assigning to the inner loop variable `x` or `value` does not modify the array; use an indexed loop `a[i][j] = ...` when updating elements.)*

---

## 6. `java.util.Arrays` Utilities for Nested Arrays

Standard 1D array methods such as `Arrays.toString()` and `Arrays.equals()` only inspect the outer array of row references. For 2D and deeper nested arrays, use the `deep*` methods in `java.util.Arrays`:

```java
import java.util.Arrays;

void main() {
    int[][] a = {{1, 2}, {3, 4}};
    int[][] b = {{1, 2}, {3, 4}};

    IO.println(Arrays.deepToString(a));  // [[1, 2], [3, 4]]
    IO.println(Arrays.deepEquals(a, b)); // true (compares nested contents)
    IO.println(Arrays.equals(a, b));     // false (different row array objects)
}
```

*(In Traditional Java, replace `IO.println(...)` with `System.out.println(...)` inside `public static void main(String[] args)`.)*

### Shallow vs. Deep Copying

`Arrays.copyOf(a, a.length)` creates a new outer array that **shares the same row references** as `a`. To create a fully independent copy of a 2D primitive array, copy each row individually:

```java
int[][] copy = new int[a.length][];
for (int i = 0; i < a.length; i++) {
    copy[i] = (a[i] == null) ? null : Arrays.copyOf(a[i], a[i].length);
}
```

---

## 7. Methods Accepting and Returning 2D Arrays

When a 2D array is passed to a method, the method receives a copy of the array reference, so modifications to its elements affect the caller's matrix. Separate creation, calculation, and display into dedicated methods for clarity.

### Java 25 (Instance Methods in a Compact Source File)

```java
void fillGrid(int[][] grid, int value) {
    for (int[] row : grid) {
        if (row != null) {
            java.util.Arrays.fill(row, value);
        }
    }
}

int[][] createGrid(int rows, int columns) {
    return new int[rows][columns];
}

double rowAverage(int[] row) {
    if (row.length == 0) {
        return Double.NaN;
    }
    long sum = 0;
    for (int value : row) {
        sum += value;
    }
    return (double) sum / row.length;
}

void printRowAverages(int[][] matrix) {
    for (int[] row : matrix) {
        IO.println(rowAverage(row));
    }
}
```

### Traditional Java (`static` Methods in a Class)

In Traditional Java, helper methods called from `public static void main(String[] args)` are declared `static`:

```java
public class GridUtils {
    public static int[][] createGrid(int rows, int columns) {
        return new int[rows][columns];
    }

    public static void fillGrid(int[][] grid, int value) {
        for (int[] row : grid) {
            if (row != null) {
                java.util.Arrays.fill(row, value);
            }
        }
    }
}
```

---

## 8. Core 2D Array Processing Techniques

### 8.1 Row-by-Row Processing

When analyzing or aggregating each row independently, fix the row index `i` in the outer loop and treat `a[i]` as a 1D array of length `ncols` (or `a[i].length`) in the inner loop.

**Traditional Java Example (Row Sums)**:

```java
import java.util.Scanner;

public class L06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nrows = sc.nextInt();
        int ncols = sc.nextInt();

        int[][] a = new int[nrows][];
        for (int i = 0; i < nrows; i++) {
            a[i] = new int[ncols];
        }

        for (int i = 0; i < nrows; i++) {
            for (int j = 0; j < ncols; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < nrows; i++) {
            int sum = 0;
            for (int j = 0; j < ncols; j++) {
                sum += a[i][j];
            }
            System.out.printf("%d: %d\n", i, sum);
        }
    }
}
```

### 8.2 Column-by-Column Processing (with Flag Technique)

When analyzing each column independently, place the column index `j` (`0 .. ncols - 1`) in the outer loop and the row index `i` (`0 .. nrows - 1`) in the inner loop.

For example, to check whether column `j` contains **only negative integers**, initialize `boolean flag = true;` before the inner loop and set `flag = false;` if any `a[i][j] >= 0` is found:

```java
// Traditional Java (or inside a Java 25 method with IO.println)
for (int j = 0; j < ncols; j++) {
    boolean allNegative = true;
    for (int i = 0; i < nrows; i++) {
        if (a[i][j] >= 0) {
            allNegative = false;
            break;
        }
    }
    if (allNegative) {
        System.out.println(j);
    }
}
```

### 8.3 Border (Four-Edge) Processing

To process only the outer perimeter of an `nrows × ncols` matrix without double-counting the four corners:
1. **Loop 1 (`j` from `0` to `ncols - 1`)**: Process the top row (`a[0][j]`) and, if `nrows > 1`, the bottom row (`a[nrows - 1][j]`).
2. **Loop 2 (`i` from `1` to `nrows - 2`)**: Process the left column (`a[i][0]`) and, if `ncols > 1`, the right column (`a[i][ncols - 1]`), excluding indices `0` and `nrows - 1` so the corners are visited only once.

```java
// Top and bottom rows (all columns)
for (int j = 0; j < ncols; j++) {
    process(a[0][j]);
    if (nrows > 1) {
        process(a[nrows - 1][j]);
    }
}

// Left and right columns (excluding top and bottom corners)
for (int i = 1; i < nrows - 1; i++) {
    process(a[i][0]);
    if (ncols > 1) {
        process(a[i][ncols - 1]);
    }
}
```

### 8.4 Square Matrix Diagonals

When a matrix has the same number of rows and columns (`nrows == ncols == n`), it is a **square matrix**, which has two diagonals:

| Diagonal | Coordinate Condition | Single-Loop Access (`0 <= i < n`) |
| --- | --- | --- |
| **Main diagonal** (top-left to bottom-right) | `j == i` | `a[i][i]` |
| **Secondary diagonal** (top-right to bottom-left) | `j == n - 1 - i` | `a[i][n - 1 - i]` |

Because each diagonal has exactly one element per row, you only need a **single loop** (`for (int i = 0; i < n; i++)`) rather than a nested loop:

```java
// Main diagonal elements: a[0][0], a[1][1], ..., a[n - 1][n - 1]
for (int i = 0; i < n; i++) {
    process(a[i][i]);
}

// Secondary diagonal elements: a[0][n - 1], a[1][n - 2], ..., a[n - 1][0]
for (int i = 0; i < n; i++) {
    process(a[i][n - 1 - i]);
}
```

---

## 9. Quick Reference

| Operation | Java 25 Syntax | Traditional Java Syntax |
| --- | --- | --- |
| **Allocate rectangular grid** | `int[][] m = new int[rows][cols];` | `int[][] m = new int[rows][cols];` or row-by-row loop |
| **Allocate jagged grid** | `int[][] m = {{1}, {2, 3}};` | `int[][] m = new int[r][];` + `m[i] = new int[len];` |
| **Read / update element** | `m[row][col]`, `m[row][col] = value;` | `m[row][col]`, `m[row][col] = value;` |
| **Row count / row length** | `m.length` / `m[r].length` | `m.length` / `m[r].length` |
| **Read from console** | `IO.readln(...)` + `Integer.parseInt(...)` | `Scanner sc = new Scanner(System.in);` + `sc.nextInt()` |
| **Print element / grid** | `IO.println(m[r][c]);` / `Arrays.deepToString(m)` | `System.out.printf("%d ", m[r][c]);` / `Arrays.deepToString(m)` |
| **Compare nested contents** | `Arrays.deepEquals(a, b)` | `Arrays.deepEquals(a, b)` |
| **Pass / return in method** | `void modify(int[][] m)` / `int[][] make()` | `static void modify(int[][] m)` / `static int[][] make()` |
| **Main / secondary diagonal** | `m[i][i]` / `m[i][n - 1 - i]` | `m[i][i]` / `m[i][n - 1 - i]` |
