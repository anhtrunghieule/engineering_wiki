# Data Abstraction — Classes and Objects (Java 25 vs. Traditional Java)

## 1. Motivation and Core Concepts of Data Abstraction

**Data abstraction** models a real-world or domain entity by bundling its related attributes (**state**) and operations (**behavior**) into a single cohesive type, while exposing only the interface a caller needs and managing internal details privately.

### 1.1 Why Group Variables into a Class?

Consider adding two fractions $a/b$ and $c/d$. Without a custom type, representing two input fractions and one result requires **six separate integer variables** (`n1`, `d1`, `n2`, `d2`, `n3`, `d3`). As programs grow, managing disconnected variables creates two major problems:

* **Error-prone parameter passing**: Passing many parameters of the same type makes it easy to accidentally swap arguments (for example, passing denominator 1 where denominator 2 is expected) or overwrite the wrong result variable.
* **Single return value in Java**: A Java method returns only one value. To return both a numerator and a denominator from a method, you can encapsulate them in a single object (such as a `Fraction` instance) and return that object.

| Entity | Separate Variables | Class-Based Representation |
| --- | --- | --- |
| **Fraction** | `num1`, `denom1`, `num2`, `denom2` | `Fraction p1, p2;` (each object holds `num` and `denom`) |
| **Student** | `id`, `name`, `gpa` per student | `Student stu1, stu2;` (each object holds `id`, `name`, `gpa`) |

### 1.2 Core Terminology

| Term | Meaning |
| --- | --- |
| **Class** | A blueprint or data-type definition for objects (for example, `Fraction` or `Lamp`). |
| **Object / Instance** | A concrete entity created from a class, with its own identity and state (for example, the fraction `1/2`). In Java, variables hold **references** to objects rather than the objects themselves. |
| **Field (Data Member / Attribute)** | A variable declared as a member of a class (for example, `num` and `denom`). |
| **Method (Member Function)** | An operation declared by a class (for example, `sumFraction()`, `reduceFraction()`). |
| **Instantiation** | Creating a new object in memory using the `new` operator and a constructor. |
| **Access Modifier** | Keywords such as `public` (accessible from anywhere) and `private` (restricted to the declaring class) that enforce encapsulation. |

> **Important**: Declaring `Fraction p1;` as a local variable only creates an uninitialized reference variable—you must assign a valid reference (typically via `new Fraction(...)`) before accessing its fields or methods.

---

## 2. Defining Classes, Instantiation, and Entry Points: Java 25 vs. Traditional Java

### 2.1 Version Comparison Summary

| Feature | Java 25 (Compact Source Style) | Traditional Java (Class-Based Style) |
| --- | --- | --- |
| **Program entry point** | Compact source file with `void main()` (enclosing class is implicit) | Explicit `public class Main` with `public static void main(String[] args)` |
| **Console output** | `IO.println(...)` (`java.lang.IO`, no import needed) | `System.out.println(...)` |
| **Console input** | `IO.readln(...)` + parsing (`Integer.parseInt`, etc.) | `Scanner sc = new Scanner(System.in);` (`sc.nextInt()`, `sc.nextLong()`, etc.) |
| **Immutable data carriers** | `record` (concise immutable data type) or `class` | `class` (with explicit fields, constructors, getters, `equals`, `hashCode`, `toString`) |
| **Pattern matching in `equals`** | `if (!(other instanceof ItemCode item)) return false;` | Traditional `instanceof` check followed by explicit cast |

### 2.2 Java 25: Compact Source File with a Custom Class

In **Java 25**, a compact source file implicitly provides the enclosing application class for `void main()`, allowing helper classes such as `Lamp` to be defined and tested cleanly in the same file:

```java
// Java 25 compact source style
class Lamp {
    boolean on;

    void turnOn() {
        on = true;
    }

    void turnOff() {
        on = false;
    }
}

void main() {
    Lamp deskLamp = new Lamp();
    Lamp hallLamp = new Lamp();
    deskLamp.turnOn();
    IO.println(deskLamp.on); // true
    IO.println(hallLamp.on); // false
}
```

The `Lamp` class defines what every lamp can do, while `deskLamp` and `hallLamp` are separate instances with independent state.

