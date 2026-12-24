# Introduction to Python: Foundations

Programming is the process of creating a **program** (or application)—a sequence of instructions that controls how a computer operates and helps people solve specific tasks. Python is introduced alongside C++ and Java as one of the core high-level languages for beginners, walking through how programs are structured, executed, and built around the **Input–Process–Output** model.

---

## 1. Why Python Stands Out for Beginners and Modern Development

Python was created by **Guido van Rossum** in **1991**, with **Python 3.7.0** released on **June 27, 2018**. Within the hierarchy of programming languages—ranging from machine language and assembly language up to high-level languages and natural language—Python sits as a high-level language specifically noted as well-suited for beginners (*newbies*).

Beyond its accessibility for newcomers, Python stands out in two major domains and enjoys strong industry adoption:

* **Key Application Areas**: Python is widely used in **AI / ML / DL** (Artificial Intelligence, Machine Learning, and Deep Learning) as well as **Web development**.
* **Language Popularity**: A 2019 Q3 ranking chart places **Python** at the top with a score of **24.27**, ahead of JavaScript (**23.18**), Java (**22.39**), C# (**8.41**), PHP (**7.19**), and C++ (**6.62**).

With this context established, the next step is seeing how Python's design translates into simpler, cleaner source code compared to compiled languages.

---

## 2. Writing and Running Your First Python Program

Building any program follows a five-step workflow: (1) understanding the problem (problem statement, input, output, time limit, and memory limit), (2) designing an algorithm using natural language, a flowchart diagram, or pseudo-code, (3) translating that algorithm into source code using a programming language and an IDE, (4) inspecting, debugging (using breakpoints, step over, step into, and watches), and fixing bugs, and (5) packaging and deploying the result as a desktop, web, or mobile application.

When moving to Step 3—writing source code—Python removes much of the boilerplate required by C++ and Java. Source code is simply a plain text file (with a `.py` extension for Python, such as `L01P01.py`) that can be written in any text editor or an **IDE** (*Integrated Development Environment* such as Visual Studio Code, which supports editing, compiling, running, and debugging).

```python
# L01P01.py
print("Hello, World!!!")
```

Compared to the equivalent "Hello, World!!!" programs in C++ and Java, Python offers three key syntactic simplifications:

* **No I/O Library Imports Needed**: Unlike C++ (which requires `#include <iostream>` and `using namespace std;`), Python does not need to include external libraries to perform basic input and output.
* **No `main()` Function Required**: Both C++ and Java require every program to begin inside a `main()` function (and Java additionally requires the class name to match the filename), whereas Python executes top-level statements directly.
* **No Semicolons at Statement Ends**: Python statements do not end with a semicolon (`;`), and comments are written using `#` rather than `//`.

Executing Python from the command line is equally direct. Rather than compiling source code into an object file (`.o`) and executable (`.exe`) via `g++` like C++, or compiling into a `.class` file via `javac` to run on the Java Virtual Machine (JVM) like Java, Python runs directly from the source file:

```bash
python L01P01.py
```

Once a program can run and display text, the next fundamental building block is storing and representing different kinds of data in memory.

---

## 3. Core Data Types and Dynamic Variables

Python works with two foundational categories of data—**strings** and **numbers**—stored in **variables** (named locations in RAM that hold computation results).

### Strings and Numbers

A **string** is text enclosed in double quotes, such as `"Hello, World!!!"`. Strings are used to store sentences, paragraphs, student names, addresses, or product names.

For numerical data, there are two common types:

* **Integer**: Whole numbers, including negative numbers, zero (`0`), and positive numbers (for example: `1`, `2`, `-5`, `1000`).
* **Floating-Point Number**: Real numbers, including decimal and scientific notation forms (for example: `1.2`, `-0.5`, `2e2` representing `200`, and `4E3` representing `4000`).

### Dynamic Typing and Unlimited Number Size

