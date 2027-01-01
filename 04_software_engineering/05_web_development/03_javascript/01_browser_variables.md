# Browser JavaScript, the console, and variables

[Complete JavaScript guide](javascript.md)

- [1. JavaScript in the browser](#1-javascript-in-the-browser)
- [2. Console](#2-console)
- [3. Variables and data types](#3-variables-and-data-types)

## 1. JavaScript in the browser

### 1.1. What is JavaScript?

JavaScript is a high-level language that supports several programming paradigms. Web browsers have a JavaScript engine that runs the code in these lessons directly on a web page.

| Technology | Main responsibility |
| --- | --- |
| HTML | Page structure and content |
| CSS | Presentation and layout |
| JavaScript | Behavior, logic, interaction, and page updates |

JavaScript lets a page process data, make decisions, respond to user actions, and update content without reloading the entire page.

### 1.2. Connecting JavaScript to HTML

There are three common ways to include JavaScript in a web page.

**Inline JavaScript** puts code directly in an HTML attribute.

```html
<button onclick="console.log('Clicked')">Run</button>
```

**Internal JavaScript** puts code inside a `<script>` element.

```html
<script>
  console.log("Internal JavaScript");
</script>
```

**External JavaScript** uses a separate `.js` file.

```html
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>JavaScript example</title>
</head>
<body>
  <h1>My website</h1>
  <script src="script.js"></script>
</body>
</html>
```

```javascript
// script.js
console.log("External JavaScript loaded");
```

The course recommends external scripts because separating HTML structure from JavaScript behavior makes both easier to maintain and reuse. Inline handlers make HTML harder to manage as a page grows. Internal scripts work well for small experiments.

### 1.3. Script loading

By default, the browser runs a classic script as it encounters it. Placing the script at the end of `<body>` ensures that the preceding elements are available when the script selects them.

You can also add `defer` to an external script in `<head>`.

```html
<head>
  <script src="script.js" defer></script>
</head>
```

With `defer`, the browser downloads the script while parsing the HTML and runs it after parsing finishes.

## 2. Console

The browser's DevTools Console lets you run JavaScript directly and inspect values while debugging. Use `console.log()` to check expressions, variables, or calculation results.

```javascript
console.log("Ready");        // Ready
console.log(6 * 7);          // 42
console.log("Total:", 42);   // Total: 42
```

Open the Console tab in DevTools, enter an expression, and press Enter. The Console can access the current page's `document`.

## 3. Variables and data types

### 3.1. Variable declarations

A variable is a name bound to a value. Modern JavaScript uses `const` and `let` to declare variables.

```javascript
const course = "Web Development";
let points = 0;
points = 12;
console.log(points); // 12
```

| Keyword | Reassignment | When to use it |
| --- | --- | --- |
| `const` | No | The default choice when the variable keeps the same binding |
| `let` | Yes | Counters, running totals, and changing state |
| `var` | Yes | Older syntax you may encounter in existing code |

`const` fixes the binding. If it refers to an array or object, you can still change its elements or properties.

```javascript
const topics = ["HTML", "CSS"];
topics.push("JavaScript"); // valid
// topics = [];           // Throws a TypeError if executed
```

### 3.2. Data types

JavaScript variable declarations omit type annotations. The course introduces five primitive types.

| Type | Meaning | Example |
| --- | --- | --- |
| `string` | Text | `"Tampere"`, `'Hello'` |
| `number` | Numeric values, including integers and decimals | `24`, `3.14`, `-8` |
| `boolean` | A logical value | `true`, `false` |
| `null` | An intentionally absent value | `null` |
| `undefined` | A value that has yet to be provided | `undefined` |

```javascript
const title = "Portfolio"; // string
const year = 2026;         // number
const published = false;    // boolean
let selectedItem = null;    // intentionally empty
let result;                 // undefined
```

JavaScript also has objects. Arrays are a kind of object.

### 3.3. `typeof`

`typeof` returns a string describing the type of a value.

```javascript
console.log(typeof 24);       // "number"
console.log(typeof "HTML");   // "string"
console.log(typeof false);    // "boolean"
console.log(typeof result);   // "undefined" (using result from the example above)
```
