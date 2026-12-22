# User-Defined Functions in C++

This document summarizes all C++-related concepts, syntax rules, parameter-passing mechanisms, multi-file organization, and illustrative code examples.

---

## 1. Overview & Purpose of Functions

* A **function** is a block of code grouped together and given a name.
* You **declare** and **define** a function once, and **call (invoke)** it multiple times with different arguments.
* **Why use functions?**
  * **Avoid code duplication**: Makes code easier to maintain and update later (e.g., optimizing a prime check from `i < n` to `sqrt(n)` in one place rather than multiple copied blocks).
  * **Modularize programs**: Splits long `main()` code into smaller, readable **subprograms**.

### Built-in Functions in C++
C++ provides many built-in math functions (e.g., via `<math.h>` / `<cmath>`):
* `sin()`, `sqrt()`, `pow()`, `log()`, `round()`, `abs()`, etc.

---

## 2. Steps to Create & Use a Function

1. **Function declaration** (*Function prototype*)
2. **Function definition** (*Function implementation*)
3. **Function call** (*Function execution*)

### Syntax
```cpp
return_type nameOfFunction(type arg1, type arg2){
    // Processing statements;
    // Use return to return the result;
}
```
* **`nameOfFunction`**: Follows variable naming rules; should use a **verb** (unlike variables, which should use nouns).
* **`arg1, arg2`**: Input parameters.
* **`return`**: Terminates the function and returns the computed value.
* **Return type**: In C++, you must declare the data type of the return value (`int`, `float`, `bool`, `double`, etc.). If the function does not return any value, use **`void`**.

---

## 3. Basic Example & Common Mistake

### Example: Adding Two Integers (C++)
```cpp
// Function declaration and definition
int add(int num1, int num2){
    int num3;
    num3 = num1 + num2;
    return num3;
}

// Calling the function
int main(){
    int a, b, c;
    cin >> a >> b;
    c = add(a, b);
    cout << c;
    return 0;
}
```

### What's Wrong? (C++)
```cpp
// Function declaration and definition
int add(int num1, int num2){
    int num3;
    num3 = num1 + num2;
    return num3;
}

// Calling the function
int main(){
    int a, b, c;
    cin >> a >> b;
    add(int a, int b);  // Error: do not include data types when calling; return value is not assigned to c
    cout << c;
    return 0;
}
```
* **Issues**:
  1. Types (`int`) must **not** be included in a function call — write `add(a, b)`, not `add(int a, int b)`.
  2. The return value of `add(a, b)` is not stored in `c` (`c = add(a, b);`), so `c` remains uninitialized.

---

## 4. Illustrative Programs

### Sum of Prime Numbers Less Than `n`
```cpp
bool isPrime(int k){
    bool flag = true;
    if(k < 2){
        flag = false;
    }else{
        for(int i = 2; i < k; i++){
            if(k % i == 0){
                flag = false;
            }
        }
    }
    return flag;
}

int main(){
    int n;
    cin >> n;
    int sum = 0;
    for(int i = 1; i < n; i++){
        bool flag = isPrime(i);
        if(flag == true){
            sum += i;
        }
    }
    cout << sum;
    return 0;
}
```

### Nearest Prime Number
```cpp
bool isPrime(int k){
    bool flag = true;
    if(k < 2){
        flag = false;
    }else{
        for(int i = 2; i < k; i++){
            if(k % i == 0){
                flag = false;
            }
        }
    }
    return flag;
}

int main(){
    int n, n1, n2, ans;
    cin >> n;
    n1 = n2 = ans = n;
    while(1 < 2){
        if(isPrime(n1) == true){
            ans = n1;
            break;
        }
        else{
            n1 -= 1;
        }
        if(isPrime(n2) == true){
            ans = n2;
            break;
        }
        else{
            n2 += 1;
        }
    }
    cout << ans;
}
```

---

## 5. Important Notes & C++ Rules