### 2.3 Traditional Java: Explicit Class-Based Entry Point

In **Traditional Java**, the entry point must live inside an explicit class (for example, `public class Main`), and a `public` top-level class in an ordinary `.java` file must match the filename:

```java
// Traditional class-based style (Main.java)
class Fraction {
    int num;
    int denom;
}

public class Main {
    public static void main(String[] args) {
        Fraction p1 = new Fraction();
        p1.num = 1;
        p1.denom = 2;
        System.out.println(p1.num + "/" + p1.denom);
    }
}
```

---

## 3. Fields, Instance Methods, and `static` Members

An **instance field** is stored separately for each object, whereas a **`static` field** belongs to the class itself and is shared across all instances. Likewise, **instance methods** execute on a specific receiver object (`this`), while **`static` methods** belong to the class and have no receiver instance.

```java
class Ticket {
    static int issuedCount = 0; // shared across all Ticket instances
    private final int id;       // stored separately per Ticket instance

    Ticket(int id) {
        this.id = id;
        issuedCount++;
    }

    int getId() {
        return id;
    }

    static int getIssuedCount() {
        return issuedCount;
    }
}
```

* **Default initialization**: Both instance fields and `static` fields automatically receive default initial values if not explicitly initialized (`0` for numeric types, `false` for `boolean`, `null` for reference types).
* **Local variables differ**: Local variables declared inside methods do **not** receive default values and must be definitely assigned before they are read.

---

## 4. Constructors, Overloading, and `this`

A **constructor** initializes a newly created object. Its name **must match the class name**, and it has **no return type**—not even `void`. A constructor runs automatically during object creation with `new`, rather than being called again like a regular instance method.

### 4.1 `this`, Constructor Chaining, and Default Constructor Rules

* **`this` reference**: Refers to the current object. It disambiguates a field from a parameter with the same name (`this.name = name;`).
* **Constructor delegation (`this(...)`)**: Inside a constructor, `this(...)` forwards initialization to another overloaded constructor in the same class.
* **Constructor overloading**: Multiple constructors can share the class name as long as their parameter lists differ.
* **Compiler-generated default constructor**: The compiler provides an implicit no-argument constructor **only if the class declares no constructors at all**. Once you declare any parameterized constructor, a no-argument constructor is **not** automatically added—you must write one explicitly if needed. (Note also that a programmer-written no-argument constructor is not technically the compiler-generated default constructor.)

### 4.2 Java 25 Example: Constructor Validation and Delegation

```java
class Product {
    private String name;
    private int quantity;

    Product(String name, int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Negative quantity");
        }
        this.name = name;
        this.quantity = quantity;
    }

    Product(String name) {
        this(name, 0); // delegates to two-argument constructor
    }
}
```

### 4.3 Traditional Java Example: Overloaded `Fraction` Constructors

```java
class Fraction {
    int num, denom;

    public Fraction(int x, int y) {
        this.num = x;
        this.denom = y;
    }

    public Fraction(int x) {
        this(x, 1);
    }

    public Fraction() {
        this(0, 1);
    }
}

// Usage inside main:
Fraction p1 = new Fraction(1, 2); // 1/2
Fraction p2 = new Fraction(3, 4); // 3/4
Fraction p3 = new Fraction(8);    // 8/1
Fraction p4 = new Fraction();     // 0/1
```

*(Simply assigning `x` and `y` does not guarantee `y != 0`; add validation in the constructor when invariants must be enforced.)*

---

## 5. Encapsulation, Validation, and Complete `Fraction` Implementation

**Encapsulation** protects class **invariants** (conditions that must always remain true) by restricting direct field access with `private` and exposing controlled getters, setters, or domain methods.

* **Read-only fields**: Provide a getter without a setter when a field should not change after construction.
* **Derived getters**: A getter can compute and return a derived value rather than storing a redundant field.
* **Benefits**: Prevents accidental state corruption, reduces caller dependence on internal representation, improves maintainability, and clarifies class contracts.

### 5.1 Java 25 Example: Validated `Thermostat` Class

Both the constructor and setter share the same validation logic so an instance always starts and remains in a valid state:

