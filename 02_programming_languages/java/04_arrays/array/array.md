# Arrays in Java (Java 25 vs. Traditional Java)

## 1. What Is a One-Dimensional Array?

An **array** is a fixed-length, indexed object that stores a sequence of elements of one declared component type (such as student heights, weights, or item prices). Once an array is created, its number of slots is fixed, though the values stored in those slots can be replaced. Arrays support both primitive types (`int`, `double`, etc.) and reference types (`String`, `Product`, records, or other objects). Java specifies indexed element access rather than a universal physical memory layout.

```text
index:    0    1    2    3
value:   10   25   40   55
length = 4; last valid index = 3
```

---

## 2. Declaration, Initialization, and Length

In Java, an array's size can be determined at runtime (for example, from a variable or user input), and you do **not** need a separate `n` variable to track its capacity because every array provides a built-in `final` field `a.length`.

```java
int[] numbers;                  // declare array reference only
numbers = new int[4];           // create array of 4 zeros
double[] prices = {2.5, 4.0, 6.2};
String[] names = new String[3]; // all elements initialized to null
int[] empty = new int[0];       // valid zero-length (empty) array
```

* **Alternative bracket placement**: Both `int[] a` and `int a[]` are valid in Java, though `int[] a` is generally preferred because it keeps the type together.
* **Reassignment after declaration**: Use `new int[] {1, 2, 3}` rather than a bare `{1, 2, 3}` initializer list when assigning to an already-declared variable.
* **Non-negative length**: The array length expression must be $\ge 0$; passing a negative length throws `NegativeArraySizeException`.
* **`length` vs. `length()` vs. `size()`**: For arrays, `a.length` is a `final` field (not `length()` as on `String`, nor `size()` as on `ArrayList`).

### Default Element Values After `new`

| Component Type | Initial Value After `new` |
| --- | --- |
| `byte`, `short`, `int`, `long` | `0` (corresponding type) |
| `float`, `double` | Positive zero (`0.0F` / `0.0`) |
| `char` | `'\u0000'` |
| `boolean` | `false` |
| `String` and other reference types | `null` |

---

## 3. Access, Update, and Traversal

Array elements are accessed and updated using the index operator `[index]`, where indices run from `0` through `a.length - 1`. For an empty array (`new int[0]`), no index is valid. Accessing an index outside `0 .. a.length - 1` (such as `a[4]` or `a[10]` on a 4-element array) throws `ArrayIndexOutOfBoundsException` at runtime.

```java
int[] values = {10, 20, 30, 40};
int first = values[0];                  // 10
int last = values[values.length - 1];   // 40
values[3] = 77;                         // {10, 20, 30, 77}
```

### 3.1 Indexed `for` Loop vs. Enhanced `for` (`for-each`)

Use an **indexed `for` loop** when you need the element's position (`i`) or when replacing array slots:

```java
for (int i = 0; i < numbers.length; i++) {
    numbers[i] = (i + 1) * 10;
}
```

Use an **enhanced `for` loop** when only reading values:

**Java 25**:

```java
int[] a = {10, 20, 30, 40};
for (int x : a) {
    IO.println(x);
}
```

**Traditional Java**:

```java
int[] a = {10, 20, 30, 40};
for (int x : a) {
    System.out.println(x);
}
```

Assigning a new value to the enhanced-`for` variable `x` does **not** replace the slot in the array. However, if an array element is a reference to a mutable object, modifying that object's fields through `x` does modify the underlying object.

---

## 4. Console Input and Printing Arrays: Java 25 vs. Traditional Java

### 4.1 Reading Arrays from the Console

#### Java 25 (`IO.readln` and Parsing)

In **Java 25**, `IO.readln` reads text lines, so numeric values are parsed explicitly with `Integer.parseInt` or `Double.parseDouble`. Invalid numeric text throws `NumberFormatException`, and robust programs validate negative sizes and end-of-input (`null`):

```java
import java.util.Arrays;

void main() {
    int size = Integer.parseInt(IO.readln("Size: "));
    if (size < 0) {
        throw new IllegalArgumentException("Negative size");
    }
    double[] readings = new double[size];
    for (int i = 0; i < readings.length; i++) {
        readings[i] = Double.parseDouble(IO.readln("Value: "));
    }
    IO.println(Arrays.toString(readings));
}
```

#### Traditional Java (`Scanner` — Known `n` and Unknown `n`)