### Note 1: Local Variables (`local variable`)
A variable created inside a block or function is **local** to that function and cannot be accessed outside it.

```cpp
// Function definition
int add(int num1, int num2){
    int num3 = num1 + num2;
    return num3;
}

// Calling the function
int main() {
    int a = 4;
    int b = 5;
    int c = add(a, b);
    cout << num1 << endl;
    cout << num2 << endl;
    cout << num3 << endl;
    return 0;
}
// Compile-time error:
// error: use of undeclared identifier 'num1'
// error: use of undeclared identifier 'num2'
// error: use of undeclared identifier 'num3'
```

---

### Note 2: Global Variables (`global variable`)
A global variable is declared **outside all functions** and can be read or modified by any function.

```cpp
// Global variable
int x = 8;

// Function definition
void testGlobal(){
    cout << x + 2;
}

// Calling the function
int main(){
    testGlobal();
    cout << x * 2;
    return 0;
}
```

#### Modifying a Global Variable Inside a Function
```cpp
int x = 8;

void testGlobal(){
    x = 10;
}

int main(){
    cout << x << endl;  // 8
    testGlobal();
    cout << x << endl;  // 10
    return 0;
}
```

---

### Note 3: Default Arguments (`default argument`)
C++ allows specifying default values for parameters when arguments are omitted in the call.

```cpp
#include <math.h>

double powerOf(double x, int y = 2) {
    return pow(x, y);
}

int main() {
    cout << powerOf(3) << endl;     // Uses default y = 2 -> 9
    cout << powerOf(3, 4) << endl;  // Uses y = 4 -> 81
}
```

---

### Note 4: Function Overloading (`overloading functions`)
Overloaded functions share the **same name** but differ in the **number of parameters** or **parameter data types**.

```cpp
int add(int x);
int add(int x, int y);
double add(int x, double y);

int main() {
    int x = 3;
    int y1 = 5;
    double y2 = 3.14;
    cout << add(x) << endl;
    cout << add(x, y1) << endl;
    cout << add(x, y2) << endl;
    return 0;
}

int add(int x){
    return x + 1;
}

int add(int x, int y){
    return x*10 + y;
}

double add(int x, double y){
    return x + y;
}
```
* **Invalid overloads** (differing only by parameter name or return type):
```cpp
int add(int x);
int add(int y);     // error
double add(int x);  // error
```

---

### Note 5: Splitting Code into Multiple Files
In C++, functions can be separated into header (`.h`) and implementation (`.cpp`) files using include guards:

```cpp
// Function.h
#ifndef _FUNCTION_H_
#define _FUNCTION_H_

#include <iostream>
#include <math.h>
using namespace std;

bool isPrime(int n);

#endif
```

```cpp
// Function.cpp
#include "Function.h"

bool isPrime(int n){
    if(n < 2)
        return false;
    for(int i = 2; i < sqrt((double)n) + 1; i++){
        if(n % i == 0)
            return false;
    }
    return true;
}
```

```cpp
// Solution.cpp
#include "Function.h"

int main() {
    int n;
    cin >> n;
    bool ans = isPrime(n);
    if(ans)
        cout << "YES" << endl;
    else
        cout << "NO" << endl;
    return 0;
}
```

---

### Note 6: Modifying Parameter Values (Pass by Value vs. Pass by Reference)

#### Type 1: Pass by Value (`int x`)
Modifying the parameter inside the function does **not** affect the original argument outside, because the parameter has a **different memory address** (a copy).

```cpp
void f1(int a){
    a = 5;
}

int main(){
    int x = 10;
    f1(x);
    cout << x;
    // x will still be 10
    return 0;
}
```

