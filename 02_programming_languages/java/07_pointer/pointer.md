# References and Memory Management in Java

## 1. What Is a Reference in Java? (Primitive Values vs. References)

Java divides data types into two fundamental categories: **primitive types** and **reference types**.

* A **primitive variable** (such as `int`, `long`, `float`, `double`, `boolean`, or `char`) stores its actual value directly.
* A **reference variable** does **not** store the object itself; instead, it stores a **reference**—a conceptual handle that points to an object or array managed by the Java Virtual Machine (JVM)—or `null` if it points to nothing. Arrays, strings (`String`), classes, `ArrayList`, and records are all reference types.

The difference is immediately visible when assigning one variable to another:

```java
// Primitive assignment: copies the value
int a = 5;
int b = a;
b = 10;
IO.println(a); // 5 (a is unaffected)
```

```java
// Reference assignment: copies the reference, not the object
int[] first = {10, 20};
int[] second = first;
second[0] = 99;
IO.println(first[0]); // 99 (both variables refer to the same array)
```

```text
first   ─┐
         ├──► array object [99, 20]
second  ─┘
```

In Java, objects and arrays are managed entirely by the JVM. Arrows in reference diagrams represent **conceptual references**, not numeric memory addresses—the physical memory layout is an internal JVM implementation detail. Java does not expose raw memory addresses, address-of/dereference operators, or reference arithmetic. Member fields and methods of an object are accessed directly using the dot operator (`.`).

---

## 2. Memory, Variable Lifecycle, and Default Initialization

Every variable in a running Java program occupies memory (RAM), and its behavior depends on where it is declared and whether it holds a primitive or a reference:

* **Local variables (method, parameter, and block scope)**:
  * Local variables exist only while the method or block is executing; each method invocation has its own stack frame and parameter values, and local variables cease to exist when the method returns.
  * Both primitive and reference local variables **must be definitely assigned** a value before they can be read. An uninitialized local variable causes a compile-time error.
* **Objects, arrays, and fields (JVM-managed memory)**:
  * Objects and arrays are created dynamically at runtime with `new` (or array/string literals) and remain alive as long as they are reachable through live references.
  * **Instance/class fields and array elements** receive automatic default values when created: `0` for numeric types, `false` for `boolean`, `'\u0000'` for `char`, and **`null` for reference types**.

---

## 3. Aliasing, Mutability, `final` References, and Reassignment

When two reference variables point to the same mutable object, they are **aliases** of that object. Modifying the object's state through one reference is immediately visible through the other. However, reassigning one reference variable to a different object only changes that variable and leaves the other alias pointing to the original object.

```java
int[] x = {4};
int[] y = x;         // y is an alias of x
y[0] = 8;            // mutates the shared array; both x and y see 8
y = new int[] {30};  // y now refers to a different array object
IO.println(x[0]);    // 8
IO.println(y[0]);    // 30
```

### Immutability and `final` References

* **Immutable objects (such as `String`)**: Methods on an immutable object cannot modify its internal state; operations return a new object instead, and reassigning a `String` variable only updates which `String` object that variable refers to.
* **`final` reference variables**: Declaring a reference variable `final` prevents reassigning the variable to point to another object, but it does **not** make the referenced object immutable. For example, `final int[] arr = {1, 2};` still allows `arr[0] = 99;`.

---

## 4. `null` and `NullPointerException`

`null` is a special literal meaning that a reference variable points to **no object**.

* Attempting to access a field, index an array, or call a method on a `null` reference throws a **`NullPointerException`** at runtime.
* Always guard against `null` when a reference might be absent:

```java
String text = null;
// text.length(); // throws NullPointerException when executed
if (text != null) {
    IO.println(text.length());
}
```

### Clearing One Reference Does Not Destroy a Shared Object

Setting a reference variable to `null` only disconnects that variable from the object. As long as another live reference still points to the object, the object remains intact and usable:

```java
int[] one = {7};
int[] two = one;
one = null;
IO.println(two[0]); // 7
```

---

## 5. Automatic Memory Management (Garbage Collection)

Java uses **automatic garbage collection (GC)** to reclaim memory occupied by objects that are no longer reachable from any live reference.

* **Reachability-based cleanup**: Once an object has no live references pointing to it, it becomes eligible for garbage collection. You never manually deallocate objects in Java.
* **Non-deterministic timing**: The JVM decides when garbage collection runs; do not assume an unreachable object is reclaimed immediately.
* **Reference cycles**: Even if unreachable objects refer to each other in a cycle, a cycle alone does not keep them alive—if no live reference outside the cycle can reach them, the entire group can be reclaimed.
* **External resources**: Garbage collection manages **memory**, not deterministic closure of external system resources. Files, streams, and sockets must still be closed explicitly when their API requires it (for example, using `try`-with-resources or `.close()`; see [File Handling](../09_practical_java/02_file_handling/file_handling.md), section 9).

---

## 6. Passing References to Methods (Pass-by-Value)

Java **always passes arguments by value**—for both primitives and references.

