# Array and string methods

[Complete JavaScript guide](javascript.md)

- [14. Array methods](#14-array-methods)
- [15. String methods](#15-string-methods)

## 14. Array methods

Array methods perform common tasks without a manually managed counter. Several methods take a **callback function** and call it for each element they process.

The following examples use the same array of scores.

```javascript
const scores = [8, 16, 5, 24, 12];
```

### 14.1. `forEach()` for an action on each element

```javascript
scores.forEach(score => console.log(score));
// 8, 16, 5, 24, 12
```

- Use it to do something with each value, such as displaying data.
- `forEach()` returns `undefined`.
- It can take the place of `for...of` in many simple cases.

### 14.2. `map()` for transforming elements

```javascript
const doubled = scores.map(score => score * 2);
console.log(doubled); // [16, 32, 10, 48, 24]
```

`map()` creates an array with the callback result for each element. The result has the same length as the original. The method itself leaves the original array intact.

### 14.3. `filter()` for selecting elements

```javascript
const passed = scores.filter(score => score >= 10);
console.log(passed); // [16, 24, 12]
```

The callback tests each element. `filter()` creates an array containing the elements that pass the test.

### 14.4. `find()` for the first matching element

```javascript
console.log(scores.find(score => score >= 10)); // 16
console.log(scores.find(score => score > 100)); // undefined
```

`find()` returns the first element that passes the test. If none pass, it returns `undefined`.

### 14.5. `some()` and `every()` for testing conditions

```javascript
console.log(scores.some(score => score > 20));  // true
console.log(scores.every(score => score > 10)); // false
console.log(scores.every(score => score > 0));  // true
```

- `some()` checks whether at least one element passes the test.
- `every()` checks whether all elements pass the test.
- Both return a Boolean and stop as soon as the result is known.

### 14.6. `reduce()` for combining values into one result

```javascript
const total = scores.reduce((sum, score) => sum + score, 0);
console.log(total); // 65
```

The examples use this form of `reduce()`.

```javascript
array.reduce((accumulator, currentValue) => {
  return nextAccumulator;
}, initialValue);
```

| Step | Accumulator before | Current value | Accumulator after |
| --- | ---: | ---: | ---: |
| Initial state | — | — | 0 |
| 1 | 0 | 8 | 8 |
| 2 | 8 | 16 | 24 |
| 3 | 24 | 5 | 29 |
| 4 | 29 | 24 | 53 |
| 5 | 53 | 12 | 65 |

The accumulator holds the previous step's result. The callback returns the accumulator for the next step. `initialValue` sets its starting value, which is `0` in this sum.

You can calculate an average from filtered values.

```javascript
const valid = scores.filter(score => score >= 10);
const sum = valid.reduce((acc, score) => acc + score, 0);
const average = valid.length > 0 ? sum / valid.length : null;
console.log(average); // 52 / 3 = 17.333333333333332
```

### 14.7. Array method reference

| Method | Purpose | Return value |
| --- | --- | --- |
| `forEach(callback)` | Perform an action | `undefined` |
| `map(callback)` | Transform elements | New array |
| `filter(callback)` | Select matching elements | New array |
| `find(callback)` | Find the first match | One value or `undefined` |
| `some(callback)` | Check for at least one match | Boolean |
| `every(callback)` | Check whether all elements match | Boolean |
| `reduce(callback, initialValue)` | Accumulate values | One result |
| `includes(value)` | Check whether the array contains a value | Boolean |

```javascript
console.log(scores.includes(24)); // true
console.log(scores.includes(99)); // false
```

## 15. String methods

Lesson 07 builds on the string methods introduced in Lesson 06.

| Method | Example | Result |
| --- | --- | --- |
| `toUpperCase()` | `"JavaScript".toUpperCase()` | `"JAVASCRIPT"` |
| `toLowerCase()` | `"JavaScript".toLowerCase()` | `"javascript"` |
| `trim()` | `"  HTML  ".trim()` | `"HTML"` |
| `includes(substring)` | `"frontend".includes("front")` | `true` |
| `split(separator)` | `"html,css,js".split(",")` | `["html", "css", "js"]` |
| `replace(search, replacement)` | `"web-dev".replace("-", " ")` | `"web dev"` |

You can chain these methods to normalize a string.

```javascript
const raw = "  STUDENT@EXAMPLE.COM  ";
const email = raw.trim().toLowerCase();
console.log(email); // student@example.com
console.log(email.includes("@")); // true
```

`includes()` checks for a substring, and `split()` returns an array of parts separated by a delimiter. Both leave the original string intact. Checking for `@` shows how `includes()` works. Email validation requires additional checks.

Template literals make it easier to build readable strings, including strings that span multiple lines.

```javascript
const count = 3;
const message = `Found ${count} results.`;
```