```java
public class Thermostat {
    private int target;

    public Thermostat(int target) {
        setTarget(target);
    }

    public int getTarget() {
        return target;
    }

    public void setTarget(int target) {
        if (target < 5 || target > 35) {
            throw new IllegalArgumentException("Target outside allowed range");
        }
        this.target = target;
    }

    public boolean isHeatingNeeded(int current) {
        return current < target;
    }
}
```

A caller (in Java 25) can catch the validation exception or let it propagate:

```java
void main() {
    try {
        Thermostat t = new Thermostat(21);
        t.setTarget(99);
    } catch (IllegalArgumentException e) {
        IO.println(e.getMessage());
    }
}
```

### 5.2 Traditional Java Example: Complete `Fraction` Program

The following complete Traditional Java program (`Main.java`) encapsulates `num` and `denom` as `private long` fields, checks for a zero denominator, normalizes signs (moving negative signs to the numerator), reduces fractions via `gcd`, and computes sums without mutating the input fractions:

```java
import java.util.Scanner;

class Fraction {
    private long num, denom;

    public Fraction(long x, long y) {
        if (y == 0) {
            throw new IllegalArgumentException("Zero denom");
        }
        this.num = x;
        this.denom = y;
    }

    public Fraction(long x) {
        this(x, 1);
    }

    public Fraction() {
        this(0, 1);
    }

    private static long gcd(long a, long b) {
        while (b != 0) {
            long r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    public void reduceFraction() {
        if (num == 0) {
            denom = 1;
            return;
        }
        long g = gcd(Math.abs(num), Math.abs(denom));
        num /= g;
        denom /= g;
        if (denom < 0) {
            num = -num;
            denom = -denom;
        }
    }

    public Fraction sumFraction(Fraction b) {
        Fraction c = new Fraction(num * b.denom + denom * b.num, denom * b.denom);
        c.reduceFraction();
        return c;
    }

    @Override
    public String toString() {
        return num + " " + denom;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Fraction p1 = new Fraction(sc.nextLong(), sc.nextLong());
        Fraction p2 = new Fraction(sc.nextLong(), sc.nextLong());
        Fraction p3 = p1.sumFraction(p2);
        System.out.println(p3);
    }
}
```

* When `p1.sumFraction(p2)` runs, `this` refers to `p1`, `b` refers to `p2`, and `c` is a brand-new `Fraction` object (`p1` and `p2` remain unchanged).
* For input `1 2` and `3 4`, the output is `5 4`. Ensure inputs do not overflow `long` during multiplication/addition or pass `Long.MIN_VALUE` to `Math.abs`.

### 5.3 Design Choices and Common Debugging Pitfalls

* **Choosing attributes based on context**: When designing a `Triangle` class, you could store three vertices (`Point2D vertexA, vertexB, vertexC`) or three side lengths (`double edgeAB, edgeBC, edgeCA`). If the problem provides 2D coordinates and needs vertex positions, use three `Point2D` fields; if only side lengths are given, three `double` edges may be appropriate.
* **Common Java bugs when implementing methods**:
  1. Referencing an undefined variable (such as `a.num` when the receiver is `this`).
  2. Declaring `Fraction p3;` without calling `new Fraction()`.
  3. Calling a constructor without `new`.
  4. Calling an instance method as a standalone function (`sumFraction(p1, p2)`) instead of invoking it on a receiver (`p1.sumFraction(p2)`).

```java
// Corrected instance method inside Fraction:
public Fraction sumFraction(Fraction p2) {
    Fraction p3 = new Fraction();
    p3.num = this.num * p2.denom + this.denom * p2.num;
    p3.denom = this.denom * p2.denom;
    p3.reduceFraction();
    return p3;
}
```

---

## 6. Object Identity, `equals()`, `hashCode()`, and `toString()`

### 6.1 Reference Identity vs. Content Equality

Assigning one object variable to another copies the **reference**, not the object. Using `==` checks whether two variables refer to the **exact same object** (reference identity), whereas `equals()` checks **content/domain equality**.

```java
// Java 25
Thermostat a = new Thermostat(21);
Thermostat b = a;
Thermostat c = new Thermostat(21);
IO.println(a == b); // true (same object)
IO.println(a == c); // false (two distinct objects with identical target)
```

### 6.2 Overriding `equals(Object)` and `hashCode()`

