# Collections — ArrayList

## 1. Why ArrayList?

An array has a length fixed at allocation. An ArrayList is a resizable-array implementation of the List abstraction. It stores a sequence of values, maintains their order, and adjusts its internal capacity automatically as elements are added.

| Feature | Array | ArrayList |
| --- | --- | --- |
| Declaration | String[] | ArrayList<String> |
| Number of slots/elements | Fixed | Dynamic |
| Access | a[index] | list.get(index) |
| Count | a.length | list.size() |
| Insert/remove | Must manage/copy yourself | add(), remove() |
| Element type | Primitive or reference | Reference type |
| Library | Language feature | java.util |

Capacity (allocated backing storage) is not the same as size (number of elements present). `new ArrayList<>(10)` creates an empty list with an initial capacity, not ten elements. Removal decreases logical size; it does not necessarily immediately shrink the backing storage.

## 2. Creation and generics

```java
import java.util.ArrayList;

void main() {
    ArrayList<String> names = new ArrayList<>();
    ArrayList<Integer> scores = new ArrayList<>();
    scores.add(90);
    int score = scores.get(0);
    IO.println(score);
}
```

Angle brackets provide a type argument; the diamond operator `<>` lets the compiler infer the type argument on construction. Generics make the intended element type clear and catch incompatible insertions at compile time. Do not use a raw `ArrayList` for new type-safe code.

Generic collections cannot use primitive type arguments such as `ArrayList<int>`. Use wrapper reference classes instead:

| Primitive | Wrapper |
| --- | --- |
| byte | Byte |
| short | Short |
| int | Integer |
| long | Long |
| float | Float |
| double | Double |
| char | Character |
| boolean | Boolean |

Autoboxing automatically converts many primitive values to wrapper objects; unboxing extracts a primitive value. Unboxing a null wrapper throws NullPointerException. A list can hold null references, but whether it should is a design decision.

## 3. Add, read and update

```java
ArrayList<String> items = new ArrayList<>();
items.add("CPU");       // [CPU]
items.add("GPU");       // [CPU, GPU]
items.add(1, "RAM");    // [CPU, RAM, GPU]
String first = items.get(0);
items.set(2, "SSD");    // [CPU, RAM, SSD]
```

Insertion shifts items after the index to the right. A `get` or `set` index must be between zero and size − 1. Insertion accepts index size as well. A list is not an array: use methods, not bracket indexing.

## 4. Remove and search

```java
items.remove(0);        // remove by index; [RAM, SSD]
items.remove("SSD");   // remove first matching value; [RAM]
boolean found = items.contains("RAM");
int position = items.indexOf("RAM"); // 0
```

For integer lists, be careful: `remove(1)` removes index 1, but `remove(Integer.valueOf(1))` removes the first matching integer value 1.

```java
ArrayList<Integer> numbers = new ArrayList<>();
numbers.add(7);
numbers.add(1);
numbers.add(9);
numbers.remove(Integer.valueOf(1)); // [7, 9]
```

The equality-based methods use the relevant equality contract. Strings compare their text; records use their component values; custom objects may use identity unless they override equals.

## 5. Traversal

```java
for (int i = 0; i < items.size(); i++) {
    IO.println(i + ": " + items.get(i));
}

for (String item : items) {
    IO.println(item);
}
```

Use indexed traversal when indexing or replacing items. Use enhanced for when only reading the values. Avoid structurally adding/removing elements inside enhanced-for traversal; doing so can invalidate iteration and cause ConcurrentModificationException. Use a suitable removal strategy (such as removeIf when appropriate, or index traversal in reverse).

## 6. Common methods

| Method | Result / effect |
| --- | --- |
| add(value) | Append; returns true |
| add(index, value) | Insert at position |
| get(index) | Return element |
| set(index, value) | Replace; returns previous element |
| remove(index) | Remove and return element |
| remove(value) | Remove first equal value, return success boolean |
| size() | Element count |
| contains(value) | Whether matching element exists |
| indexOf(value) | Index of first match, or −1 |
| isEmpty() | Whether size is 0 |
| clear() | Remove all elements |

The list can be printed directly with its content representation, unlike a primitive array.

## 7. Dynamic user input

```java
import java.util.ArrayList;

void main() {
    ArrayList<String> entries = new ArrayList<>();
    while (true) {
        String line = IO.readln("Entry (blank to finish): ");
        if (line == null || line.isBlank()) {
            break;
        }
        entries.add(line.strip());
    }
    IO.println(entries);
    IO.println("Count: " + entries.size());
}
```

Use a sentinel value, explicit count, or EOF to terminate input. If reading numbers, parse each line and handle invalid text before adding it.

## 8. ArrayLists of objects and records

```java
import java.util.ArrayList;

record CourseMark(String course, int mark) {}

void main() {
    ArrayList<CourseMark> marks = new ArrayList<>();
    marks.add(new CourseMark("Java", 85));
    marks.add(new CourseMark("Math", 90));
    for (CourseMark mark : marks) {
        IO.println(mark.course() + " = " + mark.mark());
    }
}
```

The list holds references to objects. Assigning the list to another variable aliases the same list. Constructing a new ArrayList from an existing list copies the container but not its mutable element objects.

## 9. Choosing the appropriate container

Use arrays when the number of elements is fixed, primitive storage is desirable, or an algorithm specifically needs an array. Use ArrayList when the number of stored elements changes or list operations are useful. ArrayList indexed get/set normally run in constant time; appending has amortized constant time; insertion/removal in the middle can require shifting elements. Choose based on operations and data model, not blanket claims that one is always faster.

## Sources

- TAMK PL1: [ArrayLists](https://nullgarden.course.tamk.cloud/programming-languages-1/lesson-08/08_-_ArrayLists/), [Records](https://nullgarden.course.tamk.cloud/programming-languages-1/lesson-08/08_-_Records/).
- Java SE 25 standard library: [ArrayList](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/ArrayList.html).