In **Traditional Java**, `Scanner.nextInt()` skips whitespace and newlines automatically, so the same loop reads integers whether they appear on one line or across multiple lines:

```java
import java.util.Scanner;

public class ReadKnownSize {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
    }
}
```

When the number of inputs is **unknown** in advance (for example, reading integers until encountering sentinel `0`) without using dynamic collections, Traditional Java can read into a temporary buffer array `b` first to count `n`, then allocate `a` with exact size `n` and copy the elements:

```java
import java.util.Scanner;

public class ReadUnknownSize {
    public static void main(String[] args) {
        int[] a;
        int[] b = new int[100]; // temporary buffer to determine n
        int n = 0;
        Scanner sc = new Scanner(System.in);

        while (true) {
            int x = sc.nextInt();
            if (x == 0) {
                break;
            }
            b[n] = x;
            n++;
        }

        a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = b[i];
        }
    }
}
```

### 4.2 Printing Arrays

Printing an array reference directly (such as `IO.println(a)` or `System.out.println(a)`) outputs its inherited object representation (a type/class identifier plus a hash code, not a memory address or the array's elements).

* **Java 25 (`Arrays.toString`)**:

```java
import java.util.Arrays;

void main() {
    int[] values = {3, 8, 5};
    IO.println(Arrays.toString(values)); // [3, 8, 5]
}
```

* **Traditional Java (Loop with `System.out.printf` or `Arrays.toString`)**:

```java
for (int i = 0; i < a.length; i++) {
    System.out.printf("%d ", a[i]);
}
```

---

## 5. Copying, Slicing, Appending, Inserting, and Removing Elements

Because a Java array has a fixed length once created, resizing operations (appending, inserting, or removing) allocate a new array of the updated size and copy elements over.

### 5.1 Copying Arrays (Reference Aliasing Pitfall vs. Independent Copy)

Assigning `b = a` does **not** copy the array's contents—both `a` and `b` point to the **same** array object in memory, so modifying `b[0]` also modifies `a[0]`:

```java
// Pitfall: b and a share the same array
int[] a = {10, 20, 30};
int[] b = a;
b[0] = 100;
System.out.println(a[0]); // 100
```

To create an independent copy of a primitive array, allocate a new array and copy each element (or use `Arrays.copyOf`):

**Traditional Java (Manual Copy Method)**:

```java
public static int[] copy(int[] a) {
    int[] b = new int[a.length];
    for (int i = 0; i < b.length; i++) {
        b[i] = a[i];
    }
    return b;
}
```

**Java 25 (`Arrays.copyOf`)**:

```java
import java.util.Arrays;

int[] original = {10, 20, 30};
int[] independent = Arrays.copyOf(original, original.length);
```

*(Note: For arrays of object references, ordinary array-copy operations perform a **shallow copy**—they duplicate the container array, not the referenced objects themselves.)*

### 5.2 Slicing Subarrays

Java has no built-in slice operator (unlike Python's `a[1:3]`). You can copy a half-open range `[begin, end)` either with a manual loop or with `Arrays.copyOfRange`:

**Traditional Java (Manual `slice` Method)**:

```java
public static int[] slice(int[] a, int begin, int end) {
    int m = end - begin;
    int[] b = new int[m];
    for (int i = 0; i < m; i++) {
        b[i] = a[begin + i];
    }
    return b;
}
```

**Java 25 (`Arrays.copyOfRange`)**:

```java
import java.util.Arrays;

int[] a = {10, 20, 30, 40, 50, 60};
int[] b = Arrays.copyOfRange(a, 1, 3); // [20, 30]
```

### 5.3 Appending an Element to the End

Create a temporary array `b` of length `a.length + 1`, copy all elements from `a` into `b`, place the new value `x` at `b[b.length - 1]`, and return or reassign `b`:

```java
public static int[] append(int[] a, int x) {
    int[] b = new int[a.length + 1];
    for (int i = 0; i < a.length; i++) {
        b[i] = a[i];
    }
    b[b.length - 1] = x;
    return b;
}
```

### 5.4 Inserting an Element at Index `k`

Inserting at an arbitrary index `k` ($0 \le k \le a.\text{length}$) runs in $O(n)$ time (best case when appending at the end; worst case when prepending at index `0`):

```java
int[] a = {7, -2, 99, 10};
int x = 100;
int k = 1;

if (k >= 0 && k <= a.length) {
    int[] b = new int[a.length + 1];
    for (int i = a.length; i > k; i--) {
        b[i] = a[i - 1];
    }
    b[k] = x;
    for (int i = k - 1; i >= 0; i--) {
        b[i] = a[i];
    }
    a = b; // {7, 100, -2, 99, 10}
}
```

### 5.5 Removing an Element at Index `k`

Because Java arrays are created with exact length, removing the element at index `k` ($0 \le k \le a.\text{length} - 1$) allocates a new array `b` of length `a.length - 1` and copies elements before `k` directly (`b[i] = a[i]`) and elements after `k` shifted left by one slot (`b[i] = a[i + 1]`):

```java
int[] a = {7, 100, -2, 99, 10};
int k = 2;

if (k >= 0 && k <= a.length - 1) {
    int[] b = new int[a.length - 1];
    for (int i = 0; i < k; i++) {
        b[i] = a[i];
    }
    for (int i = k; i < a.length - 1; i++) {
        b[i] = a[i + 1];
    }
    a = b; // {7, 100, 99, 10}
}
```

---

## 6. Passing and Returning Arrays in Methods

Array references are **passed by value** in Java. A method receives a copy of the reference pointing to the same array object, so modifying `a[i]` inside the method updates the caller's array.

**Java 25**:

```java
void doubleValues(int[] a) {
    for (int i = 0; i < a.length; i++) {
        a[i] *= 2;
    }
}

int[] makeRange(int size) {
    int[] a = new int[size];
    for (int i = 0; i < a.length; i++) {
        a[i] = i;
    }
    return a;
}
```

**Traditional Java**:

```java
public class ArrayParamDemo {
    static void inc(int[] a) {
        for (int i = 0; i < a.length; i++) {
            a[i] *= 2;
        }
    }

    public static void main(String[] args) {
        int[] a = {10, 20, 30};
        inc(a);
        for (int i = 0; i < a.length; i++) {
            System.out.printf("%d ", a[i]); // 20 40 60
        }
    }
}
```

---

## 7. Common `java.util.Arrays` Utility Methods

`java.util.Arrays` provides static helper methods for printing, sorting, searching, copying, filling, and comparing arrays.

```java
import java.util.Arrays;

void main() {
    int[] a = {8, 2, 5};
    Arrays.sort(a);                            // [2, 5, 8]
    int pos = Arrays.binarySearch(a, 5);       // 1
    int[] extended = Arrays.copyOf(a, 5);      // [2, 5, 8, 0, 0]
    int[] slice = Arrays.copyOfRange(a, 1, 3); // [5, 8]
    IO.println(Arrays.equals(a, new int[] {2, 5, 8})); // true
    Arrays.fill(extended, -1);                 // [-1, -1, -1, -1, -1]
}
```

| Method | Effect |
| --- | --- |
| `Arrays.toString(a)` | Readable one-dimensional string representation |
| `Arrays.sort(a)` | Sort array in place (typically ascending natural order) |
| `Arrays.sort(a, from, to)` | Sort half-open range `[from, to)` |
| `Arrays.binarySearch(a, key)` | Search a **sorted** array; returns index if found, otherwise `-(insertionPoint) - 1` |
| `Arrays.fill(a, value)` | Set every element to `value` |
| `Arrays.fill(a, from, to, value)` | Fill half-open range `[from, to)` |
| `Arrays.equals(a, b)` | Compare equal length and corresponding element values |
| `Arrays.copyOf(a, n)` | New array truncated or default-padded to length `n` |
| `Arrays.copyOfRange(a, from, to)` | New copy of range `[from, to)`, with padding where permitted |
| `Arrays.deepToString(a)` / `deepEquals(a, b)` | Nested (multi-dimensional) array contents |

* **`binarySearch` requirements**: The array must be sorted in matching order beforehand; on an unsorted array, the result is undefined. If duplicates exist, there is no guarantee which matching index is returned.

---

## 8. Sorting: Bubble Sort and Built-in Sort

**Bubble sort** repeatedly compares adjacent pairs and swaps elements that are out of order. Each complete pass moves the largest remaining unsorted value into its final position at the end.

```java
void bubbleSort(int[] a) {
    for (int end = a.length - 1; end > 0; end--) {
        boolean swapped = false;
        for (int j = 0; j < end; j++) {
            if (a[j] > a[j + 1]) {
                int temporary = a[j];
                a[j] = a[j + 1];
                a[j + 1] = temporary;
                swapped = true;
            }
        }
        if (!swapped) {
            break;
        }
    }
}
```

* **Trace on `[4, 1, 3]`**:
  1. Compare `4` and `1`: swap → `[1, 4, 3]`.
  2. Compare `4` and `3`: swap → `[1, 3, 4]`.
  3. Next pass compares `1` and `3`: no swap (`swapped == false`) → stop early; sorted.
* **Complexity**: Worst-case comparisons grow quadratically as $O(n^2)$ with $O(1)$ extra working storage; the early-exit `swapped` flag allows already-sorted arrays to finish in one pass.

In production code, prefer `Arrays.sort` over writing a manual sort:

```java
int[] ascending = {4, 1, 3};
Arrays.sort(ascending);

Integer[] descending = {4, 1, 3};
Arrays.sort(descending, java.util.Collections.reverseOrder());
```

Note that comparator overloads (such as `Collections.reverseOrder()`) work on object arrays like `Integer[]`, **not** primitive arrays like `int[]`.

---

## 9. Core Array Processing Techniques

When solving problems on one-dimensional arrays, five standard traversal patterns cover most introductory tasks:

1. **Summation / Product (Accumulation)**: Initialize `ans = 0` (or `1` for products) before the loop, then update `ans += a[i]` for each element.
2. **Sentinel Technique (Finding Maximum / Minimum)**: Initialize `ans = a[0]` as the sentinel, then loop over `a` and update `if (a[i] > ans) ans = a[i];` (or `<` for minimum).
3. **Listing / Filtering**: Traverse the array and print or collect every element `a[i]` that satisfies a condition (for example, `a[i] % 2 == 0`).
4. **Flag Technique (Universal / Existential Checks)**:
   * *All elements satisfy a condition*: Initialize `boolean allPositive = true;`, scan the array for a counterexample (`if (a[i] <= 0)`), and set `allPositive = false; break;`.
   * *At least one element satisfies a condition*: Initialize `boolean found = false;`, scan for a matching element, and set `found = true; break;`.
5. **Counting Technique**: Initialize `int count = 0;`, traverse the array, and increment `count++` whenever an element satisfies the predicate (such as `isPrime(x)`).

---

## 10. Strings, Arrays of Objects/Records, and `String[] args`

Creating an array of a reference type (such as `new String[3]` or `new Student[3]`) allocates slots containing **`null` references**, not empty strings or constructed objects. Construct each element before calling methods on it.

**Java 25 (`record` and `IO.println`)**:

```java
record Student(String name, int score) {}

void main() {
    String[] tags = {"java", "git", "linux"};
    for (String tag : tags) {
        if ("git".equals(tag)) {
            IO.println("Found");
        }
    }

    Student[] students = new Student[2];
    students[0] = new Student("A", 81);
    students[1] = new Student("B", 92);
    for (Student student : students) {
        IO.println(student.name());
    }
}
```

### Command-Line Arguments (`String[] args`)

Both Java 25 instance `main` methods and Traditional Java `public static void main(String[] args)` accept command-line arguments as a `String[]`:

```java
// Save as Main.java and run: java Main.java one two
void main(String[] args) {
    for (String arg : args) {
        IO.println(arg);
    }
}
```

Always check `args.length` before indexing a specific argument position.

---

## 11. Quick Reference

| Concept | Java 25 Syntax | Traditional Java Syntax |
| --- | --- | --- |
| **Declare & create** | `int[] a = new int[5];` | `int[] a = new int[5];` |
| **Initializer list** | `int[] a = {1, 2};` | `int[] a = {1, 2};` |
| **Access / update** | `a[0]`, `a[0] = 7;` | `a[0]`, `a[0] = 7;` |
| **Length** | `a.length` | `a.length` |
| **Traverse values** | `for (int x : a) { IO.println(x); }` | `for (int x : a) { System.out.println(x); }` |
| **Read from console** | `Integer.parseInt(IO.readln(...))` | `Scanner sc = new Scanner(System.in); sc.nextInt();` |
| **Print array** | `IO.println(Arrays.toString(a));` | `System.out.println(Arrays.toString(a));` |
| **Copy** | `Arrays.copyOf(a, a.length)` | `Arrays.copyOf(a, a.length)` or manual loop |
| **Slice** | `Arrays.copyOfRange(a, from, to)` | Manual loop `slice(a, begin, end)` |
| **Sort / search** | `Arrays.sort(a)`, `Arrays.binarySearch(a, key)` | `Arrays.sort(a)`, `Arrays.binarySearch(a, key)` |
