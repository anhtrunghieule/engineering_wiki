# Data Abstraction in Python

**Data abstraction** is the practice of modeling a real-world entity by grouping its related attributes and operations into a single custom data type. Instead of managing disconnected variables (such as `num1`, `denom1`, `num2`, `denom2` for two fractions, or separate `id`, `name`, and `gpa` variables for each student), you can define a **class** that bundles data and behavior together.

While Python functions can return multiple values as a `tuple` and unpack them into separate variables, passing many loosely related primitives increases the risk of mixing up arguments. Defining a dedicated class makes variable names, function signatures, and operations clearer and less error-prone.

---

## 1. Classes, Objects, and Attributes

| Term | Meaning |
| :--- | :--- |
| **Class / Data Type** | A blueprint defining a new custom type (e.g., `Fraction`). |
| **Object / Instance** | A concrete entity created from a class (e.g., the fraction `1/2`). Variables in Python hold references to objects. |
| **Attribute / Field / Data Member** | Data attached to each object (e.g., `num` and `denom`). |
| **Method / Member Function** | A function defined inside a class that operates on an object (e.g., `sumFraction()`, `reduceFraction()`). |
| **Access Modifier** | Visibility rules (`public` vs. `private`) that control how attributes and methods can be accessed from outside the class. |

In Python, a class is declared with the `class` keyword, and instance attributes are created dynamically when assigned inside `__init__`. Unlike C++ or Java, Python does not require a trailing semicolon after the class definition or a `new` keyword when instantiating an object:

```python
class Fraction:
    def __init__(self, x, y):
        self.num = x
        self.denom = y

p1 = Fraction(1, 2)
```

---

## 2. Constructors (`__init__`), `self`, and Default Parameters

A **constructor** sets up the initial state of an object. In Python, the `__init__` method is automatically called to initialize a newly created instance.

* **The `self` Parameter**: By convention, `self` is the first parameter of every instance method and refers to the current object (analogous to `this` in C++ and Java). When you call `p1.sumFraction(p2)`, Python automatically passes `p1` as `self` and `p2` as the second argument.
* **Default Parameters Instead of Overloading**: Python does not support multiple overloaded `__init__` methods. Instead, you provide default parameter values so a class can be instantiated with different numbers of arguments:

```python
class Fraction:
    def __init__(self, x=0, y=1):
        self.num = x
        self.denom = y

p1, p2 = Fraction(1, 2), Fraction(3, 4)   # 1/2 and 3/4
p3, p4 = Fraction(8), Fraction()          # 8/1 and 0/1
```

* **Validating Initial State**: Simply assigning `x` and `y` does not guarantee valid data (for example, a zero denominator). You can validate inputs directly inside `__init__` and raise an exception if invalid:

```python
class Fraction:
    def __init__(self, x=0, y=1):
        if y == 0:
            raise ValueError("Zero denominator")
        self.num = x
        self.denom = y
```

### Common Method Pitfall: Missing `self`

A frequent bug when writing instance methods in Python is omitting `self` from the method's parameter list while still referencing `self` in the body. Every standard instance method must accept `self` as its first parameter:

```python
# Inside class Fraction:
def sumFraction(self, p2):
    p3 = Fraction()
    p3.num = self.num * p2.denom + self.denom * p2.num
    p3.denom = self.denom * p2.denom
    p3.reduceFraction()
    return p3
```

---

## 3. String Representation and Methods

When working with custom objects, reading input belongs in the main program flow, while formatting an object's current state as text belongs inside the class.

### `__str__` vs. `__repr__`

Python uses two special methods to convert an object into a string:

* **`__str__(self)`**: Returns a human-readable string representation. Called automatically by `print(obj)` and `str(obj)`.
* **`__repr__(self)`**: Returns a string representation primarily intended for debugging. Called by `repr(obj)`.

```python
def __str__(self):
    return f"{self.num} {self.denom}"

def __repr__(self):
    return f"{self.num} {self.denom}"

# Outside the class:
x, y = map(int, input().split())
p1 = Fraction(x, y)
x, y = map(int, input().split())
p2 = Fraction(x, y)
print(p1)
print(str(p1))
print(repr(p2))
```

### Complete `Fraction` Class Example

Combining constructors, validation, helper methods (`gcd`, `reduceFraction`), object-returning methods (`sumFraction`), and string formatting produces a complete custom data type:

```python
class Fraction:
    def __init__(self, x=0, y=1):
        if y == 0:
            raise ValueError("Zero denominator")
        self.num = x
        self.denom = y

    def gcd(self, a, b):
        while b != 0:
            a, b = b, a % b
        return a

    def reduceFraction(self):
        if self.num == 0:
            self.denom = 1
            return
        g = self.gcd(abs(self.num), abs(self.denom))
        self.num //= g
        self.denom //= g
        if self.denom < 0:
            self.num = -self.num
            self.denom = -self.denom

    def sumFraction(self, b):
        c = Fraction(self.num * b.denom + self.denom * b.num,
                     self.denom * b.denom)
        c.reduceFraction()
        return c

    def __str__(self):
        return f"{self.num} {self.denom}"

    def __repr__(self):
        return f"{self.num} {self.denom}"

x, y = map(int, input().split())
p1 = Fraction(x, y)
x, y = map(int, input().split())
p2 = Fraction(x, y)
p3 = p1.sumFraction(p2)
print(p3)
```