Python handles variables very differently from statically typed languages like C++ and Java. In C++ and Java, programmers must explicitly declare a variable's type (such as `int`, `float`, or `double`), and floating-point types have fixed byte sizes and value ranges (`float` uses 4 bytes; `double` uses 8 bytes). In Python, **variables do not need to be declared** before use; a variable's data type is automatically determined when a value is assigned to it. Furthermore, **integer and floating-point number types in Python have no limit on value size**.

This contrast is illustrated when assigning and computing `myAge`:

```python
# No declaration needed
a = 9 + 2
print(a)
```

```python
thisYear = 2018
yearOfBirth = 1998
myAge = thisYear - yearOfBirth
print(myAge)
```

### Variable Naming Rules and Case Sensitivity

Even though Python does not require type declarations, variable names must follow strict naming conventions:

* **Allowed Characters**: Use only letters, digits, and the underscore character (`_`).
* **No Leading Digits**: Variable names cannot start with a digit.
* **No Spaces or Special Characters**: Whitespace and symbols such as hyphens (`-`) are not permitted.
* **Common Styles**: Programmers typically use `camelCase` (such as `myAge`) or `lower_case` (such as `my_age`).
* **Case Sensitivity**: Like C++ and Java, Python is **case-sensitive**, meaning uppercase and lowercase letters are treated as distinct.

Specific examples of invalid variable usage to avoid include containing spaces (`my age = 3`), starting with a digit (`1styear = True`), using a hyphen (`this-year = 2017`), or referencing an unassigned variable name (`print(thisYear)` without defining `thisYear` first).

With variables and data types in place, the "Process" stage of a program relies on operators to compute new values.

---

## 4. Arithmetic and Assignment Operators

Python supports standard arithmetic operations as well as dedicated operators for exponentiation and floor division. These operators can be demonstrated using `print()` statements:

```python
print(9 + 2)
print(9 - 2)
print(9 * 2)
print(9 / 2)
print(9 % 2)
print(9.0 % 2.0)
print(9 ** 2)
print(9 // 2)
print(9.0 // 2.0)
print(10 * (2 + 3) - 3)
```

### Classic Division vs. Floor Division

A critical difference between Python and C++/Java lies in how division is written. In C++ and Java, the `/` operator performs integer (floor) division when both operands are integers, requiring a floating-point operand (such as `9.0 / 2` or `1.0 * 9 / 2`) to obtain a real-number result. Python separates these two operations into distinct operators:

| Division Type | C++ and Java | Python |
| :--- | :--- | :--- |
| **Classic division** (real-number result) | Uses `/` with at least one float (`9.0 / 2`, `9 / 2.0`, `1.0 * 9 / 2`, `9.0 / 2.0`) | Uses `/` (`9 / 2`) |
| **Floor division** (integer quotient) | Uses `/` with integers (`9 / 2`) | Uses `//` (`9 // 2`) |

### Assignment and Compound Operators

The basic assignment operator `a = b` evaluates the expression on the right (`b`) and stores the result in variable `a`. Python also supports compound assignment operators that update a variable in place, including two operators (`**=` and `//=`) that do not exist in C++ or Java. Conversely, the increment (`a++`) and decrement (`a--`) operators belong to C++ and Java rather than Python.

| Operator | Equivalent Expression | Language Note |
| :--- | :--- | :--- |
| `a = b` | Assigns `b` to `a` | Standard assignment |
| `a += b` | `a = a + b` | Supported in C++, Java, Python |
| `a -= b` | `a = a - b` | Supported in C++, Java, Python |
| `a *= b` | `a = a * b` | Supported in C++, Java, Python |
| `a /= b` | `a = a / b` | Supported in C++, Java, Python |
| `a %= b` | `a = a % b` | Supported in C++, Java, Python |
| `a **= b` | `a = a ** b` | Python-specific |
| `a //= b` | `a = a // b` | Python-specific |

All of these compound operators can be used together in a single Python snippet:

```python
# No declaration needed
a = 10
a += 2
print(a)
a -= 2
print(a)
a *= 2
print(a)
a /= 2
print(a)
a **= 2
print(a)
a //= 2
print(a)
a %= 2
print(a)
```