The default `Object.equals(Object)` inherited by all classes checks reference identity (`==`). To define value equality for a custom class:

* Override `public boolean equals(Object other)`—**do not** write `equals(MyType other)`, which is an *overload* rather than an *override* and fails when objects are compared through `Object` or collections.
* Always override `hashCode()` consistently whenever you override `equals()`.
* **The `equals` contract**: Must be reflexive, symmetric, transitive, consistent, and return `false` for `null`. Equal objects **must** produce equal hash codes (unequal objects may share a hash code).

```java
// Java 25 pattern-matching instanceof inside equals(Object)
import java.util.Objects;

final class ItemCode {
    private final String code;

    ItemCode(String code) {
        this.code = Objects.requireNonNull(code);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemCode item)) {
            return false;
        }
        return code.equals(item.code);
    }

    @Override
    public int hashCode() {
        return code.hashCode();
    }

    @Override
    public String toString() {
        return "ItemCode[code=" + code + "]";
    }
}
```

### 6.3 `toString()` Representation

Every class inherits `toString()` from `java.lang.Object`. Its default implementation returns `ClassName@hexHashCode` (which is **not** guaranteed to be a memory address). Overriding `toString()` with `@Override` lets `IO.println(obj)` or `System.out.println(obj)` print human-readable text automatically:

**Java 25**:

```java
class Point {
    private final int x;
    private final int y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "Point[x=" + x + ", y=" + y + "]";
    }
}

// IO.println(new Point(2, 4)); -> Point[x=2, y=4]
```

**Traditional Java**:

```java
// Inside Fraction:
@Override
public String toString() {
    return num + " " + denom;
}

// Inside main:
Scanner sc = new Scanner(System.in);
int x = sc.nextInt(), y = sc.nextInt();
Fraction p1 = new Fraction(x, y);
x = sc.nextInt(); y = sc.nextInt();
Fraction p2 = new Fraction(x, y);
System.out.println(p1);
System.out.println(p2.toString());
```

---

## 7. Object Copying vs. Reference Aliasing, and POJOs

### 7.1 Reference Aliasing vs. Independent Copies

Because Java object variables store references, `Fraction b = a;` creates an **alias** pointing to the same object—modifying `b` also changes what `a` observes:

```java
// Traditional Java aliasing example
Fraction a = new Fraction(3, 4);
Fraction b = a;
b.setNum(3000);
System.out.println(a); // 3000 4
```

To create an independent duplicate, implement an explicit copy method (such as `clone()` or `copy()`) or a copy constructor:

```java
// Inside Fraction:
public Fraction clone() {
    return new Fraction(num, denom);
}
```

When all fields are primitive values or immutable types (like `String`), constructing a new instance with those field values produces an independent copy. If a class holds references to **mutable** nested objects (such as lists or arrays), decide explicitly whether the copy shares those nested objects (**shallow copy**) or duplicates them as well (**deep copy**).

### 7.2 POJO (Plain Old Java Object)

**POJO** is an informal term for an ordinary Java class that does not depend on any special framework. There is no `pojo` keyword; a POJO typically combines private fields, constructors, getters/setters, validation, `copy()`, and `toString()`:

```java
public class Parcel {
    private final String trackingId;
    private double mass;

    public Parcel(String trackingId, double mass) {
        if (trackingId == null || trackingId.isBlank()) {
            throw new IllegalArgumentException("Tracking ID required");
        }
        this.trackingId = trackingId;
        setMass(mass);
    }

    public String getTrackingId() {
        return trackingId;
    }

    public double getMass() {
        return mass;
    }

    public void setMass(double mass) {
        if (!Double.isFinite(mass) || mass <= 0) {
            throw new IllegalArgumentException("Mass must be positive and finite");
        }
        this.mass = mass;
    }

    public Parcel copy() {
        return new Parcel(trackingId, mass);
    }

    @Override
    public String toString() {
        return "Parcel[" + trackingId + ", " + mass + " kg]";
    }
}
```

---

## 8. Composition, Arrays, Collections, and Pair Representation

### 8.1 Composition ("Has-A" Relationship)

**Composition** models an object that contains other objects as fields. For example, a `Triangle` has three `Point2D` vertices (`A`, `B`, `C`), avoiding six separate coordinate variables:

```java
class Point2D {
    double x, y;

    Point2D(double x, double y) {
        this.x = x;
        this.y = y;
    }
}

class Triangle {
    Point2D A, B, C;

    Triangle(Point2D a, Point2D b, Point2D c) {
        A = a;
        B = b;
        C = c;
    }
}
```

* Unassigned object fields default to `null`.
* If mutable `Point2D` objects passed from outside are stored directly in `Triangle`, external changes to those `Point2D` instances will also affect the `Triangle`.

### 8.2 Arrays of Custom Objects (Java 25)

Creating an array of objects (`new Parcel[2]`) allocates only the array container—every slot starts as `null`. Each element must be instantiated before calling any method on it:

```java
// Java 25
void main() {
    Parcel[] parcels = new Parcel[2]; // both slots initially null
    parcels[0] = new Parcel("P-101", 1.5);
    parcels[1] = new Parcel("P-102", 2.0);
    for (Parcel parcel : parcels) {
        IO.println(parcel);
    }
}
```

### 8.3 Dynamic Collections with `ArrayList` (Traditional Java)

When the number of objects is not fixed at compile time, use `ArrayList<T>` (add with `a.add(obj)` and access by index with `a.get(i)`):

```java
// Traditional Java: reading n fractions into ArrayList<Fraction>
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Fraction> a = new ArrayList<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt(), y = sc.nextInt();
            a.add(new Fraction(x, y));
        }
        for (Fraction f : a) {
            System.out.println(f);
        }
    }
}
```

Reading and storing `n` constant-size objects takes $O(n)$ time and $O(n)$ extra space.

### 8.4 Representing Pairs in Java

Unlike C++ (`std::pair<T1, T2>`) or Python (`tuple`), **Java SE does not provide a general-purpose built-in `Pair` class** in the core standard library. When you need to group two values in Java:

* Define a small **class** with two descriptive fields (preferred when you need meaningful field names or methods such as `distance()`, `area()`, or `reduceFraction()`).
* Or use a **`record`** (in modern Java) for a concise, immutable two-component data carrier.

---

## 9. Organizing Classes in Separate Files & Choosing `class`, `record`, or `enum`

### 9.1 Classes in Separate Files

A small multi-file project typically places each `public` top-level class in its own `.java` file matching the class name (including capitalization):

```text
src/
├── Main.java
└── Parcel.java
```

When `Main.java` and `Parcel.java` belong to the same package, they can reference each other directly without `import` statements. Compile and run together with:

```bash
javac Main.java Parcel.java
java Main
```

*(Multiple non-public top-level classes can be placed in a single `.java` file, but putting one significant class per file is standard practice.)*

### 9.2 Choosing Between `class`, `record`, and `enum`

| Requirement | Recommended Construct |
| --- | --- |
| Stateful object with controlled mutation, custom identity, or rich behavior | `class` |
| Transparent, fixed immutable data carrier with automatic accessors, `equals`, `hashCode`, and `toString` | `record` |
| Closed, fixed set of named constant values | `enum` |

---

## 10. Quick Reference

| Concept | Java 25 Style | Traditional Java Style |
| --- | --- | --- |
| **Define a class** | `class Lamp { boolean on; void turnOn() { on = true; } }` | `class Fraction { private long num, denom; ... }` |
| **Create an object** | `Lamp d = new Lamp();` | `Fraction p = new Fraction(1, 2);` |
| **Constructor chaining** | `Product(String n) { this(n, 0); }` | `public Fraction(int x) { this(x, 1); }` |
| **Print object (`toString`)** | `IO.println(obj);` | `System.out.println(obj);` |
| **Equality check** | `equals(Object o)` with `o instanceof Type t` + `hashCode()` | `equals(Object o)` with `instanceof` + cast + `hashCode()` |
| **Independent copy** | `obj.copy()` or copy constructor | `obj.clone()` or copy constructor |
| **Collection of objects** | `Parcel[]` or `ArrayList<Parcel>` | `ArrayList<Fraction>` (`add`, `get`) |
| **Compile multi-file project** | `javac Main.java Parcel.java` → `java Main` | `javac Main.java Parcel.java` → `java Main` |
