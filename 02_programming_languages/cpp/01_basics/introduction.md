# Introduction to C++

## 1. Origins, Applications, and Compilation Model

C++ was created by **Bjarne Stroustrup** in **1985**, with **C++ 17** referenced as the standard version in the course. Because it compiles directly to machine-level instructions and gives programmers explicit control over memory, C++ is widely used in domains where performance and hardware efficiency are critical.

As outlined in Lecture 1, C++ is particularly suited for four major areas:

*   **System programming**: Building operating systems, drivers, and core system utilities.
*   **Resource-constrained systems**: Software running under strict memory or processing limits.
*   **Embedded systems**: Firmware and control software inside dedicated hardware devices.
*   **Large systems**: Complex, large-scale applications requiring predictable performance.

From a syntax and tooling perspective, C++ is **case sensitive** (meaning `myAge` and `myage` are treated as different identifiers) and **compiled**. A C++ source file (a plain-text file with a `.cpp` extension) cannot run directly on its own; a **compiler** must first translate the `.cpp` file into an object file (`.o`), and then convert that `.o` file into an **executable** program. Understanding this compilation step prepares you to write your first complete C++ program.

---

## 2. Anatomy of a Basic C++ Program

Every C++ program follows a strict structural skeleton so the compiler knows which libraries to load and where execution begins. Unlike languages such as Python, C++ requires you to explicitly include an input/output library, declare the standard namespace, and define a `main()` function as the entry point.

The following minimal example demonstrates how to display `"Hello, World!!!"` on the screen. Notice how `#include <iostream>` loads the input/output library, `using namespace std;` simplifies access to standard tools like `cout`, every statement ends with a semicolon (`;`), and `//` introduces a single-line comment:

```cpp
// L01P01.cpp
#include <iostream>
using namespace std;

int main()
{
    cout << "Hello, World!!!";
    return 0;
}
```

When a program needs to read user input, perform a calculation, and display a formatted result, it follows the **Input → Process → Output** pattern inside `main()`. The full `L01P01.cpp` example illustrates this complete structure by reading two integers `a` and `b`, computing their sum `c`, and printing the equation:

```cpp
// Declare the library for data input and output
#include<iostream>

// Declare the use of the std namespace
using namespace std;

// The main function where the program starts
int main()
{
    // Declare the variables needed for the program
    int a, b, c;
    // INPUT: read data into variables a and b
    cin >> a >> b;
    // PROCESS: calculate the sum of a and b, then assign it to variable c
    c = a + b;
    // OUTPUT: print the result
    cout << a << " + " << b << " = " << c;
    return 0;
}
```

> **Key Takeaway**: Every C++ program starts executing at `main()`, ends statements with `;`, and returns `0` at the end of `main()` to signal successful completion.

With the overall skeleton clear, the next step is understanding how programs store and name values in memory using variables.

---

## 3. Variables, Memory, and Naming Rules

A **variable** is a named storage location used to hold a calculation result or input value, and each variable occupies a dedicated **memory block** in **RAM**. In C++, you **must declare a variable's data type before using it**—if you try to use a variable without declaring it first, the compiler will reject the program.

The snippet below shows how Lecture 1 introduces variable declaration, assignment, and output in C++:

```cpp
int a;
a = 9 + 2;
cout << a;
```

To keep code readable and valid for the compiler, C++ enforces strict **naming conventions**:

*   **Allowed characters**: Only letters (`character`), digits (`digit`), and underscores (`_`).
*   **Starting character**: Must **not** begin with a digit.
*   **Forbidden characters**: No whitespace (`whitespace`) or special characters (such as `-`).
*   **Common styles**: `camelCase` (e.g., `myAge`) or `lower_case` (e.g., `my_age`).
*   **Case sensitivity**: Uppercase and lowercase letters are distinct.

Lecture 1 contrasts valid and invalid variable usage side by side. The first example correctly declares each variable with `int`, follows `camelCase`, and computes `myAge` from `thisYear` and `yearOfBirth`:

```cpp
int thisYear;
thisYear = 2018;
int yearOfBirth;
yearOfBirth = 1998;
int myAge;
myAge = thisYear - yearOfBirth;
cout << myAge;
```

By contrast, the following lines from the lecture illustrate common beginner mistakes that fail to compile in C++—including spaces in a variable name, starting a name with a digit, using a hyphen, referencing an undeclared variable (`thisYear` without declaration), and assigning to an undeclared variable (`ans`):

```cpp
int my age = 3;
bool 1styear = True;
int this-year = 2017;
cout << thisYear;
ans = 31;
```

Once you know how to name a variable properly, you must choose the right numeric data type to match the size of the numbers your program will handle.

---

## 4. Numeric Data Types and Ranges

Lecture 1 groups numbers into two main categories: **integers** (whole numbers, including negative numbers, `0`, and positive numbers such as `1`, `2`, `-5`, `1000`) and **floating-point numbers** (decimal numbers, including scientific notation such as `1.2`, `-0.5`, `2e2` for `200`, and `4E3` for `4000`). Because C++ allocates a fixed number of bytes in RAM for each type, every numeric type has a strict minimum and maximum value range.

The table below summarizes the **integer data types** in C++ from Lecture 1:

| Data Type | Size (bytes) | Value Range |
| :--- | :--- | :--- |
| `short` | 2 | `-32,768 ... 32,767` |
| `int` | 4 | `-2,147,483,648 ... 2,147,483,647` |
| `long` | 4 | `-2,147,483,648 ... 2,147,483,647` |
| `long long` | 8 | `-9,223,372,036,854,775,808 ... 9,223,372,036,854,775,807` |

When solving problems with potentially large integer inputs or sums, it is specifically recommended using **`long long`** in C++ rather than `int` to prevent integer overflow.

For decimal values, C++ provides two **floating-point data types** with different precision and range limits:

| Data Type | Size (bytes) | Value Range |
| :--- | :--- | :--- |
| `float` | 4 | $1.40239846 \times 10^{-45}$ ... $3.40282347 \times 10^{38}$ |
| `double` | 8 | $4.9406564584124654 \times 10^{-324}$ ... $1.7976931348623157 \times 10^{308}$ |

Choosing `double` is the standard practice in Lecture 1's examples whenever higher decimal precision is needed. Next, we examine how C++ reads these types from the user and prints them back out.

---

## 5. Standard Input and Output (`cin` and `cout`)

C++ handles console output with `cout` and console input with `cin`, both provided by `<iostream>`. Think of the stream operators as directional arrows: `<<` pushes data **out** to the screen, while `>>` pulls data **in** from the user's keyboard into variables.

### Printing Data and Chaining Outputs

You can print strings (enclosed in double quotes `"..."`) or numbers directly using `cout <<`:

```cpp
cout << "Hello, World!!!";
cout << 3;
cout << 3.14;
cout << 4E3;
```

To print multiple values and text labels in a single statement—for example, formatting `a = 5`, `b = 7`, and `c = 12` as `5 + 7 = 12`—chain multiple `<<` operators together:

```cpp
int a = 5;
int b = 7;
int c = a + b;
cout << a << " + " << b << " = " << c;
```

### Formatting Floating-Point Precision

When printing floating-point numbers to a fixed number of decimal places (such as 2 decimal places), `<iostream>` alone is not enough. Lecture 1 shows that you must also include `#include <iomanip>` and combine `fixed` with `setprecision(2)`:

```cpp
#include <iostream>
#include <iomanip>
using namespace std;

int main() {
    double x = 3.141592653589793238462;
    cout << fixed << setprecision(2) << x;
    return 0;
}
```

### Reading Multiple Inputs on One Line

To read two values entered on the same line (such as `7 8` for integers or `7.1 8.2` for floating-point numbers), chain the `>>` extraction operator with `cin`. Lecture 1 demonstrates both integer and `double` input patterns:

```cpp
// Reading two integers on the same line (e.g., 7 8)
#include <iostream>
using namespace std;
int a, b;
cin >> a >> b;
```

