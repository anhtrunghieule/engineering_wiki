# Pointers in C++

This document summarizes all C++-related concepts, memory models, syntax rules, common pitfalls, and illustrative code examples.

> **Note on Memory Addresses:** Address numbers like `100`, `200`, or `300` in trace tables are hypothetical symbols used to illustrate concepts, not actual runtime addresses. Always distinguish between **a pointer variable itself** (which stores an address) and **the object located at that address**.

---

## 1. RAM, Memory Cells, and Addresses

### 1.1. Memory Model
* **RAM (Random Access Memory)** is modeled as a linear sequence of **memory cells**, where each cell holds **1 byte** and has its own unique address.
* RAM stores program instructions and data currently in use during execution.

| Example Address | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **Memory Cell (1 byte)** | `...` | `...` | `...` | `...` | `...` | `...` | `...` | `...` | `...` | `...` |

### 1.2. Calculating Addresses from Capacity
For a binary capacity of `512 MiB` (referred to as 512 MB in binary terms) under a byte-addressable model:
```text
512 * 1024 * 1024 = 536870912 = 2^29 bytes
First address = 0
Last address  = 536870912 - 1 = 536870911
```
* The last index is 1 less than the total number of cells because addressing starts at `0`.
* In real systems, programs typically operate on virtual addresses rather than directly accessing all physical addresses.

### 1.3. A Variable Occupies a Region of Memory
A variable has a name, data type, value, storage location (address), and size (spanning one or more consecutive bytes depending on `sizeof`):

```cpp
int a = 1234;
cout << a << "\n";        // value: 1234
cout << &a << "\n";       // address of a (system/run-dependent)
cout << sizeof(a);        // size in bytes (do not assume int is always 4 bytes)
```

---

## 2. Variables, Stack, and Lifetime

### 2.1. Step-by-Step Execution Trace
Local variables have **automatic storage duration** (conceptually illustrated on the stack):

```cpp
#include <iostream>
using namespace std;

int main() {
    int n;
    n = 2;
    float x = 1.2f;
    float y;
    y = x * n;
    cout << y << endl;
    return 0;
}
```

| Statement | `n` | `x` | `y` | Explanation |
| :--- | :---: | :---: | :---: | :--- |
| `int n;` | `?` | `-` | `-` | `n` is created, uninitialized. |
| `n = 2;` | `2` | `-` | `-` | Assigns `2` to `n`. |
| `float x = 1.2f;` | `2` | `1.2` | `-` | Initializes `x`. |
| `float y;` | `2` | `1.2` | `?` | `y` is created, uninitialized. |
| `y = x * n;` | `2` | `1.2` | `2.4` | Computes product and assigns to `y`. |
| `cout << y;` | `2` | `1.2` | `2.4` | Prints `2.4` with default formatting. |
| `return 0;` | `-` | `-` | `-` | `main` ends; local variables reach end of lifetime. |

*(Here `?` means uninitialized, and `-` means not yet created or lifetime ended.)*

### 2.2. Choosing Data Types by Meaning

| Storage Need | Lecture Declaration Examples |
| :--- | :--- |
| Age, GPA, boolean logic | `int age;`, `double gpa;`, `bool isPrimeA;` |
| Heights, prices, full name | `int heights[100];`, `double prices[100];`, `string fullName;` |
| User-defined types | `Fraction p1;`, `Product p1;` |
| Product list, 2D array | `Product a[100];`, `int a[100][100];` |

* `string` requires `#include <string>` and `using namespace std;`.
* User-defined types like `Fraction` and `Product` must be declared before use.

---

## 3. Pointer Declaration and Operators (`&` and `*`)

A **pointer** is a variable whose type allows it to store the memory address of an object of a compatible type `T`.
* Basic syntax: `T* p;` (or `T *p;`).

```cpp
int a = 1234;
int *pa;
pa = &a;

// The same initialization in one line:
int *p = &a;
```

```text
Address 200                 Address 100
+-----------+               +-----------+
|    100    | pa  --------> |   1234    | a
+-----------+               +-----------+
```

| Expression | Meaning | Illustrative Value |
| :--- | :--- | :--- |
| `a` | Value of the `int` object | `1234` |
| `&a` | Address of `a` | `100` |
| `pa` | Value of the pointer (stored address) | `100` |
| `&pa` | Address of pointer variable `pa` itself (type `int**`) | `200` |
| `*pa` | The `int` object at the address stored in `pa` | `1234` |
| `*a` | **Invalid** because `a` is an `int`, not a pointer | Compile error |

### 3.1. Address-of (`&`) and Dereference (`*`)
* **`&` (address-of)**: Retrieves the memory address of an object.
* **`*` (dereference)**: When used in an expression, accesses (reads or modifies) the object that a valid pointer points to. Note that `*` in a declaration specifies a pointer type—it is not a dereference operation.

```cpp
int a = 1234;
int *pa = &a;
*pa = 10;              // changes a itself
cout << a << endl;     // 10
cout << *pa << endl;   // 10
```

> **Slide Correction:** Writing `cout << *a;` fails to compile because `a` is an `int`, not a pointer.

