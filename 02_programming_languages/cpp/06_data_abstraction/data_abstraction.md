# Data Abstraction in C++

This document summarizes all C++-related concepts, syntax rules, object-oriented fundamentals, `struct` vs. `class` usage, and illustrative code examples.

---

## 1. Why Data Abstraction?

**Data abstraction** models a real-world entity by bundling related attributes (data) and behaviors (operations) into a single custom data type, while optionally controlling access through methods.

| Entity | Separate Variables | Class / Struct Representation |
| :--- | :--- | :--- |
| Fraction | `num1, denom1; num2, denom2` | `Fraction p1, p2;` (each object has `num` and `denom`) |
| Student | `id, name, gpa` per student | `Student stu1, stu2;` (each object has `id`, `name`, `gpa`) |

Using a dedicated type like `Fraction` avoids mixing up parameters of the same type (e.g., passing `denom1` where `denom2` is expected) and allows functions to return a single object containing multiple values.

### Core Terminology

| Term | Meaning |
| :--- | :--- |
| **Class / data type** | Definition of a new type (e.g., `Fraction`). |
| **Object / instance** | A concrete entity of a class (e.g., the fraction `1/2`). In C++, a variable can hold the object directly. |
| **Data member / field / attribute** | Data belonging to each object (e.g., `num` and `denom`). |
| **Member function / method** | Operations defined on an object (e.g., `sumFraction()`, `reduceFraction()`). |
| **Access modifier** | `public`: accessible from outside; `private`: restricted to class members/friends. |

---

## 2. Classes, Access Modifiers, and Constructors

### Basic Class Declaration
In C++, a `class` definition **must end with a semicolon `;`**. Members are `private` by default.

```cpp
class Fraction {
private:
    int num;
    int denom;
public:
    // Methods would go here.
};
```

### Constructors & `this` Pointer
A **constructor** initializes an object's initial state:
* Has the **exact same name** as the class and **no return type**.
* Can be **overloaded** to support different initialization patterns.
* Uses a **member initializer list** (`: num(x), denom(y)`) to initialize members directly.
* Inside member functions, **`this`** is a pointer to the current object (`this->num`).

```cpp
class Fraction {
    int num, denom;
public:
    Fraction(int x, int y) : num(x), denom(y) {}
    Fraction(int x) : num(x), denom(1) {}
    Fraction() : num(0), denom(1) {}
};

Fraction p1(1, 2), p2(3, 4), p3(8); // 1/2, 3/4, 8/1
Fraction p4;                        // 0/1
```

---

## 3. Input, Output (`toString()`), and Full `Fraction` Class

### Reading Input and String Representation
Input is typically read into temporary variables `x, y` and passed to the constructor. C++ does not have a built-in automatic `toString()` on all classes, so we define it explicitly (marked `const` so it does not modify the object).

```cpp
// Member function inside Fraction:
string toString() const {
    return to_string(num) + " " + to_string(denom);
}

// In main:
int x, y;
cin >> x >> y; Fraction p1(x, y);
cin >> x >> y; Fraction p2(x, y);
cout << p1.toString() << '\n' << p2.toString() << '\n';
```

### Complete C++17 `Fraction` Class Implementation
Includes Euclidean `gcd`, denominator validation (`throw invalid_argument`), sign normalization, and `sumFraction()`.

