# Object utilities and error handling

[Complete JavaScript guide](javascript.md)

- [16. Objects in depth](#16-objects-in-depth)
- [17. Error handling](#17-error-handling)

## 16. Objects in depth

### 16.1. Object destructuring

Destructuring assigns properties from an object to individual variables named after the keys.

```javascript
const course = { name: "JavaScript", credits: 5, year: 2026 };
const { name, credits } = course;
console.log(name);    // JavaScript
console.log(credits); // 5
```

This is equivalent to `const name = course.name; const credits = course.credits;`.

### 16.2. Spread syntax (`...`)

Spread syntax expands values from an existing array or copies properties from an existing object into a new one.

```javascript
const defaults = { theme: "light", language: "en" };
const settings = { ...defaults, theme: "dark" };
console.log(settings); // { theme: "dark", language: "en" }

const first = [1, 2, 3];
const second = [...first, 4, 5];
console.log(second); // [1, 2, 3, 4, 5]
```

In an object literal, a later property with the same key overrides an earlier one. Spread creates a shallow copy, so nested arrays and objects can still share references with the original.

### 16.3. `Object.keys()` and `Object.values()`

```javascript
const results = { html: 18, css: 21, js: 24 };
console.log(Object.keys(results));   // ["html", "css", "js"]
console.log(Object.values(results)); // [18, 21, 24]

for (const key of Object.keys(results)) {
  console.log(`${key}: ${results[key]}`);
}
```

- `Object.keys(object)` returns the object's own enumerable string keys as an array.
- `Object.values(object)` returns the corresponding values as an array.

## 17. Error handling

### 17.1. `try...catch`

Put a potentially failing operation in a `try` block. If the operation throws an exception, execution moves to `catch`, where you can report and handle the error.

```javascript
const raw = '{"name":"Alex"}';

try {
  const data = JSON.parse(raw);
  console.log(data.name);
} catch (error) {
  console.log("Invalid JSON:", error.message);
}
```

`JSON.parse()` converts valid JSON text into a JavaScript value and throws on invalid JSON. `error.message` contains the error message. Try setting `raw` to `"{invalid}"` to run the `catch` block.

### 17.2. `throw new Error()`

You can throw an error when the caller provides invalid data.

```javascript
function setQuantity(quantity) {
  if (quantity < 0) {
    throw new Error("Quantity cannot be negative");
  }
  return quantity;
}

try {
  console.log(setQuantity(-1));
} catch (error) {
  console.log(error.message); // Quantity cannot be negative
}
```

Error handling becomes especially important when working with web APIs, whose requests can fail. The course covers the Fetch API in a later lesson.
