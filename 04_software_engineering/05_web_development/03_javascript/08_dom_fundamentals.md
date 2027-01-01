# DOM fundamentals

[Complete JavaScript guide](javascript.md)

- [13. First introduction to the DOM](#13-first-introduction-to-the-dom)
- [18. Document Object Model](#18-document-object-model)
- [19. Selecting DOM elements](#19-selecting-dom-elements)
- [20. Reading and updating DOM elements](#20-reading-and-updating-dom-elements)

## 13. First introduction to the DOM

JavaScript can display a calculation result on the page in two steps.

1. Select the HTML element with `document.querySelector()`.
2. Update its text with `textContent`.

```html
<p>Total: <span id="total">0</span></p>
<script src="script.js"></script>
```

```javascript
// script.js
const total = 16 + 24;
const output = document.querySelector("#total");
output.textContent = total;
```

`#total` is a CSS ID selector. The example changes the text inside the `<span>` to `40`. Make sure the element already exists when JavaScript looks for it by placing the script at the end of `<body>` or loading it with `defer`.

## 18. Document Object Model

The DOM (Document Object Model) represents an HTML document as a tree of nodes in browser memory.

Here is a sample HTML document.

```html
<html>
  <head><title>Study</title></head>
  <body>
    <h1>Courses</h1>
    <p>JavaScript</p>
  </body>
</html>
```

This simplified DOM tree shows the main nodes.

```text
document
└── html
    ├── head
    │   └── title
    │       └── #text: Study
    └── body
        ├── h1
        │   └── #text: Courses
        └── p
            └── #text: JavaScript
```

- Element nodes represent HTML elements. The DOM can also contain text nodes and other node types.
- In browser JavaScript, the `document` object provides access to the page's document.
- The DOM is a **browser API** that JavaScript can use to work with a page.
- Changing the DOM can update the current page without editing the source HTML file or reloading the page.

## 19. Selecting DOM elements

### 19.1. Modern selectors

`querySelector()` returns the first element matching a CSS selector, or `null` when it finds no match.

```javascript
const heading = document.querySelector("h1");
const message = document.querySelector("#message");
const firstCard = document.querySelector(".card");
```

`querySelectorAll()` returns a static NodeList of all matching elements. The list is empty when there are no matches.

```javascript
const cards = document.querySelectorAll(".card");
cards.forEach(card => console.log(card.textContent));
```

A selector is a CSS string. `"h1"` selects by tag, `"#id"` by ID, and `".class"` by class. You can combine them using CSS selector syntax.

### 19.2. Other selection methods

```javascript
document.getElementById("message");       // Pass the ID without #
document.getElementsByClassName("card"); // live HTMLCollection
```

| Method | Result |
| --- | --- |
| `querySelector(selector)` | First matching element or `null` |
| `querySelectorAll(selector)` | Static NodeList of all matches |
| `getElementById(id)` | Element with the specified ID or `null` |
| `getElementsByClassName(className)` | Live HTMLCollection |

The course favors `querySelector()` and `querySelectorAll()` because both accept CSS selectors. Check for a missing element before accessing its properties.

## 20. Reading and updating DOM elements

This example assumes the page contains `<p id="message" class="hidden"></p>`.

### 20.1. `textContent` vs `innerHTML`

```javascript
const message = document.querySelector("#message");
message.textContent = "Data loaded";
console.log(message.textContent);

message.innerHTML = "<strong>Data loaded</strong>";
```

| Property | Purpose |
| --- | --- |
| `textContent` | Reads or replaces plain text |
| `innerHTML` | Reads or replaces the element's HTML content. The browser parses the assigned markup |

Use `textContent` for plain text, especially user input. Assigning untrusted data to `innerHTML` can introduce cross-site scripting (XSS), including through embedded event handlers. Use `innerHTML` only with trusted HTML.

### 20.2. `classList`

```javascript
message.classList.add("active");
message.classList.remove("hidden");
message.classList.toggle("highlighted");
```

| Method | Behavior |
| --- | --- |
| `add(className)` | Adds a class |
| `remove(className)` | Removes a class |
| `toggle(className)` | Adds the class if it is absent or removes it if it is present |

Use CSS classes to represent UI state and apply styles defined in CSS.

### 20.3. Inline style

```javascript
message.style.color = "teal";
message.style.backgroundColor = "white";
```

`element.style` changes inline styles. Multiword CSS properties typically use camelCase in JavaScript, as in `backgroundColor`.

### 20.4. `dataset`

`dataset` gives you access to custom HTML data attributes (`data-*`).

```html
<button id="edit" data-item-id="12">Edit</button>
```

```javascript
const edit = document.querySelector("#edit");
console.log(edit.dataset.itemId); // "12"
edit.dataset.itemId = "15";     // updates data-item-id
```

Data attributes store metadata on an element. Their values are read as strings.