```cpp
#include <iostream>
#include <string>
#include <stdexcept>
#include <cstdlib>
using namespace std;

class Fraction {
private:
    long long num, denom;

    static long long gcd(long long a, long long b) {
        while (b != 0) {
            long long r = a % b;
            a = b; b = r;
        }
        return a;
    }

public:
    Fraction(long long x = 0, long long y = 1)
        : num(x), denom(y) {
        if (denom == 0) throw invalid_argument("Zero denominator");
    }

    void reduceFraction() {
        if (num == 0) { denom = 1; return; }
        long long g = gcd(abs(num), abs(denom));
        num /= g; denom /= g;
        if (denom < 0) { num = -num; denom = -denom; }
    }

    Fraction sumFraction(const Fraction& b) const {
        Fraction result(num * b.denom + denom * b.num,
                        denom * b.denom);
        result.reduceFraction();
        return result;
    }

    string toString() const {
        return to_string(num) + " " + to_string(denom);
    }
};

int main() {
    long long x, y;
    cin >> x >> y; Fraction p1(x, y);
    cin >> x >> y; Fraction p2(x, y);
    Fraction p3 = p1.sumFraction(p2);
    cout << p3.toString() << '\n';
}
```

---

## 4. Design & Debugging Notes

### Choosing Attributes (e.g., `Triangle`)
Depending on the problem requirements, a `Triangle` can be modeled either by three vertices (`Point2D A, B, C`) if coordinates are given, or by three edge lengths (`double edgeAB, edgeBC, edgeCA`) if only lengths are needed.

### Fixing `sumFraction` Member Access Bug
Inside a member function, do not refer to an undeclared variable like `a.num`; use `this->num` (or simply `num`) for the calling object:

```cpp
// Inside class Fraction:
Fraction sumFraction(Fraction b) {
    Fraction c;
    c.num = this->num * b.denom + this->denom * b.num;
    c.denom = this->denom * b.denom;
    c.reduceFraction();
    return c;
}
```

---

## 5. Object Copying (Value Copy in C++)

In C++, assigning or copy-initializing an object copies its member values by default (unlike Java/Python where variables hold references to the same object).

```cpp
// Given Fraction has setNum and toString:
Fraction a(1, 2);
Fraction b = a; // Copy initialization
a.setNum(3000);
cout << b.toString(); // 1 2 (b is independent of a)
```

> **Note:** For simple classes holding primitive values (like `int` or `long long`), the default copy creates independent data. If a class manages pointers or external resources, default copying is a shallow copy and does not deep-copy those resources.

---

## 6. Composition, Collections (`std::vector`), and `std::pair`

### Composition ("has-a" Relationship)
A class can contain objects of another class as members. For example, a `Triangle` has three `Point2D` vertices:

```cpp
struct Point2D {
    double x = 0, y = 0;
};

class Triangle {
    Point2D A, B, C;
public:
    Triangle(Point2D a, Point2D b, Point2D c)
        : A(a), B(b), C(c) {}
};

Triangle t({0, 0}, {3, 0}, {0, 4});
```

### Collections of Objects (`std::vector`)
Instead of maintaining parallel arrays for numerators and denominators, store objects in a `vector<Fraction>`:

```cpp
#include <vector>

// Inside main, with Fraction already defined:
vector<Fraction> a;
int n;
cin >> n;
for (int i = 0; i < n; ++i) {
    int x, y;
    cin >> x >> y;
    Fraction temp(x, y);
    a.push_back(temp);
}

for (const Fraction& f : a)
    cout << f.toString() << '\n';
```

### `std::pair<T1, T2>`
Defined in `<utility>`, `std::pair` groups two values (of the same or different types) accessed via `.first` and `.second`.

```cpp
#include <iostream>
#include <string>
#include <utility>
using namespace std;

int main() {
    pair<int, string> p = make_pair(1, "Hello");
    cout << p.first << " " << p.second << '\n'; // 1 Hello
    p.second = "World";
    cout << p.first << " " << p.second << '\n'; // 1 World
}
```

| Choose | When to Use |
| :--- | :--- |
| **`pair`** | Two simple values whose positional meaning is clear in context. |
| **`class` / `struct`** | Multiple attributes, meaningful field names, or methods like `distance()`, `area()`, `reduceFraction()`. |

---

## 7. C++ `struct`: Declaration, Methods, References, and `vector`

In C++, `struct` also defines a class type. The only language-level difference from `class` is the **default access and inheritance**:

| Feature | `struct` | `class` |
| :--- | :--- | :--- |
| Default member access | `public` | `private` |
| Default inheritance | `public` | `private` |
| Constructors / methods | Yes | Yes |
| Common convention | Simple data grouping | Encapsulating state via interface |

### Aggregate Initialization and Member Access
```cpp
#include <iostream>
#include <string>
using namespace std;

struct Student {
    int id = 0;
    string name;
    double gpa = 0.0;
};

int main() {
    Student a{1, "An", 8.5};
    Student b{}; // uses default member initializers
    b.id = 2;
    b.name = "Binh";
    b.gpa = 9.2;

    cout << a.id << " " << a.name << " " << a.gpa << '\n'; // 1 An 8.5
    cout << b.id << " " << b.name << " " << b.gpa << '\n'; // 2 Binh 9.2
}
```
* Use `.` to access members of an object (`a.name`), or `->` for a pointer (`Student* ptr = &a; ptr->name`).
* A semicolon `;` after the closing brace of `struct` is required.

### `struct` with Constructors, Methods, and Parameter Passing
```cpp
#include <iostream>
#include <cmath>
using namespace std;

struct Point2D {
    double x, y;
    Point2D(double x = 0, double y = 0) : x(x), y(y) {}

    double distance(const Point2D& other) const {
        return hypot(x - other.x, y - other.y);
    }
};

void moveRight(Point2D& p, double dx) {
    p.x += dx;
}

void show(const Point2D& p) {
    cout << p.x << " " << p.y << '\n';
}

int main() {
    Point2D a(0, 0), b(3, 4);
    cout << a.distance(b) << '\n'; // 5
    Point2D c = b;                 // copy
    moveRight(c, 2);
    show(c);                       // 5 4
    show(b);                       // 3 4
}
```

| Syntax | Behavior |
| :--- | :--- |
| `Point2D p` | Pass by value: receives a copy of the argument. |
| `Point2D& p` | Pass by reference: can modify the original object. |
| `const Point2D& p` | Read-only reference: avoids copying without allowing modification. |
| `... method(...) const` | Const member function: does not modify non-mutable members of the calling object. |

### `vector` of `struct` and Nested `struct`
```cpp
#include <iostream>
#include <vector>
#include <string>
using namespace std;

struct Student {
    string fullname;
    double literature, math;
    double gpa() const { return (literature + math) / 2.0; }
};

int main() {
    vector<Student> a{
        {"An", 8.5, 9.5},
        {"Binh", 8.0, 9.0}
    };
    for (const Student& s : a)
        cout << s.fullname << " " << s.gpa() << '\n';

    a.push_back({"Chi", 9.0, 10.0});
    cout << a.back().fullname << " " << a.back().gpa() << '\n';
}
```

Nested `struct` access uses chained dots:
```cpp
struct Point2D { double x, y; };
struct Triangle {
    Point2D A, B, C;
};

Triangle t{{0, 0}, {3, 0}, {0, 4}};
t.A.x = 1;
```

---

## 8. Quick Reference Summary

| Syntax | Purpose |
| :--- | :--- |
| `class Fraction { private: ...; public: ...; };` | Define a class with hidden data and a public interface. |
| `Fraction(int n, int d) : num(n), den(d) {}` | Constructor with an initializer list. |
| `this->num` | Access the current object's member. |
| `string toString() const;` | Method that does not modify the object. |
| `Fraction b = a;` | Value copy: `b` is an independent copy of `a`. |
| `class Triangle { Point A, B, C; };` | Composition ("has-a" relationship). |
| `vector<T> v; v.push_back(x);` | Dynamic collection of objects (`<vector>`). |
| `pair<T1, T2> p = {a, b};` / `p.first`, `p.second` | Store two values together (`<utility>`). |
| `struct Point { int x, y; };` / `Point p{1, 2};` | Struct with public members and aggregate initialization. |
| `void f(const Point &p)` | Pass an object by const reference to avoid copying. |
