# Strings and operators

[Complete JavaScript guide](javascript.md)

- [4. Strings](#4-strings)
- [5. Operators](#5-operators)

## 4. Strings

### 4.1. String creation, length and indexing

A string is a sequence of characters. You can use single or double quotes. Pick one style and use it consistently.

```javascript
const language = "JavaScript";
console.log(language.length); // 10
console.log(language[0]);     // "J"
console.log(language[4]);     // "S"
```

JavaScript indexes strings starting at `0`. The last index is `length - 1`.

### 4.2. Basic string methods

| Method | Purpose | Example → Result |
| --- | --- | --- |
| `trim()` | Remove leading and trailing whitespace | `"  web  ".trim()` → `"web"` |
| `toUpperCase()` | Convert to uppercase | `"web".toUpperCase()` → `"WEB"` |
| `toLowerCase()` | Convert to lowercase | `"WEB".toLowerCase()` → `"web"` |
| `replace(search, replacement)` | Replace the first match when `search` is a string | `"red car".replace("red", "blue")` → `"blue car"` |
| `slice(start, end)` | Extract a substring from `start` up to but excluding `end` | `"Tampere".slice(0, 3)` → `"Tam"` |

Strings are immutable. These methods return a new string and leave the original intact.

```javascript
const city = "tampere";
const upper = city.toUpperCase();
console.log(city);  // tampere
console.log(upper); // TAMPERE
```

### 4.3. Concatenation

Use the `+` operator to join strings.

```javascript
const first = "Ada";
const last = "Lovelace";
const fullName = first + " " + last;
console.log(fullName); // Ada Lovelace
```

### 4.4. Template literals

A template literal uses backticks and `${expression}` to insert a value. The course favors template literals because they are easy to read and avoid many concatenation errors.

```javascript
const product = "Keyboard";
const quantity = 2;
const price = 35;
const message = `${quantity} × ${product}: €${quantity * price}`;
console.log(message); // 2 × Keyboard: €70
```

Template literals can span several lines.

```javascript
const report = `Report
Status: Ready
Items: 2`;
```

## 5. Operators

### 5.1. Arithmetic operators

| Operator | Name | Example | Result |
| --- | --- | --- | --- |
| `+` | Addition | `9 + 4` | `13` |
| `-` | Subtraction | `9 - 4` | `5` |
| `*` | Multiplication | `9 * 4` | `36` |
| `/` | Division | `9 / 4` | `2.25` |
| `%` | Remainder | `9 % 4` | `1` |

The remainder operator `%` is useful for checking whether a number is even or odd, or for acting after every N items.

```javascript
console.log(12 % 2 === 0); // true
```

### 5.2. Assignment and comparison

| Operator | Name | Example | Result / effect |
| --- | --- | --- | --- |
| `=` | Assignment | `score = 8` | Assigns the value `8` |
| `==` | Loose equality | `8 == "8"` | `true` (type coercion) |
| `===` | Strict equality | `8 === "8"` | `false` |
| `!==` | Strict inequality | `8 !== "8"` | `true` |
| `>` | Greater than | `8 > 3` | `true` |
| `<` | Less than | `8 < 3` | `false` |
| `>=` | Greater than or equal | `8 >= 8` | `true` |
| `<=` | Less than or equal | `3 <= 8` | `true` |

Prefer `===` and `!==` to avoid unexpected type coercion. Use `if (x === 5)` to test equality. Writing `if (x = 5)` assigns `5` to `x` and uses the assigned value as the condition.

These updates are common in loops and running totals.

```javascript
let count = 0;
count++;    // count = 1
count += 4; // count = 5
count--;    // count = 4
```

### 5.3. Logical operators

| Operator | Name | Behavior for Boolean operands |
| --- | --- | --- |
| `&&` | AND | True when both operands are true |
| `\|\|` | OR | True when at least one operand is true |
| `!` | NOT | Inverts the Boolean value |

```javascript
const loggedIn = true;
const isAdmin = false;
console.log(loggedIn && isAdmin); // false
console.log(loggedIn || isAdmin); // true
console.log(!isAdmin);            // true
```

### 5.4. Ternary operator

The expression `condition ? valueIfTrue : valueIfFalse` selects one of two values based on the condition. It is useful for short, simple choices.

```javascript
const score = 72;
const status = score >= 50 ? "Pass" : "Fail";
console.log(status); // Pass
```
