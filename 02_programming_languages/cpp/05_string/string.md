# Strings & Character Processing in C++

This document summarizes all C++-related concepts, syntax rules, standard library operations, common pitfalls, and illustrative code examples.

---

## 1. Characters and Creating Strings

A **character** represents a single text symbol (letter, digit, punctuation mark, or control character). A **string** is an ordered sequence of text units used to represent names, messages, addresses, and titles.

* **Character type**: `char` (uses single quotes `'A'`, `'0'`).
* **String type**: `std::string` from `<string>` (uses double quotes `"Hello"`).

### Complete C++ Program Example
```cpp
#include <iostream>
#include <string>
using namespace std;

int main() {
    char c;
    cin >> c; // reads one non-whitespace char
    cout << c << endl;

    c = '0'; // character, not the integer 0
    cout << c << endl;

    string name = "Thanh";
    cout << name << endl;

    return 0;
}
```
> **Note**: Single quotes (`'0'`) create character literals in C++, whereas double quotes (`"Thanh"`) create string literals. `char` is a narrow character code unit.

---

## 2. Reading Strings from Input

There is an important difference between reading **one token** and reading an **entire line**:
* **One token (`cin >> name`)**: Skips leading whitespace and stops at the next whitespace.
* **Entire line (`getline(cin, fullName)`)**: Keeps spaces inside the line and consumes the line ending.

### Example (Input: `Ho Tuan Thanh`)
```cpp
// Reading a single token
string name;
cin >> name;
cout << name << endl; // Ho

// In a separate run — reading an entire line
string fullName;
getline(cin, fullName);
cout << fullName << endl; // Ho Tuan Thanh
```

### Common Pitfall: Mixing Token/Number Input with `getline`
Immediately after reading a number or token with `cin >> n`, an unread newline (`'\n'`) remains in the input buffer. Calling `getline(cin, s)` right after will read that leftover newline and return an empty string.

**Robust fix** (using `<limits>` to discard the rest of the current line):
```cpp
#include <iostream>
#include <limits>
#include <string>
using namespace std;

int main() {
    int n;
    string s;
    cin >> n;
    cin.ignore(numeric_limits<streamsize>::max(), '\n');
    getline(cin, s);
    cout << "n: " << n << endl;
    cout << "s: " << s << endl;
    return 0;
}
```
*(The lecture also notes `cin.ignore()` to discard a single character, or calling `getline` twice.)*

---

## 3. Length, Assignment, and Concatenation

### Length
Returns the number of stored `char` units in the string.
```cpp
string name = "Thanh";
cout << name.length() << endl; // 5
cout << name.size() << endl;   // 5 (equivalent)
```

### Assignment and Concatenation
Assignment copies an existing string value into another variable. Concatenation joins strings in left-to-right order using `+` (insert `" "` explicitly if you want spaces).
```cpp
string name1 = "Thanh";
string name2;
name2 = name1;

string first = "Thanh", last = "Ho";
string full = first + " " + last; // Thanh Ho
```

---

## 4. Accessing & Modifying Characters by Index

Indexes start at `0`. For a string of length `n`, valid indexes are `0` to `n - 1`. Spaces also occupy index positions.

For example, `"Ho Tuan Thanh"` has 13 characters (indexes `0` to `12`):
* `0`: `'H'`, `1`: `'o'`, `2`: `' '`, `3`: `'T'`, ..., `8`: `'T'`, ..., `12`: `'h'`.

### Accessing Characters
```cpp
string s = "Ho Tuan Thanh";
cout << s[0] << endl;    // H
cout << s[8] << endl;    // T
cout << s[12] << endl;   // h
// s[-1] and s[14] are invalid here: do not access them (undefined behavior).
cout << s.at(8) << endl; // T; at() checks bounds
```
> **Note**: Accessing `s[i]` outside the valid range causes **undefined behavior** in C++. Use `s.at(i)` or explicit bounds checks when safety is needed.

### Mutability: Modifying Characters in Place
Unlike Java and Python, `std::string` in C++ is **mutable**, meaning you can modify individual characters directly in place:
```cpp
string s = "Ho Tuan Thanh";
s[5] = '@';
cout << s << endl; // Ho Tu@n Thanh
```

---

## 5. Traversing Strings and Escape Sequences

### Traversal
Use an **index loop** when the position `i` matters (e.g., checking the previous character `s[i - 1]`). Use a **range-based character loop** when you only need the character values.
```cpp
string s = "Ho Tuan Thanh";

// Index-based traversal
for (size_t i = 0; i < s.length(); ++i)
    cout << s[i] << " ";

// Character-based traversal
for (char ch : s)
    cout << ch << " ";
```

### Escape Sequences
| Escape | Meaning | Example |
| :--- | :--- | :--- |
| `\n` | New line | `"kiet\nhan"` → two lines |
| `\t` | Horizontal tab | `"kiet\thanh"` → tab-separated |
| `\"` | Literal double quote | `"He said: \"Hi\""` |
| `\\` | Literal backslash | `"kiet\\thanh\\khuyen"` |

---

