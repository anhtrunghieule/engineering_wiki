# Strings and Character Processing in Python

A **character** represents a single text symbol—such as a letter, digit, punctuation mark, or control character—while a **string** is an ordered sequence of text units used to represent names, messages, addresses, and titles.

---

## 1. Creating Strings and Reading Input

Unlike languages such as C++ and Java that distinguish between a `char` type (single quotes) and a string type (double quotes), Python represents both characters and strings using the `str` type. A single character in Python is simply a `str` of length `1`, and both single quotes (`'...'`) and double quotes (`"..."`) are valid for string literals.

```python
name = "Thanh"
c = 'A'  # also a string (str of length 1)
print(name)
print(c)
```

### Reading an Entire Line vs. a Single Token

There is an important distinction between reading a **token** (skipping leading whitespace and stopping at the next whitespace) and reading an entire **line** (preserving spaces inside the line and consuming the line ending):

* **Reading an entire line**: `input()` reads the full line from standard input.
* **Reading a single token**: Split the line with `.split()` and take the first element if the line is non-empty.

```python
name = input()  # reads entire line, e.g., "Ho Tuan Thanh"
print(name)     # Ho Tuan Thanh

# To get just the first word from a non-empty line:
parts = name.split()
if parts:
    print(parts[0])  # Ho
```

### Avoiding the Empty-String Bug After Numeric Input

In languages like C++ and Java, reading a number or token leaves a trailing newline in the input buffer, causing a subsequent line read to return an empty string. Python's `input()` avoids this issue because each call consumes the entire line including its newline terminator:

```python
n = int(input())  # or float(input())
s = input()       # reads the next line cleanly
print("n:", n)
print("s:", s)
```

---

## 2. Length, Assignment, Concatenation, and Indexing

### String Length (`len()`)

The built-in `len()` function returns the number of characters (Unicode code points) in a string:

```python
name = "Thanh"
print(len(name))  # 5
```

### Assignment and Concatenation

Assignment binds an existing string value to another variable. Concatenation joins strings from left to right using the `+` operator; any separator such as a space must be inserted explicitly:

```python
name1 = "Thanh"
name2 = name1

first, last = "Thanh", "Ho"
full = first + " " + last  # Thanh Ho
```

### Accessing Characters by Index

Indexes start at `0`. For a string of length `n`, valid forward indexes range from `0` to `n - 1`, and spaces also occupy positions. Python also supports **negative indexing**, where `-1` refers to the last character:

| Index | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 | 12 |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **Char** | `H` | `o` | `SP` | `T` | `u` | `a` | `n` | `SP` | `T` | `h` | `a` | `n` | `h` |
| **Neg. Index** | -13 | -12 | -11 | -10 | -9 | -8 | -7 | -6 | -5 | -4 | -3 | -2 | -1 |

*(Note: `SP` denotes a space character; the string has 13 characters.)*

Accessing an index outside the valid range raises an `IndexError`:

```python
s = "Ho Tuan Thanh"
print(s[0])   # H
print(s[8])   # T
print(s[12])  # h
print(s[-1])  # h
# s[14] raises IndexError
```

---

## 3. Immutability, Traversal, and Escape Sequences

### Immutability and Replacing Characters

Python strings are **immutable**, meaning an existing `str` object cannot be modified in place. Attempting item assignment such as `s[5] = "@"` raises a `TypeError`.

To replace a character, construct a new string using **slicing** and **concatenation** (and reassign the variable if needed):

```python
s = "Ho Tuan Thanh"
left = s[:5]
right = s[6:]
s = left + "@" + right
print(s)  # Ho Tu@n Thanh
```

### Traversing Strings

Choose the traversal style based on whether character positions are needed:

* **Index-based loop**: Use `for i in range(len(s)):` when the position matters (for example, checking the preceding character `s[i - 1]`).
* **Character-based loop**: Use `for ch in s:` when you only need each character's value.

```python
s = "Ho Tuan Thanh"

# Index-based traversal
for i in range(len(s)):
    print(s[i], end=" ")

# Character-based traversal
for ch in s:
    print(ch, end=" ")
```

### Escape Sequences

Escape sequences represent special control or literal characters inside string literals. In Python, each escape sequence produces a single character (a `str` of length `1`):

| Escape Sequence | Meaning | Text Example |
| :--- | :--- | :--- |
| `\n` | New line | `"kiet\nhan"` → two lines |
| `\t` | Horizontal tab | `"kiet\thanh"` → tab-separated |
| `\"` | Literal double quote | `"He said: \"Hi\""` |
| `\\` | Literal backslash | `"kiet\\thanh\\khuyen"` |

---

## 4. Character Encoding (ASCII) and Character Filtering

ASCII maps integers `0`–`127` to text and control characters. In ASCII-compatible environments:

* **Space (`SP`)**: `32`
* **Digits (`'0'`–`'9'`)**: `48`–`57`
* **Uppercase letters (`'A'`–`'Z'`)**: `65`–`90`
* **Lowercase letters (`'a'`–`'z'`)**: `97`–`122`
* **Case offset**: Converting `'a'`–`'z'` to `'A'`–`'Z'` shifts by `-32`; converting `'A'`–`'Z'` to `'a'`–`'z'` shifts by `+32`.

### Converting Between Characters and Codes (`ord()` and `chr()`)

In Python, `ord()` converts a single-character string to its integer code point, and `chr()` converts an integer code point back to a character:

```python
print(ord('A'), ord('a'), ord('B'), ord('5'))  # 65 97 66 53
print(chr(65), chr(66), chr(49), chr(53))      # A B 1 5
```

### Filtering Characters by Range

Because digit characters `'0'` through `'9'` are contiguous in ASCII, you can filter digits from a string using a chained comparison:

```python
s = "Gr3en22"
ans = ""
for ch in s:
    if '0' <= ch <= '9':
        ans += ch
print(ans)  # 322
```

---

## 5. Comparing, Searching, Slicing, and Splitting

### Lexicographic Comparison

Strings are compared **lexicographically** (from left to right until the first differing character or until a shorter prefix ends) using standard relational operators (`<`, `<=`, `==`, `!=`, `>=`, `>`). Comparisons are **case-sensitive** by default, and in ASCII uppercase letters precede lowercase letters.

To perform a **case-insensitive** comparison on ASCII text, normalize both strings with `.lower()`:

```python
print("Big-O Coding" < "Google")             # True
print("thanh" == "Thanh")                    # False
print("thanh".lower() == "Thanh".lower())    # True
```

### Searching for a Substring

Use `s1.find(s2)` to locate the first occurrence of substring `s2` inside `s1`. It returns the starting index (`>= 0`) if found, or `-1` if not found. When checking whether a match exists, test `>= 0` rather than treating the return value as a boolean (since a match at index `0` is valid). If only membership matters, you can also use `s2 in s1`.

For a **case-insensitive** search, convert both strings with `.lower()` first:

```python
s1 = "Ho Tuan Thanh"
s2 = "thanh"
a, b = s1.lower(), s2.lower()

if a.find(b) >= 0:
    print("s2 in s1")
else:
    print("s2 not in s1")
```

### Substrings and Slicing

A **substring** is a contiguous portion of a string. Python extracts substrings using slice syntax `s[start:end]`, where `start` is inclusive and `end` is **exclusive** (the resulting length is `end - start`). Omitting `start` begins at `0`, and omitting `end` extends to the end of the string:

```python
s = "Ho Tuan Thanh"
print(s[3:7])   # Tuan
print(s[3:])    # Tuan Thanh
print(s[:2])    # Ho
```

### Splitting Strings by a Delimiter

Use `.split(separator)` to break a delimited string into a list of tokens using a literal separator:

```python
s = "nstnguyen;dtphuyen;nvaminh;nqchuong"
a = s.split(";")
print(a)
# ['nstnguyen', 'dtphuyen', 'nvaminh', 'nqchuong']
```

---

## 6. Key Terminology

* **Text Units & Structure**: Character, String, String literal, Token, Line, Substring, Delimiter.
* **Indexing & Modification**: Index, Zero-based indexing, Negative index, `IndexError`, Immutable, Mutable, `TypeError`, Slicing, Concatenation, Traversal.
* **Encoding & Comparison**: Escape sequence, ASCII, Unicode code point, `ord()`, `chr()`, Lexicographic comparison, Case-sensitive, Case-insensitive.

---

## 7. Quick Reference

| Concept | Python Syntax |
| :--- | :--- |
| **String & character type** | `str` (single char is `str` of length 1) |
| **String literals** | `"Hello"` or `'A'` |
| **Read entire line** | `s = input()` |
| **Read first token** | `parts = input().split(); token = parts[0] if parts else ""` |
| **String length** | `len(s)` |
| **Concatenation** | `full = first + " " + last` |
| **Access by index** | `s[0]`, `s[-1]` (negative index from end) |
| **Modify character (immutable)** | `s = s[:5] + "@" + s[6:]` |
| **Traverse by index** | `for i in range(len(s)):` |
| **Traverse by character** | `for ch in s:` |
| **Escape sequences** | `\n` (newline), `\t` (tab), `\"` (quote), `\\` (backslash) |
| **Char to code / code to char** | `ord('A')` → `65`, `chr(65)` → `'A'` |
| **Check digit character** | `'0' <= ch <= '9'` |
| **Case-sensitive comparison** | `s1 < s2`, `s1 == s2` |
| **Case-insensitive comparison** | `s1.lower() == s2.lower()` |
| **Search substring** | `s1.find(s2)` (returns index or `-1`), `s2 in s1` |
| **Substring / slicing** | `s[start:end]`, `s[start:]`, `s[:end]` |
| **Split by delimiter** | `s.split(";")` |