---

## 4. Pointer Types, `nullptr`, and `sizeof`

### 4.1. Typed Pointers
Different pointer types determine what type of object the pointer can access. Uninitialized pointers must **not** be read or dereferenced until assigned a valid address.

```cpp
char *pc;       // pointer to char
int *pi;        // pointer to int
float *pf;      // pointer to float
Student *ps;    // pointer to Student (Student must be declared first)
```

### 4.2. Common Pointer States
```cpp
int n = 3;
int *p1 = &n;          // points to n
int *p2;               // uninitialized; do not read or dereference
int *p3 = nullptr;     // known null pointer (C++11+)

if (p1 != nullptr) cout << *p1; // 3
```

| State | Meaning | Safe to Dereference? |
| :--- | :--- | :---: |
| `p1 = &n` | Points to a live object `n` | Yes |
| `p2` (uninitialized) | Holds an indeterminate value (not safe to use) | **No** |
| `p3 = nullptr` | Null pointer; points to no object | **No** |
| Dangling pointer | Memory it pointed to has reached end of lifetime | **No** |

> **Notes:**
> * Prefer `nullptr` (C++11+) over `NULL`.
> * Checking `p != nullptr` only rules out null—it does **not** prove the pointer is non-dangling or valid.

### 4.3. Size of a Pointer (`sizeof`)
```cpp
cout << sizeof(char*) << "\n";
cout << sizeof(int*) << "\n";
cout << sizeof(float*) << "\n";
cout << sizeof(Student*) << "\n";
```
* Common examples: 16-bit systems (2 bytes), 32-bit systems (4 bytes), 64-bit systems (8 bytes).
* Actual pointer size depends on architecture, ABI, and compiler; C++ does not mandate all pointer types have the same size.
* **Distinction:** `sizeof(p)` measures the size of the pointer variable itself, whereas `sizeof(*p)` measures the size of the pointed-to object type (not the capacity of a dynamic array).

---

## 5. Dynamic Allocation with `new`

While `&` takes the address of an existing object, `new` requests memory from the free store (heap), constructs an object there, and returns a pointer to it.

```cpp
int a = 3;
int *pa = &a;          // refers to existing a
pa = new int;          // allocates a separate int on the free store
*pa = 5;
cout << a << " " << *pa << endl; // 3 5
delete pa;
pa = nullptr;
```

| Step | `a` (@100, stack) | `pa` (@200, stack) | Dynamic Object (@300, heap) |
| :--- | :---: | :---: | :---: |
| `int a = 3;` | `3` | `-` | `-` |
| `int *pa = &a;` | `3` | `100` | `-` |
| `pa = new int;` | `3` | `300` | Uninitialized |
| `*pa = 5;` | `3` | `300` | `5` |
| `delete pa;` | `3` | Dangling | Destroyed |
| `pa = nullptr;` | `3` | `nullptr` | Destroyed |

### 5.1. Ways to Allocate and Initialize a Dynamic `int`
```cpp
int *p1 = new int;     // uninitialized int
int *p2 = new int(3);  // initialized to 3
int *p3 = new int{};   // value-initialized to 0
delete p1; delete p2; delete p3;
```

### 5.2. Handling Allocation Failure (`std::nothrow`)
By default, `new int` throws `std::bad_alloc` if allocation fails rather than returning `nullptr`. To check for `nullptr` instead of catching an exception, use `std::nothrow` from `<new>`:

```cpp
#include <new>

int *p = new (std::nothrow) int(5);
if (p != nullptr) {
    cout << *p << endl;
    delete p;
}
```

---

## 6. `delete` and Memory Management Pitfalls

* `delete` destroys an object created by `new` and frees its memory; `delete[]` is used for `new[]`.
* Freeing memory does **not** automatically set any pointers pointing to it to `nullptr`.
* Always free dynamic memory when no longer needed to prevent **memory leaks** during program execution.

| Pitfall | Example | Consequence / How to Handle |
| :--- | :--- | :--- |
| Allocate without freeing | `p = new int(3);` | Memory leak if access to the allocation is lost. |
| `delete` non-`new` variable | `int a = 3; int* p = &a; delete p;` | **Undefined behavior.** Only `delete` matching `new` allocations. |
| Double delete | `p = new int(3); q = p; delete q; delete p;` | **Undefined behavior** (double free via aliases). |
| Overwriting pointer too early | `p = new int(3); p = new int(5); delete p;` | Leaks the `3` object; only frees `5`. |
| Reading uninitialized variable/pointer | `int a; cout << a; int* p; cout << *p;` | Unreliable / undefined behavior. Always initialize first. |
| Dereferencing `nullptr` or dangling pointer | `int* p = nullptr; cout << *p;` | **Undefined behavior.** Never dereference. |

### 6.1. Fixing Early Pointer Overwrite
```cpp
int *p = new int(3);
delete p;              // free first object before reassigning
p = new int(5);
cout << *p << endl;    // 5
delete p;
p = nullptr;
```