## 6. ASCII Encoding & Character Codes

ASCII maps integers `0`–`127` to text and control characters.

### Key ASCII Ranges
* **Digits `'0'` – `'9'`**: `48` – `57`
* **Uppercase `'A'` – `'Z'`**: `65` – `90`
* **Lowercase `'a'` – `'z'`**: `97` – `122`
* **Case offset**: For corresponding English letters, `lowercase code = uppercase code + 32`.

### Character-Integer Conversion
```cpp
cout << int('A') << " " << int('a') << " "
     << int('B') << " " << int('5') << endl; // 65 97 66 53

cout << char(65) << " " << char(66) << " "
     << char(49) << " " << char(53) << endl; // A B 1 5
```

### Example: Construct a Digits-Only String
Scan every character and append it to `ans` only if it lies between `'0'` and `'9'`.
```cpp
string s = "Gr3en22", ans;
for (char ch : s)
    if (ch >= '0' && ch <= '9') ans += ch;
// ans is "322"
```

---

## 7. Comparing Strings (Case-Sensitive & Case-Insensitive)

Lexicographic comparison checks text from left to right until the first differing character, or until a shorter prefix ends. In ASCII, uppercase letters precede lowercase letters.

### Case-Sensitive Comparison
```cpp
string a = "Big-O Coding", b = "Google";
cout << a.compare(b) << endl; // negative
cout << (a < b) << endl;      // 1 (true)

string x = "thanh", y = "Thanh";
cout << x.compare(y) << endl; // positive
cout << (x < y) << endl;      // 0 (false)
```
> **Note**: For `s1.compare(s2)`, rely on whether the result is **negative, zero, or positive**, not on exact numeric values.

### Case-Insensitive Comparison
Define a `lower` helper function before `main` (include `<cctype>`). Cast to `unsigned char` when calling `std::tolower` to avoid invalid negative inputs.
```cpp
#include <cctype>
#include <string>
using namespace std;

string lower(string s) {
    for (char& ch : s) {
        ch = static_cast<char>(
            std::tolower(static_cast<unsigned char>(ch)));
    }
    return s;
}
// lower("thanh").compare(lower("Thanh")) == 0
```

---

## 8. Searching for a Substring

Use `s1.find(s2, startIndex)` to search for `s2` inside `s1`. It returns the first matching index, or `string::npos` if not found.

### Case-Insensitive Search Example
```cpp
string s1 = "Ho Tuan Thanh", s2 = "thanh";
string a = lower(s1), b = lower(s2);
size_t pos = a.find(b);
if (pos != string::npos)
    cout << "s2 in s1" << endl;
else
    cout << "s2 not in s1" << endl;
```
> **Important**: Always check `pos != string::npos`. Do **not** treat `pos` directly as a boolean, because a valid match at index `0` evaluates to `false` in boolean context.

---

## 9. Substrings and Splitting by Delimiter

### Substrings (`substr`)
In C++, `s.substr(start, length)` takes a **start index** and a **length** (not an exclusive end index). Omitting the second argument extracts through the end of the string.
```cpp
string s = "Ho Tuan Thanh";
cout << s.substr(3, 4) << endl; // Tuan
cout << s.substr(3, 5) << endl; // Tuan followed by a space
cout << s.substr(3) << endl;    // Tuan Thanh
```
*(If you have an exclusive-end range `[start, end)`, compute `length = end - start`.)*

### Splitting a String by Delimiter
Split a delimited string (e.g., separated by `";"`) using a manual `find` and `substr` loop:
```cpp
string s = "nstnguyen;dtphuyen;nvaminh;nqchuong";
string separator = ";";
size_t start = 0;

while (true) {
    size_t end = s.find(separator, start);
    if (end == string::npos) {
        cout << s.substr(start) << endl;
        break;
    }
    cout << s.substr(start, end - start) << endl;
    start = end + separator.size();
}
```
Output:
```text
nstnguyen
dtphuyen
nvaminh
nqchuong
```

---

## 10. Quick Reference Summary

| Syntax | Purpose |
| :--- | :--- |
| `#include <string>` / `string s = "abc";` | Create a string. |
| `cin >> s;` / `getline(cin, s);` | Read one word / a whole line. |
| `cin.ignore(numeric_limits<streamsize>::max(), '\n');` | Discard the leftover newline before `getline`. |
| `s.length()` / `s.size()` | Number of characters. |
| `s1 + s2` / `s += "x";` | Concatenate / append. |
| `s[i]` / `s[i] = 'A';` | Access / modify a character (strings are mutable). |
| `'\n'` `'\t'` `'\\'` `'\"'` | Escape sequences. |
| `(int)c` / `c - '0'` / `(char)(x + '0')` | Character code / digit value / digit character. |
| `s1 == s2` / `s1 < s2` | Case-sensitive comparison. |
| `tolower(static_cast<unsigned char>(c))` | Lowercase a character for case-insensitive work (`<cctype>`). |
| `s.find(t, start)` / `string::npos` | Find a substring / "not found" value. |
| `s.substr(start, length)` | Extract a substring by start index and length. |