* When passing a **primitive**, the method receives a copy of the primitive value. Modifying the parameter inside the method does not affect the caller's variable.
* When passing a **reference**, the method receives a **copy of the reference value** pointing to the same object in memory. Because both the caller's variable and the method parameter refer to the same object:
  * **Mutating the object** through the parameter **is visible** to the caller.
  * **Reassigning the parameter** inside the method only redirects the local parameter copy and **does not** change the caller's variable.

### Java 25 Example

```java
void resetFirst(int[] data) {
    data[0] = 0;                 // mutates the caller's array
    data = new int[] {10, 20};   // reassigns only the local parameter
}

void main() {
    int[] original = {3, 5};
    resetFirst(original);
    IO.println(original[0]);     // 0
}
```

### Traditional Class-Based Java Example

```java
public class ReferencePassingDemo {
    static void changePrimitive(int a) {
        a = 5;                   // changes only the local copy
    }

    static void changeArray(int[] a) {
        a[0] = 5;                // mutates the shared array
    }

    public static void main(String[] args) {
        int x = 10;
        changePrimitive(x);
        System.out.println(x);   // 10 (unchanged)

        int[] arr = {1, 2, 3};
        changeArray(arr);
        System.out.println(arr[0]); // 5 (mutated through shared reference)
    }
}
```

### Updating the Caller's Variable

To change a primitive in the caller, or switch the caller to a different object created inside a method, `return` the new value or reference and assign it in the caller:

```java
int increased(int n) {
    return n + 1;
}

// Inside main:
int count = 5;
count = increased(count); // 6
```

---

## 7. Building Dynamic and Linked Structures with Java References

Because Java variables hold references to objects, complex dynamic data structures are built directly by linking objects together through reference fields—without manual memory management.

* **Dynamic arrays**: `int[] b = new int[n];` allocates an array whose size `n` is determined at runtime. Two-dimensional arrays (`int[][] grid`) are arrays of references to row arrays, which is why rows can even have different lengths (jagged arrays).
* **Singly linked list**: Each `Node` object holds data and a `next` reference to the following `Node` (or `null` at the end of the list):

```java
class ListNode {
    int data;
    ListNode next;

    ListNode(int data, ListNode next) {
        this.data = data;
        this.next = next;
    }
}

void main() {
    ListNode head = new ListNode(10, null);
    head.next = new ListNode(20, null);

    for (ListNode cur = head; cur != null; cur = cur.next) {
        IO.print(cur.data + " "); // 10 20
    }
    IO.println();
}
```

```text
head ──► [10 | next] ──► [20 | null]
```

* **Binary tree**: Each `TreeNode` holds data along with `left` and `right` references to child nodes (or `null` when a child is absent):

```java
class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;

    TreeNode(int data, TreeNode left, TreeNode right) {
        this.data = data;
        this.left = left;
        this.right = right;
    }
}

void main() {
    TreeNode root = new TreeNode(10,
        new TreeNode(5, null, null),
        new TreeNode(15, null, null)
    );
    IO.println(root.left.data);  // 5
    IO.println(root.right.data); // 15
}
```

When nodes are unlinked (for example, setting `head = null`), the JVM's garbage collector automatically reclaims any nodes that are no longer reachable.

---

## 8. Identity (`==`) vs. Logical Equality (`equals`)

`==` on references checks **identity** (the same object, or both `null`), whereas `equals()` checks **logical equality** as defined by the class, defaulting to identity if not overridden.

See [Strings](../05_string/string.md), section 6.1, for comparing text, [Data Abstraction](../06_data_abstraction/data_abstraction.md), section 6, for overriding `equals()` and `hashCode()`, and [Arrays](../04_arrays/array/array.md), section 7, for `Arrays.equals` and `Arrays.deepEquals`.

---

## 9. Independent Copies (Shallow vs. Deep Copy)

Assigning `b = a` only creates an alias. An independent copy must be made explicitly:

* **Shallow copy**: duplicates only the outer array or object; nested mutable objects are still shared.
* **Deep copy**: also duplicates the nested mutable objects.

See [Arrays](../04_arrays/array/array.md), section 5.1, and [2D Arrays](../04_arrays/2d_array/2d_array.md), section 6, for copying arrays, and [Data Abstraction](../06_data_abstraction/data_abstraction.md), section 7.1, for copying objects.

---

## 10. Quick Reference

| Concept | Java Syntax / Behavior |
| --- | --- |
| **Create object / array** | `new ClassName(...)`, `new int[n]` |
| **Empty reference** | `null` (fields and array elements default to `null`) |
| **Access member** | `obj.field`, `obj.method(...)`, `arr[i]` |
| **Alias (shared reference)** | `int[] b = a;` (both point to the same array) |
| **Identity comparison** | `a == b` (same object or both `null`) |
| **Logical / array equality** | `Objects.equals(a, b)`, `Arrays.equals(a, b)`, `Arrays.deepEquals(a, b)` |
| **Copy 1D array** | `Arrays.copyOf(a, a.length)` |
| **Parameter passing** | Pass-by-value (copies reference value; can mutate object, cannot rebind caller variable) |
| **Memory reclamation** | Automatic via JVM Garbage Collection (explicitly close external resources) |
