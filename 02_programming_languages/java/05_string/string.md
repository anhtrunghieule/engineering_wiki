# Strings and Character Processing in Java (Java 25 vs. Traditional Java)

## 1. Characters vs. Strings and UTF-16 Representation

A **character** (`char`) is a primitive type representing a single UTF-16 code unit (16 bits), such as a letter, digit, punctuation mark, or control character. A **String** (`String`) is an immutable object representing an ordered sequence of UTF-16 code units, used to store names, sentences, addresses, and messages. `String` belongs to `java.lang`, so no `import` statement is required.

```java
char letter = 'J';        // single quotes: char literal
String word = "Java";     // double quotes: String literal
String empty = "";        // empty string (length 0)
String absent = null;     // null reference (no object)
```

* **Quote styles**: Single quotes (`'A'`) create `char` literals; double quotes (`"Hello"`) create `String` literals.
* **`null` vs. `""`**: A `null` reference is **not** an empty string. Calling any method (such as `length()` or `equals()`) on a `null` reference throws `NullPointerException`.
* **UTF-16 units vs. visual characters**: For basic ASCII text, one `char` equals one visual character. However, supplementary Unicode code points (such as many emoji) are encoded using **two** UTF-16 code units, so `length()` counts UTF-16 code units rather than necessarily the number of visually perceived characters.

---

## 2. Creation, Immutability, and the String Pool

### 2.1 String Literals vs. `new String(...)`

```java
String first = "Java";                    // string literal
String second = "Java";                   // interned literal, same reference
String independent = new String("Java");  // separate String object
```

The JVM interns string literals and certain constant strings in the **string pool**, allowing identical literals to share the same `String` object in memory. Constructing with `new String(...)` forces a separate wrapper object (without necessarily creating a new pool entry if the literal already exists). Prefer string literals for normal strings.

### 2.2 Immutability and Reassignment

`String` objects are **immutable**—once created, their character sequence cannot be modified in place. String operations do not mutate the existing `String`; they return a new `String` (or occasionally reuse an existing one). Reassigning a variable points that variable to a different `String` object rather than mutating the original object.

```java
String name = "java";
name.toUpperCase();             // ignored result; name still refers to "java"
name = name.toUpperCase();      // variable reassigned; now refers to "JAVA"
```

### 2.3 Modifying Characters in a String (`StringBuilder` vs. Substrings)

Because `String` is immutable, attempting to assign to a character index (such as `s[5] = '@'` or `s.charAt(5) = '@'`) is a **compile-time error** in Java. To replace or build characters dynamically, use `StringBuilder` or concatenate substrings.

**Using `StringBuilder` (Mutable Buffer)**:

```java
// Traditional Java
String s = "Ho Tuan Thanh";
StringBuilder builder = new StringBuilder(s);
builder.setCharAt(5, '@');
s = builder.toString();
System.out.println(s); // Ho Tu@n Thanh
```

*(In Java 25, replace `System.out.println(s);` with `IO.println(s);`.)*

**Using Substring Concatenation**:

```java
// Traditional Java
String s = "Ho Tuan Thanh";
String left = s.substring(0, 5);   // "Ho Tu"
String right = s.substring(6);     // "n Thanh"
s = left + "@" + right;
System.out.println(s);             // Ho Tu@n Thanh
```

For repeated string construction inside loops, `StringBuilder` (`append(...)`, `toString()`) avoids creating many intermediate `String` objects:

```java
// Java 25
StringBuilder builder = new StringBuilder();
builder.append("Java").append(' ').append(25);
String text = builder.toString();
IO.println(text); // Java 25
```

---

## 3. Reading Strings and Handling Input: Java 25 vs. Traditional Java

### 3.1 Version Comparison Summary

| Aspect | Java 25 (Compact Source Style) | Traditional Java (Class-Based Style) |
| --- | --- | --- |
| **Read an entire line** | `IO.readln()` or `IO.readln(prompt)` (returns `String`, or `null` at EOF) | `Scanner sc = new Scanner(System.in);` → `sc.nextLine()` |
| **Read a single token** | Read line with `IO.readln()` then `split(...)` | `sc.next()` (skips leading whitespace, stops at next whitespace) |
| **Read a `char`** | `IO.readln().charAt(0)` (check non-null and non-empty) | `sc.nextLine().charAt(0)` (line must be non-empty) |
| **Print to console** | `IO.print(...)`, `IO.println(...)` | `System.out.print(...)`, `System.out.println(...)`, `System.out.printf(...)` |
| **Number parsing** | `Integer.parseInt(line.strip())`, `Double.parseDouble(...)` | `sc.nextInt()`, `sc.nextDouble()`, or `Integer.parseInt(...)` |