Python integers support arbitrary precision within available memory, and `math.gcd` from the standard library can also be used in place of a custom Euclidean `gcd` method.

---

## 4. Object Assignment, Aliasing, and Cloning

In Python, assigning one object variable to another (`b = a`) copies the **reference**, not the object's data. Both `a` and `b` point to the exact same object in memory, so modifying an attribute through `b` changes the state observed through `a`:

```python
a = Fraction(3, 4)
b = a
b.num = 3000
print(a)   # 3000 4
```

To create an independent copy of an object, define a `clone()` method that returns a new instance with the same attribute values:

```python
# Inside class Fraction:
def clone(self):
    return Fraction(self.num, self.denom)

a = Fraction(3, 4)
b = a.clone()
b.num = 3000
print(a)   # 3 4
print(b)   # 3000 4
```

Note that this `clone()` pattern creates an independent copy when attributes are immutable numbers. If a class stores mutable nested attributes (such as lists or other mutable objects), a full deep copy must also duplicate those nested members.

---

## 5. Composition (Nested Classes)

**Composition** models a **"has-a"** relationship by using objects of one class as attributes inside another class. For example, a `Triangle` has three vertices, where each vertex is a `Point2D` with `x` and `y` coordinates. Grouping them as `Point2D` objects avoids managing six separate coordinate variables inside `Triangle`:

```python
class Point2D:
    def __init__(self, x=0, y=0):
        self.x, self.y = x, y

class Triangle:
    def __init__(self, A, B, C):
        self.A, self.B, self.C = A, B, C

t = Triangle(Point2D(0, 0), Point2D(3, 0), Point2D(0, 4))
```

Nested attributes are accessed using chained dot notation (such as `t.A.x`). Keep in mind that if you pass an existing mutable `Point2D` object directly into `Triangle`, both the outer variable and the `Triangle` instance will reference that same `Point2D` object.

---

## 6. Collections of Objects and Tuples

### Storing Objects in a `list`

Rather than maintaining parallel lists (one list for numerators and another for denominators), store objects directly in a single Python `list`:

```python
a = []
n = int(input())
for i in range(n):
    x, y = map(int, input().split())
    a.append(Fraction(x, y))

for f in a:
    print(f)
```

Elements are added with `a.append(obj)` and accessed by index with `a[i]`. Reading and storing $n$ constant-size objects takes $O(n)$ time and $O(n)$ extra memory.

### Choosing Between `tuple`, `list`, and `class`

When you only need to pair two simple values temporarily, Python provides `tuple` and `list`:

```python
p = (1, "Hello")
print(p[0], p[1])
p = (p[0], "World")   # Create a new tuple (tuples are structurally immutable)
print(p[0], p[1])

q = [1, "Hello"]
q[1] = "World"        # Modify list element directly (lists are mutable)
print(q)
```

| Structure | When to Use |
| :--- | :--- |
| **`tuple` / `list`** | Pairing two simple values where positional meaning is clear from context. |
| **`class`** | Modeling entities with multiple attributes that need descriptive names or dedicated methods (such as `reduceFraction()`, `distance()`, or `area()`). |

---

## 7. Key Terminology

* **Class & Object**: Class, Data type, Object, Instance, Data abstraction.
* **Members & Visibility**: Attribute, Field, Data member, Method, Member function, Access modifier (`public`, `private`).
* **Lifecycle & Representation**: Constructor (`__init__`), `self`, Default parameter, String representation (`__str__`, `__repr__`).
* **Relationships & Copying**: Reference aliasing, `clone()`, Shallow copy vs. Deep copy, Composition (*has-a* relationship), Collection, `tuple`.

---

## 8. Quick Reference

| Concept | Python Syntax |
| :--- | :--- |
| **Define a class** | `class Fraction:` |
| **Constructor with defaults** | `def __init__(self, x=0, y=1):` |
| **Assign instance attribute** | `self.num = x` |
| **Validate in constructor** | `if y == 0: raise ValueError("Zero denominator")` |
| **Instantiate an object** | `p1 = Fraction(1, 2)` |
| **Define an instance method** | `def reduceFraction(self): ...` |
| **String representation** | `def __str__(self): return f"{self.num} {self.denom}"` |
| **Debug representation** | `def __repr__(self): return f"{self.num} {self.denom}"` |
| **Clone an object** | `def clone(self): return Fraction(self.num, self.denom)` |
| **Composition (nested object)** | `t = Triangle(Point2D(0, 0), Point2D(3, 0), Point2D(0, 4))` |
| **Access nested attribute** | `t.A.x` |
| **List of objects** | `a = []; a.append(Fraction(x, y))` |
| **Iterate over objects** | `for f in a: print(f)` |
| **Pair of values (`tuple`)** | `p = (1, "Hello")` (access with `p[0]`, `p[1]`) |