**Memory Address Explanation:**
```cpp
void f1(int a){
    cout << "Inside f1()-1: " << &a << endl;
    a = 5;
    cout << "Inside f1()-2: " << &a << endl;
}

int main(){
    int x = 10;
    cout << "Before f1(): " << &x << endl;
    f1(x);
    cout << "After f1(): " << &x << endl;
    cout << x;
    // x will still be 10
    return 0;
}
// Before f1(): 0x7ff7b63e91d8
// Inside f1()-1: 0x7ff7b63e91ac
// Inside f1()-2: 0x7ff7b63e91ac
// After f1(): 0x7ff7b63e91d8
```

#### Type 2: Pass by Reference (`int &x`)
Modifying the parameter inside the function **does** change the original argument outside, because both share the **exact same memory address**.

```cpp
void f2(int& a){
    a = 5;
}

int main(){
    int x = 10;
    f2(x);
    cout << x;
    // x will be changed to 5
    return 0;
}
```

**Memory Address Explanation:**
```cpp
void f2(int& a){
    cout << "Inside f2()-1: " << &a << endl;
    a = 5;
    cout << "Inside f2()-2: " << &a << endl;
}

int main(){
    int x = 10;
    cout << "Before f2(): " << &x << endl;
    f2(x);
    cout << "After f2(): " << &x << endl;
    cout << x;
    // x will be changed to 5
    return 0;
}
// Before f2(): 0x7ff7bd3581d8
// Inside f2()-1: 0x7ff7bd3581d8
// Inside f2()-2: 0x7ff7bd3581d8
// After f2(): 0x7ff7bd3581d8
```

#### Type 2: Arrays (`int a[]`)
When an array is passed to a function, modifying its elements inside the function modifies the original array.

```cpp
void f3(int a[]){
    a[0] = 5;
}

int main(){
    int x[] = {1, 2, 3};
    f3(x);
    cout << x[0];
    // x[0] will be changed to 5
    return 0;
}
```

---

### Note 7: Returning Multiple Values from a Function
C++ does **not** allow a function to return multiple values directly at the same time. To achieve this, you must use **pass by reference** (`&`).

#### Pass by Value (Does NOT swap outside `swap()`)
```cpp
void swap(int x, int y){
    int temp = x;
    x = y;
    y = temp;
    cout << "Inside swap(): " << x << " " << y << endl;
}

int main(){
    int a = 3, b = 5;
    cout << "Before swap(): " << a << " " << b << endl;
    swap(a, b);
    cout << "After swap(): " << a << " " << b << endl;
    return 0;
}
// Before swap(): 3 5
// Inside swap(): 5 3
// After swap(): 3 5
```

#### Pass by Reference (Swaps `a` and `b` in `main()`)
```cpp
void swap(int &x, int &y){
    int temp = x;
    x = y;
    y = temp;
    cout << "Inside swap(): " << x << " " << y << endl;
}

int main(){
    int a = 3, b = 5;
    cout << "Before swap(): " << a << " " << b << endl;
    swap(a, b);
    cout << "After swap(): " << a << " " << b << endl;
    return 0;
}
// Before swap(): 3 5
// Inside swap(): 5 3
// After swap(): 5 3
```

---

## 6. Quick Reference Summary

| Syntax | Purpose |
| :--- | :--- |
| `int add(int a, int b) { return a + b; }` | Define a function with return type, name, and parameters. |
| `int add(int a, int b);` | Declare a prototype before use (definition can come later). |
| `void f() { ... }` | Function that returns no value. |
| `int x = 0;` inside / outside functions | Local variable (function scope) / global variable (whole file). |
| `double f(double x, int p = 2);` | Default argument for trailing parameters. |
| `int f(int);` / `double f(double);` | Overloading: same name, different parameter lists. |
| `void f(int x)` | Pass by value: changes do not affect the caller. |
| `void f(int &x)` | Pass by reference: changes affect the caller's variable. |
| `void f(int a[], int n)` | Arrays are passed by address; changes affect the caller. |
| `#ifndef H` / `#define H` / `#endif` + `#include "Function.h"` | Header guard and splitting code into multiple files. |