### 6.2. Aliases: Multiple Pointers to One Object
```cpp
int *pa = new int(3);
int *pb = pa;
*pb = 10;              // *pa is also 10
delete pb;             // frees the single allocation
pb = nullptr;
pa = nullptr;          // do NOT delete pa again
```

---

## 7. Single Dynamic Variables and 1D Dynamic Arrays

### 7.1. Single Dynamic Variable
```cpp
int *pa = new int;
*pa = 3;
*pa = *pa + 5;
cout << *pa << endl;   // 8
delete pa;
pa = nullptr;
```

### 7.2. Dynamic 1D Array (`new int[n]`)
Unlike fixed-size arrays (`int a[1000]`), `new int[n]` lets you choose the array size at runtime. Example with input `7, -4, 3`:

```cpp
int n;
cin >> n;
if (n < 2) return 1;

int *b = new int[n];
for (int i = 0; i < n; ++i) cin >> b[i];

cout << b[0] << endl;        // 7
cout << *b << endl;          // 7
cout << b[1] << endl;        // -4
cout << *(b + 1) << endl;    // -4
cout << b + 1 << endl;       // address of b[1]

delete[] b;
b = nullptr;
```

| Expression | Meaning |
| :--- | :--- |
| `b` | Address of the first element (`&b[0]`). |
| `b + i` | Address of the `i`-th element (advances by `i * sizeof(int)` bytes, not `i` bytes). |
| `b[i]` / `*(b + i)` | Two equivalent ways to access the `i`-th element (valid for `0 <= i < n`). |
| `b + n` | One-past-the-end address; valid for pointer comparison, **do not dereference**. |
| `delete[] b` | Frees the entire dynamic array allocated by `new[]`. |

---

## 8. Dynamic 2D Arrays (`int**`)

A fixed 2D array like `int a[1000][1000]` always allocates 1,000,000 elements. With `int** b`, you allocate an array of `m` row pointers (`int*`), and then allocate `n` elements (`int`) for each row.

```cpp
int m, n;
cin >> m >> n;
if (m <= 0 || n <= 0) return 1;

int **b = new int*[m];
for (int i = 0; i < m; ++i)
    b[i] = new int[n];

for (int i = 0; i < m; ++i)
    for (int j = 0; j < n; ++j)
        cin >> b[i][j];

cout << b[0][0] << endl;

// Must delete each row before deleting the row-pointer array
for (int i = 0; i < m; ++i)
    delete[] b[i];
delete[] b;
b = nullptr;
```

```text
b ---> [ b[0] | b[1] ]    (example: m = 2, n = 3)
          |      |
          v      +-----> [ 4 | 5 | 6 ]
       [ 1 | 2 | 3 ]
```

* `b` has type `int**`; `b[i]` has type `int*`; `b[i][j]` is an `int`.
* Rows are allocated separately and are not guaranteed to be contiguous with each other.
* **Slide Corrections:** Use `int m, n;` (not `int m, int n;`), read into `b[i][j]` (not `a[i][j]`), and loop `i < m` (number of rows) when deleting rows.
* In modern C++, `std::vector<std::vector<int>>` manages memory lifetimes automatically.

---

## 9. Pointers in Linked Lists and Trees

### 9.1. Singly Linked List
Each `Node` stores data and a `next` pointer to the following node:

```cpp
struct Node {
    int data;
    Node *next;
};

Node *head = new Node{10, nullptr};
head->next = new Node{20, nullptr};

for (Node *cur = head; cur != nullptr; cur = cur->next)
    cout << cur->data << " "; // 10 20

// Free all nodes: save next before deleting head
while (head != nullptr) {
    Node *next = head->next;
    delete head;
    head = next;
}
```

```text
head ---> [10 | next] ---> [20 | nullptr]
```

* `cur->data` is shorthand for `(*cur).data`.

### 9.2. Binary Tree
Each `Node` stores data along with `left` and `right` child pointers (shown as a separate example):

```cpp
struct Node {
    int data;
    Node *left;
    Node *right;
};

Node *root = new Node{10, nullptr, nullptr};
root->left = new Node{5, nullptr, nullptr};
root->right = new Node{15, nullptr, nullptr};

// For this small tree, delete children before root
delete root->left;
delete root->right;
delete root;
root = nullptr;
```

---

## 10. Quick Reference Summary

| Syntax | Purpose |
| :--- | :--- |
| `T *p = &x;` | Store the address of object `x` of compatible type `T`. |
| `p = nullptr;` | Represent a pointer that points to no object. |
| `*p;` / `*p = value;` | Read or write the object pointed to by `p`. |
| `new T` / `delete p;` | Allocate / destroy a single dynamic object. |
| `new T[n]` / `delete[] p;` | Allocate / destroy a dynamic 1D array. |
| `p + i` / `p[i]` | Address of / value at the `i`-th element within array bounds. |
| `T **p;` | Pointer to a pointer of type `T*` (e.g., for dynamic 2D arrays). |
| `p->member` | Access a `struct`/`class` member via a pointer (`(*p).member`). |
| `sizeof(p)` / `sizeof(*p)` | Size of the pointer variable / size of the pointed-to type. |