### 3.2 Java 25: Line-Oriented Input with `java.lang.IO`

In **Java 25**, `IO.readln()` reads a complete line of text as a `String` (or `null` at end-of-input). To convert input text to numbers, use parsing methods and handle `NumberFormatException` where invalid input is possible:

```java
void main() {
    String name = IO.readln("Name: ");
    String line = IO.readln("Quantity: ");
    if (line != null) {
        try {
            int quantity = Integer.parseInt(line.strip());
            IO.println(name + " ordered " + quantity + " items.");
        } catch (NumberFormatException e) {
            IO.println("Expected a whole number.");
        }
    }
}
```

* Avoid mixing `java.lang.IO` reads with `Scanner` or other readers on `System.in` in the same process due to internal buffering.

### 3.3 Traditional Java: `Scanner` Token vs. Line Input and the Empty-String Bug

In **Traditional Java**, `Scanner` distinguishes between reading **one token** (`sc.next()`) and reading **an entire line** (`sc.nextLine()`):

```java
import java.util.Scanner;

public class StringInputDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Reading a single character from a non-empty line
        char c = sc.nextLine().charAt(0);
        System.out.println(c);

        // Reading one token (e.g., input "Ho Tuan Thanh" -> "Ho")
        String firstWord = sc.next();
        System.out.println(firstWord);
    }
}
```

#### The Empty-String Bug After Token or Number Input

When a token reader (`sc.nextInt()`, `sc.nextDouble()`, or `sc.next()`) reads a value, it leaves the trailing newline character (`\n`) in the input buffer. If you immediately call `sc.nextLine()`, it consumes that leftover newline and returns an **empty string** instead of the next line:

| Input | Without Consuming Newline | With Newline Consumed |
| --- | --- | --- |
| `3\nHo Tuan Thanh\n` | `n: 3; s: (empty)` | `n: 3; s: Ho Tuan Thanh` |
| `3.14\nHo Tuan Thanh\n` | `n: 3.14; s: (empty)` | `n: 3.14; s: Ho Tuan Thanh` |
| `Kiet\nHo Tuan Thanh\n` | `n: Kiet; s: (empty)` | `n: Kiet; s: Ho Tuan Thanh` |

**Fix in Traditional Java** (consume the rest of the current line with an extra `sc.nextLine()`, or use `sc.skip("\n")` when an exact newline is guaranteed):

```java
import java.util.Scanner;

public class MixedInputFix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine(); // consume remaining newline after the integer
        String s = sc.nextLine(); // read the actual next line
        System.out.println("n: " + n);
        System.out.println("s: " + s);
    }
}
```

---

## 4. Length, Assignment, Concatenation, Indexing, and Traversal

### 4.1 Length

Java strings use the **`length()` method** (unlike arrays, which use the `.length` field).

```java
// Traditional Java
String name = "Thanh";
System.out.println(name.length()); // 5
```

```java
// Java 25
String token = "Tampere";
IO.println(token.length()); // 7
```

### 4.2 Assignment, Concatenation, and `char` Arithmetic

Assigning a `String` variable copies the reference. The `+` operator concatenates when **either** operand is a `String`, evaluating left-to-right at the same precedence:

```java
// Traditional Java
String name1 = "Thanh";
String name2 = name1;
String first = "Thanh", last = "Ho";
String full = first + " " + last; // "Thanh Ho"
```

```java
// Java 25
IO.println("Total: " + 2 + 3);    // "Total: 23" (left-to-right string concatenation)
IO.println("Total: " + (2 + 3));  // "Total: 5"  (parentheses force addition first)
IO.println(2 + 3 + " items");     // "5 items"   (2 + 3 adds as ints before concatenation)
IO.println('a' + 'b');            // 195         (char arithmetic: 97 + 98)
IO.println("" + 'a' + 'b');       // "ab"        (leading empty String triggers concatenation)
```

