# Arrays in C++

This document summarizes all C++-related concepts, syntax rules, array processing techniques, common operations, and illustrative code examples.

---

## 1. Overview & Concept of 1D Arrays

* A **1D array** represents a contiguous sequence of data objects of the same type (e.g., student heights, weights, or product information).
* **Why use arrays?**
  * Separates the process of **reading** a list of elements from **processing** them (e.g., summing values).
  * Avoids declaring individual variables (`x1, x2, x3, ..., xn`), which is impractical when `n` is not known in advance.

---

## 2. Array Declaration & Initialization in C++

### Creating an Array of 3 Integers
```cpp
// Method 1: Initialize directly with values
int a[] = {10, 20, 30};
int n = 3;

// Method 2: Declare fixed capacity and assign values
int a[100];
int n = 3;
a[0] = 10;
a[1] = 20;
a[2] = 30;
```

### Key Rules in C++
* You **must declare the data type** of each element (e.g., `int`, `double`, `Product`, etc.).
* The array capacity **must be a specific size known at compile time**—do not use a variable:
  ```cpp
  int n;
  cin >> n;
  int a[n]; // Invalid

  int n = 3;
  int a[n]; // Invalid
  ```
* Declare an additional integer variable `n` to store the **actual number of elements** in array `a` (e.g., `n <= 100`).

### Creating an Empty Array
```cpp
int a[100];
int n = 0;
```

### Determining the Number of Elements
```cpp
int a[100] = {10, 20, 30};
int n = 3;
cout << n;
```

---

## 3. Accessing Elements & Indexing

* Use the `[index]` operator to access an element.
* Indices start at **`0`**. If an array has `n` elements, valid indices are `0, 1, 2, ..., n - 1`.

### Valid Index Example
```cpp
int a[] = {10, 20, 30, 40};
int n = 4;
cout << a[0];
cout << a[3];
a[3] = 77;
```

### Out-of-Range & Negative Indices (Garbage Values)
In C++, accessing an index outside `[0, n - 1]` or using a negative index does **not** raise an exception like Java or Python—it returns a **garbage value**:
```cpp
int a[] = {10, 20, 30, 40};
int n = 4;
cout << a[4];
cout << a[10];
// Garbage value

cout << a[-1];
cout << a[-2];
cout << a[-3];
cout << a[-4];
// Garbage value

int a2[100] = {10, 20, 30, 40};
cout << a2[-5];
cout << a2[-10];
// Garbage value
```

---

## 4. Traversing & Reading Arrays

### Traversing an Array

**Method 1: Index-based `for` loop**
```cpp
int a[] = {10, 20, 30, 40};
int n = 4;
for(int i = 0; i < n; i++){
    cout << a[i] << endl;
}
```

**Method 2: Range-based `for` loop**
```cpp
int a[] = {10, 20, 30, 40};
for(int x: a){
    cout << x << endl;
}
```

### Reading an Integer Array (Known `n`)
Works whether elements are on a single line or across multiple lines:
```cpp
int a[100];
int n = 0;
cin >> n;
for(int i = 0; i < n; i++)
    cin >> a[i];
```

### Reading an Integer Array Until `0` (Unknown `n`)
```cpp
int a[100];
int n = 0;
int x = 0;
while(true){
    cin >> x;
    if(x == 0){
        break;
    }
    a[n] = x;
    n++;
}
```

---

## 5. Array Processing Techniques

### Summation Technique: Sum of Likes
Read `n` and an array `a` of `n` integers representing likes on Facebook posts, then compute the total likes.

```cpp
#include<iostream>
using namespace std;
int main(){
    int a[1000];
    int n;
    cin >> n;
    for(int i = 0; i < n; i++){
        cin >> a[i];
    }
    int ans = 0;
    for(int i = 0; i < n; i++){
        ans += a[i];
    }
    cout << ans;
    return 0;
}
```

### Sentinel Technique: Find Post with Most Likes
1. Read array `a`.
2. Initialize sentinel: `ans = a[0]`.
3. Loop through `a`: if `a[i] > ans`, update `ans = a[i]`.
4. Print `ans`.

### Listing Technique: List Elements Divisible by 2
1. Read array `a`.
2. Loop through `a[i]`: if `a[i]` is even (`a[i] % 2 == 0`), print `a[i]`.

### Flag Technique: Check if All Posts Have Likes
Check whether all `n` posts have at least 1 like (no post has `0` likes):
1. Read array `a`.
2. Initialize flag: `allPositive = true`.
3. Loop through `a[i]`: if `a[i] == 0`, set `allPositive = false`.
4. Print the result based on `allPositive`.