```cpp
// Reading two floating-point numbers on the same line (e.g., 7.1 8.2)
#include <iostream>
using namespace std;
double a, b;
cin >> a >> b;
```

With input and output established, the final piece of C++ syntax in Lecture 1 is performing arithmetic and updating variables.

---

## 6. Arithmetic, Division Rules, and Assignment Operators

C++ supports standard arithmetic operators—addition (`+`), subtraction (`-`), multiplication (`*`), division (`/`), and modulo/remainder (`%`)—along with parentheses `()` to control order of operations. Lecture 1 illustrates these core expressions:

```cpp
cout << (9 + 2);
cout << (9 - 2);
cout << (9 * 2);
cout << (1.0 * 9 / 2);
cout << (9 % 2);
cout << (9 / 2);
cout << (10 * (2 + 3) - 3);
```

### Classic Division vs. Floor Division

A crucial detail in C++ is that the **same `/` symbol** behaves differently depending on the types of its operands. Unlike Python, which separates `/` and `//`, C++ uses `/` for both classic (decimal) division and floor (integer) division:

| Division Type | Behavior in C++ | Lecture 1 Examples |
| :--- | :--- | :--- |
| **Classic division** | `/` when at least one operand is a floating-point number | `9.0 / 2`, `9 / 2.0`, `1.0 * 9 / 2`, `9.0 / 2.0` |
| **Floor division** | `/` when both operands are integers | `9 / 2` |

### Assignment and Compound Operators

The `=` operator evaluates the expression on the right and stores the result in the variable on the left (`a = b`). C++ also provides shorthand compound assignment operators (`+=`, `-=`, `*=`, `/=`, `%=`) as well as increment (`a++`, equivalent to `a = a + 1`) and decrement (`a--`, equivalent to `a = a - 1`).

Importantly, Lecture 1 explicitly notes that **C++ does not have** the exponentiation operator `**` or the floor-division operator `//` found in Python:

```cpp
int a;
a = 10;
a += 2;
cout << a;
a -= 2;
cout << a;
a *= 2;
cout << a;
a /= 2;
cout << a;
// C++ does not have the ** operator
// C++ does not have the // operator
a %= 2;
cout << a;
```

> **Key Takeaway**: Watch out for integer division (`9 / 2` performs floor division); multiply by `1.0` or use a decimal literal (`9.0 / 2`) whenever you need a floating-point result.

---

## 7. Compiling and Running from the Command Line

After writing your C++ source code in a text editor or IDE (such as Visual Studio Code), you can compile and run it directly from the command line. As explained in Lecture 1, the C++ compiler first compiles the `.cpp` source file into an object file (`.o`) and then links it into an executable file.

Use the `g++` command to compile `L01P01.cpp` into `L01P01.exe`, and then invoke the executable by name to run the program:

```bash
g++ -o L01P01.exe L01P01.cpp
```

```bash
L01P01.exe
```

Mastering these seven building blocks—program structure, variable declarations, numeric types, `cin`/`cout` streams, division rules, and `g++` compilation—gives you everything needed to solve the introductory programming exercises in Lecture 1.

---

## 8. Quick Reference Summary

| Syntax | Purpose |
| :--- | :--- |
| `#include <iostream>` / `using namespace std;` | Enable standard I/O and use `cin`/`cout` without `std::`. |
| `int main() { ... return 0; }` | Program entry point; `0` means success. |
| `int x = 5;` / `double y;` | Declare (and optionally initialize) variables of a given type. |
| `cout << a << " " << b << endl;` | Print and chain multiple outputs. |
| `cin >> a >> b;` | Read multiple whitespace-separated inputs. |
| `cout << fixed << setprecision(2) << x;` | Print with 2 decimal places (needs `<iomanip>`). |
| `9 / 2` vs. `9.0 / 2` | Integer (floor) division `4` vs. floating-point division `4.5`. |
| `a % b` | Remainder of integer division. |
| `x += 3;` / `x++;` | Compound assignment / increment. |
| `g++ -o prog.exe prog.cpp` | Compile source into an executable. |