### 4.3 Accessing Characters by Index

String indices are **zero-based**, running from `0` to `s.length() - 1`. Spaces also occupy positions:

| Index | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 | 12 |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| **Char** | `H` | `o` | `SP` | `T` | `u` | `a` | `n` | `SP` | `T` | `h` | `a` | `n` | `h` |

* `charAt(index)` requires `0 <= index < length()`. Passing a negative index or an index `>= length()` (such as `charAt(-1)` or `charAt(14)`) throws `StringIndexOutOfBoundsException`.

```java
// Traditional Java
String s = "Ho Tuan Thanh";
System.out.println(s.charAt(0));  // H
System.out.println(s.charAt(8));  // T
System.out.println(s.charAt(12)); // h
```

```java
// Java 25
String token = "Tampere";
IO.println(token.charAt(0));                    // T
IO.println(token.charAt(token.length() - 1));   // e
```

### 4.4 Traversing Strings

Use an **index loop** when position matters (e.g., inspecting `i - 1`), and an **enhanced `for` loop** over `s.toCharArray()` when only character values are needed:

**Traditional Java**:

```java
String s = "Ho Tuan Thanh";

// Index-based traversal
for (int i = 0; i < s.length(); i++) {
    System.out.printf("%c ", s.charAt(i));
}

// Character-based traversal
for (char ch : s.toCharArray()) {
    System.out.printf("%c ", ch);
}
```

**Java 25**:

```java
String s = "Ho Tuan Thanh";
for (int i = 0; i < s.length(); i++) {
    IO.print(s.charAt(i) + " ");
}
IO.println();
```

---

## 5. ASCII Character Codes and Digit Filtering

### 5.1 Complete 128-Code ASCII Reference Table

ASCII maps integers `0`–`127` to control and printable characters (`SP` = space, `DEL` = delete). Basic Latin characters in Java `char` (UTF-16) share these exact numeric values.

| DEC | CHAR | DEC | CHAR | DEC | CHAR | DEC | CHAR |
| ---: | --- | ---: | --- | ---: | --- | ---: | --- |
| 0 | NUL | 32 | SP | 64 | @ | 96 | `` ` `` |
| 1 | SOH | 33 | ! | 65 | A | 97 | a |
| 2 | STX | 34 | " | 66 | B | 98 | b |
| 3 | ETX | 35 | # | 67 | C | 99 | c |
| 4 | EOT | 36 | $ | 68 | D | 100 | d |
| 5 | ENQ | 37 | % | 69 | E | 101 | e |
| 6 | ACK | 38 | & | 70 | F | 102 | f |
| 7 | BEL | 39 | ' | 71 | G | 103 | g |
| 8 | BS | 40 | ( | 72 | H | 104 | h |
| 9 | HT | 41 | ) | 73 | I | 105 | i |
| 10 | LF | 42 | * | 74 | J | 106 | j |
| 11 | VT | 43 | + | 75 | K | 107 | k |
| 12 | FF | 44 | , | 76 | L | 108 | l |
| 13 | CR | 45 | - | 77 | M | 109 | m |
| 14 | SO | 46 | . | 78 | N | 110 | n |
| 15 | SI | 47 | / | 79 | O | 111 | o |
| 16 | DLE | 48 | 0 | 80 | P | 112 | p |
| 17 | DC1 | 49 | 1 | 81 | Q | 113 | q |
| 18 | DC2 | 50 | 2 | 82 | R | 114 | r |
| 19 | DC3 | 51 | 3 | 83 | S | 115 | s |
| 20 | DC4 | 52 | 4 | 84 | T | 116 | t |
| 21 | NAK | 53 | 5 | 85 | U | 117 | u |
| 22 | SYN | 54 | 6 | 86 | V | 118 | v |
| 23 | ETB | 55 | 7 | 87 | W | 119 | w |
| 24 | CAN | 56 | 8 | 88 | X | 120 | x |
| 25 | EM | 57 | 9 | 89 | Y | 121 | y |
| 26 | SUB | 58 | : | 90 | Z | 122 | z |
| 27 | ESC | 59 | ; | 91 | [ | 123 | { |
| 28 | FS | 60 | < | 92 | \ | 124 | \| |
| 29 | GS | 61 | = | 93 | ] | 125 | } |
| 30 | RS | 62 | > | 94 | ^ | 126 | ~ |
| 31 | US | 63 | ? | 95 | _ | 127 | DEL |

**Key ASCII Ranges**:
* Digits `'0'`–`'9'`: `48`–`57`
* Uppercase letters `'A'`–`'Z'`: `65`–`90`
* Lowercase letters `'a'`–`'z'`: `97`–`122`
* For ASCII English letters: `lowercase code = uppercase code + 32`.

### 5.2 Casting Between `char` and `int`

```java
// Traditional Java
System.out.println((int) 'A'); // 65
System.out.println((int) 'a'); // 97
System.out.println((int) 'B'); // 66
System.out.println((int) '5'); // 53