To make programs interactive, these calculations must be paired with reading user input and formatting the resulting output.

---

## 5. Handling Input and Formatted Output

In the Input–Process–Output model, Python uses `input()` to read data from the keyboard and `print()` to display results on the screen.

### Printing Numbers, Multiple Values, and Decimal Precision

Simple values—whether strings, integers, or floating-point numbers—can be passed directly to `print()`:

```python
print(3)
print(3.14)
print(4E3)
```

When printing multiple values in a single formatted line—such as displaying `5 + 7 = 12` for `a = 5`, `b = 7`, and `c = a + b`—Python provides two formatting approaches.

#### Method 1: f-string Formatting

Using an f-string allows variables to be embedded directly inside curly braces `{}`:

```python
a = 5
b = 7
c = a + b
print(f"{a} + {b} = {c}")
```

#### Method 2: `.format()` Method

Alternatively, `.format()` substitutes positional placeholders `{0}`, `{1}`, and `{2}` with the corresponding arguments:

```python
a = 5
b = 7
c = a + b
print("{0} + {1} = {2}".format(a, b, c))
```

Both approaches also support controlling floating-point decimal precision. To print `x = 3.141592653589793238462` rounded to two decimal places:

```python
x = 3.141592653589793238462
print(f"{x:.2f}")
```

```python
x = 3.141592653589793238462
print("{0:.2f}".format(x))
```

### Reading Keyboard Input Across Lines and on a Single Line

How you read numerical input in Python depends on whether the values appear on separate lines or on the same line.

#### Reading Two Numbers on Separate Lines

Call `input()` separately for each value and convert it using `int()` for integers or `float()` for real numbers:

```python
a = int(input())
b = int(input())
```

```python
a = float(input())
b = float(input())
```

#### Reading Two Numbers on the Same Line

When two values appear on the same line (such as `7 8` or `7.1 8.2`), use `input().split()` to split the line into tokens and `map()` to convert each token to `int` or `float`:

```python
a,b = map(int, input().split())
```

```python
a,b = map(float, input().split())
```

---

## 6. Key Terminology

To build fluency with programming concepts across Python, C++, and Java, below is a core vocabulary list:

* **Program Structure & Execution**: Program, Application, Programming, Instruction, Algorithm, Source code, Compiler, Interpreter, Software process, Text editor, IDE, Developer.
* **Data & Variables**: Library, Operator, Data type, Integer, Floating point number, String, Variable, Memory / RAM, Memory block.
* **Syntax & Naming**: Character, Digit, Underscore, Whitespace, Case sensitive, Case insensitive, Naming convention.

---

## 7. Quick Reference

| Concept | Python Syntax |
| --- | --- |
| **Program entry point** | Top-level statements execute directly (no `main()` or I/O imports required) |
| **Single-line comment** | `# comment` |
| **Declare a variable** | `n = 3` (dynamically typed; no type declaration needed) |
| **Core data types** | `10` (integer), `3.14` / `4E3` (float), `"Hello, World!!!"` (string) |
| **Classic vs. floor division** | `9 / 2` (classic division → `4.5`), `9 // 2` (floor division → `4`) |
| **Exponentiation & remainder** | `9 ** 2` (power), `9 % 2` (modulo) |
| **Compound assignment** | `a += 2`, `a -= 2`, `a *= 2`, `a /= 2`, `a **= 2`, `a //= 2`, `a %= 2` |
| **Print** | `print("Hello, World!!!")`, `print(3.14)` |
| **Formatted print** | `print(f"{a} + {b} = {c}")` or `print("{0} + {1} = {2}".format(a, b, c))` |
| **Decimal precision** | `print(f"{x:.2f}")` or `print("{0:.2f}".format(x))` |
| **Read input (separate lines)** | `a = int(input())` / `a = float(input())` |
| **Read input (same line)** | `a, b = map(int, input().split())` / `a, b = map(float, input().split())` |
| **Run program** | `python L01P01.py` |