### Counting Technique: Count Prime Numbers
1. Read array `a`.
2. Initialize counter: `count = 0`.
3. Loop through each element `x` in `a`: if `isPrime(x)` is true, increment `count` by 1.
4. Print `count`.

---

## 6. Important Notes & Array Operations in C++

### 1. Copying Data Between Two Arrays
* **Wrong (Compile-time Error)**: Assigning `b = a` directly causes a compile-time error in C++.
  ```cpp
  int a[100] = {10, 20, 30};
  int n = 3;
  int b[100];
  int m = 0;
  b = a; // Compile-time error!
  ```
* **Correct**: Use a loop to copy each element `a[i]` to `b[i]`:
  ```cpp
  void copy(int a[], int n, int b[], int &m){
      m = n;
      for(int i = 0; i < m; i++)
          b[i] = a[i];
  }

  int a[100] = {10, 20, 30};
  int n = 3;
  int b[100];
  int m = 0;
  copy(a, n, b, m);
  ```

### 2. Slicing
C++ does **not** support a slicing operator. Use a loop to copy elements from `begin` to `end - 1` into a new array:
```cpp
void slice(int a[], int n, int begin, int end, int b[], int &m){
    m = end - begin;
    for(int i = 0; i < m; i++)
        b[i] = a[begin + i];
}

int a[] = {10, 20, 30, 40, 50, 60};
int n = 6;
int begin = 1, end = 3;
int b[100];
int m = 0;
slice(a, n, begin, end, b, m);
```

### 3. Appending an Element to the End
If `n` is less than the maximum array capacity, increment `n` by 1 and assign `a[n - 1] = x`:
```cpp
void append(int a[], int &n, int x){
    n++;
    a[n - 1] = x;
}

int a[100] = {10, 20, 30};
int n = 3;
append(a, n, 40);
```

### 4. Passing an Array as a Function Parameter
When passing an array `a` to a function in C++, modifying `a[i]` inside the function **also modifies the original array** outside the function:
```cpp
void inc(int a[], int n){
    for(int i = 0; i < n; i++){
        a[i] *= 2;
    }
}

int main(){
    int a[] = {10, 20, 30};
    int n = 3;
    for(int i = 0; i < n; i++){
        cout << a[i] << " ";
    }
    inc(a, n);
    for(int i = 0; i < n; i++){
        cout << a[i] << " ";
    }
    return 0;
}
```

### 5. Inserting an Element at Position `k`
* **Time complexity**: `O(n)` (Best case: `append()` at the end; Worst case: `prepend()` at the beginning).
* Since C++ arrays are pre-allocated with extra slots, shift elements to the right by 1 slot from `n` down to `k + 1`, place `x` at `a[k]`, and increment `n`:
```cpp
int a[100] = {7, -2, 99, 10};
int n = 4;
int x = 100;
int k = 1;
if(k >= 0 && k <= n){
    for(int i = n; i > k; i--)
        a[i] = a[i - 1];
    a[k] = x;
    n++;
}
```

### 6. Removing an Element at Position `k`
Shift elements to the left by 1 slot from `k` to `n - 2` to overwrite position `k`, then decrement `n`:
```cpp
int a[100] = {7, 100, -2, 99, 10};
int n = 5;
int k = 2;
if(k >= 0 && k <= n - 1){
    for(int i = k; i < n - 1; i++)
        a[i] = a[i + 1];
    n--;
}
```

---

## 7. Quick Reference Summary

| Syntax | Purpose |
| :--- | :--- |
| `int a[3] = {1, 2, 3};` | Declare and initialize a fixed-size 1D array. |
| `int a[100] = {};` | Create a zero-initialized array. |
| `sizeof(a) / sizeof(a[0])` | Number of elements (only for real arrays, not parameters). |
| `a[i]` | Access element `i`; valid range `0 .. n - 1` (no bounds check). |
| `for (int i = 0; i < n; i++)` / `for (int x : a)` | Traverse by index / by element. |
| `for (int i = 0; i < n; i++) b[i] = a[i];` | Copy element by element (no `b = a`). |
| `a[n++] = x;` | Append to the end (capacity permitting). |
| `void f(int a[], int n)` | Pass an array together with its size. |
| Shift right from `n` to `k`, then `a[k] = x; n++;` | Insert at position `k`. |
| Shift left from `k`, then `n--;` | Remove at position `k`. |