System.out.println((char) 65); // A
System.out.println((char) 66); // B
System.out.println((char) 49); // 1
System.out.println((char) 53); // 5
```

### 5.3 Filtering Digits from a String

Scan each character and append it to a `StringBuilder` if it falls within `'0'` to `'9'`:

```java
String s = "Gr3en22";
StringBuilder ans = new StringBuilder();
for (char ch : s.toCharArray()) {
    if (ch >= '0' && ch <= '9') {
        ans.append(ch);
    }
}
// Traditional Java: System.out.println(ans);  -> 322
// Java 25:          IO.println(ans);          -> 322
```

---

## 6. Equality, Lexicographic Ordering, and Substring Search

### 6.1 Equality (`equals` vs. `==`) and Null Safety

For `String` objects, `==` compares **object identity** (whether two references point to the exact same object), whereas `equals()` compares **text content**:

```java
// Java 25
String a = "Java";
String b = new String("Java");
IO.println(a == b);                      // false: different objects
IO.println(a.equals(b));                 // true: same contents
IO.println(a.equalsIgnoreCase("java"));  // true: case-insensitive
```

For null-safe equality comparisons, call `equals` on a known non-null literal (e.g., `"Java".equals(input)`) or use `java.util.Objects.equals(a, b)`.

### 6.2 Lexicographic Comparison (`compareTo` and `compareToIgnoreCase`)

`compareTo` compares strings from left to right based on UTF-16/ASCII character codes until the first differing character or the end of a shorter prefix. In ASCII, uppercase letters (`65`–`90`) precede lowercase letters (`97`–`122`).

```java
// Traditional Java
String a = "Big-O Coding", b = "Google";
System.out.println(a.compareTo(b));                    // negative (a < b)
System.out.println("thanh".compareTo("Thanh"));        // positive ('t' > 'T')
System.out.println("thanh".compareToIgnoreCase("Thanh")); // 0 (equal ignoring case)
```

* Check the **sign** (`< 0`, `== 0`, `> 0`) of `compareTo`—do not assume the return value is strictly `-1` or `1`.
* Case conversion (`toLowerCase()`, `toUpperCase()`) can be locale-sensitive. For machine identifiers or locale-independent normalization, use `toLowerCase(Locale.ROOT)` or `toUpperCase(Locale.ROOT)`.

### 6.3 Searching for a Substring

* `indexOf(value)` returns the zero-based index of the first match, or `-1` if not found.
* `lastIndexOf(value)` returns the last match index, or `-1`.
* `contains(sequence)`, `startsWith(prefix)`, and `endsWith(suffix)` return `boolean`.

Never use an unchecked `-1` result as an index:

```java
// Java 25
String input = "alpha:beta";
int separator = input.indexOf(':');
if (separator >= 0) {
    String key = input.substring(0, separator);
    String value = input.substring(separator + 1);
    IO.println(key + " = " + value); // alpha = beta
}
```

**Case-insensitive search**: Normalize both strings to lowercase before calling `indexOf`:

```java
// Traditional Java
String s1 = "Ho Tuan Thanh";
String s2 = "thanh";
int pos = s1.toLowerCase().indexOf(s2.toLowerCase());
System.out.println(pos); // 8
```

---

## 7. Substrings, Whitespace, Replacement, and Splitting

### 7.1 Extracting Substrings

`substring(begin, end)` extracts the half-open range `[begin, end)`—meaning `begin` is **inclusive** and `end` is **exclusive**, so the extracted length is `end - begin`. Omitting `end` (`substring(begin)`) extracts to the end of the string.

```java
// Traditional Java
String s = "Ho Tuan Thanh";
System.out.println(s.substring(3, 7)); // "Tuan" (length 7 - 3 = 4)
System.out.println(s.substring(3));    // "Tuan Thanh"
```

```java
// Java 25
String token = "Tampere";
IO.println(token.substring(0, 3));     // "Tam"
IO.println(token.substring(3));        // "pere"
```

### 7.2 Whitespace Checking, Stripping, and Replacement

* `isEmpty()`: returns `true` only when `length() == 0`.
* `isBlank()`: returns `true` if empty or composed solely of whitespace (`Character.isWhitespace`).
* `strip()`: removes leading and trailing whitespace using `Character.isWhitespace` (preferred over legacy `trim()`, which only removes characters with code point `<= U+0020`).
* `replace(target, replacement)`: replaces all literal occurrences of a character or character sequence.

```java
// Java 25
String padded = "   Java   ";
String cleaned = padded.strip();       // "Java"
IO.println("".isEmpty());              // true
IO.println("   ".isEmpty());           // false
IO.println("   ".isBlank());           // true
IO.println("a-b-a".replace("a", "x")); // "x-b-x"
```

### 7.3 Splitting and Joining Strings

`split(regex)` splits a string around matches of a **regular expression** (not always a plain literal) and returns a `String[]`.

**Traditional Java (Semicolon Delimiter)**:

```java
String s = "nstnguyen;dtphuyen;nvaminh;nqchuong";
String[] a = s.split(";");
for (String token : a) {
    System.out.println(token);
}
```

**Java 25 (Comma Delimiter and `String.join`)**:

```java
String[] fields = "id,name,score".split(",");
IO.println(java.util.Arrays.toString(fields)); // [id, name, score]
IO.println(String.join(" | ", fields));        // id | name | score
```

**Important `split` nuances**:
* Because `split` takes a regex, special regex characters must be escaped—for example, use `split("\\.")` to split on a literal dot `.`.
* By default, `split(regex)` discards trailing empty fields; pass `-1` as a second argument (`split(",", -1)`) to preserve them.
* To split lines across platform line endings, use `text.split("\\R")` or `text.lines()` (which returns a stream of lines).
* For structured CSV containing quoted commas, a simple `split(",")` is insufficient.

---

## 8. String Method and Conversion Reference

### 8.1 Core `String` Methods

*(Examples assume `String s = "Java Java";` unless noted otherwise.)*

| Method | Return Type | Purpose / Example |
| --- | --- | --- |
| `length()` | `int` | Number of UTF-16 code units: `s.length()` → `9` |
| `charAt(index)` | `char` | Unit at zero-based index: `s.charAt(0)` → `'J'` |
| `substring(begin)` | `String` | Suffix from `begin` (inclusive) to end |
| `substring(begin, end)` | `String` | Range `[begin, end)`: `s.substring(0, 4)` → `"Java"` |
| `indexOf(value)` | `int` | First occurrence index or `-1`: `s.indexOf("Java")` → `0` |
| `lastIndexOf(value)` | `int` | Last occurrence index or `-1`: `s.lastIndexOf("Java")` → `5` |
| `contains(sequence)` | `boolean` | Checks if string contains the character sequence |
| `startsWith(prefix)` | `boolean` | Checks if string starts with `prefix` |
| `endsWith(suffix)` | `boolean` | Checks if string ends with `suffix` |
| `equals(object)` | `boolean` | Case-sensitive content equality |
| `equalsIgnoreCase(text)` | `boolean` | Case-insensitive content equality |
| `compareTo(text)` | `int` | Lexicographic order (`< 0`, `0`, `> 0`) |
| `compareToIgnoreCase(text)` | `int` | Case-insensitive lexicographic order |
| `isEmpty()` | `boolean` | `true` if `length() == 0` |
| `isBlank()` | `boolean` | `true` if empty or whitespace-only (`Character.isWhitespace`) |
| `strip()` | `String` | Removes leading/trailing whitespace (`Character.isWhitespace`) |
| `trim()` | `String` | Legacy removal of leading/trailing chars `<= U+0020` |
| `replace(target, replacement)` | `String` | Literal character/sequence replacement |
| `split(regex)` | `String[]` | Splits around regex matches |
| `toUpperCase()` / `toLowerCase()` | `String` | Case conversion (use `Locale.ROOT` for locale independence) |
| `repeat(n)` | `String` | Repeats the string `n` times |
| `toCharArray()` | `char[]` | Converts string to a new `char` array |
| `String.valueOf(value)` | `String` | Static conversion from primitive or object to `String` |
| `String.join(delimiter, parts)` | `String` | Joins multiple strings with a delimiter |

### 8.2 Converting Between Strings and Numbers

| Conversion | Method |
| --- | --- |
| `String` → `int` | `Integer.parseInt(text)` |
| `String` → `long` | `Long.parseLong(text)` |
| `String` → `double` | `Double.parseDouble(text)` |
| `String` → `float` | `Float.parseFloat(text)` |
| Number → `String` | `String.valueOf(number)` |
| Number → `String` | `Integer.toString(n)`, `Double.toString(d)` |

```java
String quantityText = "12";
int quantity = Integer.parseInt(quantityText);
double price = Double.parseDouble("2.50");
String totalText = String.valueOf(quantity * price); // "30.0"
```

---

## 9. Escape Sequences and Text Blocks

### 9.1 Escape Sequences

Escape sequences represent special control or literal characters inside character literals (`'\n'`, `'\t'`) and string literals:

| Escape | Meaning | Example |
| --- | --- | --- |
| `\n` | Newline | `"kiet\nhan"` → two lines |
| `\t` | Horizontal tab | `"kiet\thanh"` → tab-separated |
| `\r` | Carriage return | — |
| `\b` | Backspace | — |
| `\f` | Form feed | — |
| `\'` | Single quote | `'\''` |
| `\"` | Double quote | `"He said: \"Hi\""` |
| `\\` | Literal backslash | `"C:\\Users\\Student"` / `"kiet\\thanh\\khuyen"` |

### 9.2 Text Blocks (Multiline Strings)

Text blocks use triple double quotes (`"""`) for multiline strings such as SQL queries, HTML, or formatted messages. The opening `"""` must be followed by a line terminator. Common incidental indentation is stripped based on the placement of the content and the closing `"""` delimiter:

```java
String query = """
        SELECT id, name
        FROM students
        WHERE active = true;
        """;
```

Text blocks produce ordinary `String` objects and support escape sequences when needed.

---

## 10. Quick Reference: Java 25 vs. Traditional Java

| Task | Java 25 | Traditional Java |
| --- | --- | --- |
| **Read entire line** | `IO.readln()` / `IO.readln(prompt)` | `sc.nextLine()` (via `Scanner`) |
| **Read single token** | `IO.readln()` + `split(...)` | `sc.next()` |
| **Print output** | `IO.println(s)` / `IO.print(s)` | `System.out.println(s)` / `System.out.print(s)` |
| **Length** | `s.length()` | `s.length()` |
| **Access character** | `s.charAt(i)` | `s.charAt(i)` |
| **Modify characters** | `StringBuilder` / `substring` | `StringBuilder` / `substring` |
| **Traverse characters** | `for (char c : s.toCharArray())` | `for (char c : s.toCharArray())` |
| **Content equality** | `a.equals(b)` / `Objects.equals(a, b)` | `a.equals(b)` |
| **Ordering / ignore case** | `a.compareTo(b)` / `compareToIgnoreCase(b)` | `a.compareTo(b)` / `compareToIgnoreCase(b)` |
| **Search substring** | `s.indexOf(t)` (`-1` if not found) | `s.indexOf(t)` (`-1` if not found) |
| **Extract range `[start, end)`** | `s.substring(start, end)` | `s.substring(start, end)` |
| **Whitespace cleanup** | `s.strip()`, `s.isBlank()` | `s.strip()` / `s.trim()`, `s.isBlank()` |
| **Split / join** | `s.split(";")`, `String.join(...)` | `s.split(";")`, `String.join(...)` |
| **Char ↔ ASCII int** | `(int) c` / `(char) n` | `(int) c` / `(char) n` |
| **Parse / convert** | `Integer.parseInt(s)` / `String.valueOf(x)` | `Integer.parseInt(s)` / `String.valueOf(x)` |
