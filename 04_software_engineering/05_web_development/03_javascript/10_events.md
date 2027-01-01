# Events, delegation, and keyboard input

[Complete JavaScript guide](javascript.md)

- [24. First event listener](#24-first-event-listener)
- [25. Events and event listeners](#25-events-and-event-listeners)
- [26. Event object and propagation](#26-event-object-and-propagation)
- [27. Event delegation](#27-event-delegation)
- [28. Form submission and keyboard events](#28-form-submission-and-keyboard-events)

## 24. First event listener

`addEventListener()` registers a callback, also called a handler, for an event type. JavaScript runs the handler when the event occurs.

```html
<button id="update">Update</button>
<p id="status"></p>
```

```javascript
const updateButton = document.querySelector("#update");
const status = document.querySelector("#status");

updateButton.addEventListener("click", () => {
  status.textContent = "Updated";
});
```

The handler can read a form, process data, and update the DOM. In this example, the callback runs when the button is activated.

## 25. Events and event listeners

An event represents something that happened in the browser, such as a click, an input change, a key press, a form submission, or a viewport resize. An event listener lets the page respond when it happens.

Register a handler with `addEventListener()`.

```javascript
element.addEventListener(eventType, handler);
```

This example logs a message when the user activates the Save button.

```javascript
const button = document.querySelector("#save");
button.addEventListener("click", () => {
  console.log("Save clicked");
});
```

| Event | When it occurs |
| --- | --- |
| `click` | An element is clicked or otherwise activated |
| `input` | The user changes a control's value |
| `change` | A changed value is committed, such as when a text input loses focus or a checkbox or select changes |
| `submit` | A form is submitted |
| `keydown` | A key is pressed |
| `keyup` | A key is released |
| `scroll` | The scroll position changes |
| `resize` | The window size changes |

```javascript
const input = document.querySelector("#search");
input.addEventListener("input", () => {
  console.log(input.value);
});

window.addEventListener("resize", () => {
  console.log(window.innerWidth);
});
```

Use `console.log()` inside a handler to check when it runs and what data it receives.

## 26. Event object and propagation

### 26.1. Event object

The handler receives an event object, commonly named `event` or `e`.

```javascript
const button = document.querySelector("#action");
button.addEventListener("click", event => {
  console.log(event.type);          // click
  console.log(event.target);        // Element where the event originated
  console.log(event.currentTarget); // Button with the listener
});
```

| Property / method | Meaning |
| --- | --- |
| `event.type` | Event type, such as `"click"` |
| `event.target` | Object where the event originated in typical DOM examples |
| `event.currentTarget` | Object whose listener is currently running |
| `event.preventDefault()` | Cancels the default action for a cancelable event |
| `event.stopPropagation()` | Stops the event from continuing along its propagation path |
| `event.key` | Name or value of the key in a keyboard event |

`target` and `currentTarget` can differ. If a button has a listener and the user clicks a `<span>` inside it, the span can be the target while the button is the current target.

### 26.2. Event bubbling

Many DOM events, including `click`, bubble from a child element up through its ancestors.

```text
<body>                 ← event bubbles here
  <div id="container"> ← then here
    <button>Click</button> ← click originates here
  </div>
</body>
```

Bubbling lets a listener on a parent handle events from its children. Use `stopPropagation()` sparingly because it can interfere with event delegation and other listeners.

`preventDefault()` cancels the browser's default action. `stopPropagation()` prevents the event from reaching further objects along its path.

## 27. Event delegation

With event delegation, a shared parent handles events from its children through a single listener. Because clicks bubble, that listener also receives clicks from elements added later.

```html
<ul id="items">
  <li><span>HTML</span></li>
  <li><strong>CSS</strong></li>
  <li>JavaScript</li>
</ul>
```

```javascript
const items = document.querySelector("#items");

items.addEventListener("click", event => {
  const item = event.target.closest("li");
  if (!item || !items.contains(item)) return;

  console.log(`Selected: ${item.textContent}`);
});
```

`closest(selector)` checks the current element and then walks up its ancestors. It returns the nearest matching element or `null` if it finds none.

- `event.target.matches("li")` checks the target itself. It returns `false` when the target is a `<strong>` inside the `<li>`.
- `event.target.closest("li")` finds the `<li>` even when the user clicks an element inside it.
- The guard clause ignores events that did not come from a matching item.
- The containment check keeps the handler scoped to the intended list.

Delegation is useful for lists that change dynamically, such as shopping carts, search results, and to-do lists. The shared listener covers new items as they are added.

## 28. Form submission and keyboard events

### 28.1. Handling form submission

```html
<form id="profile">
  <label for="display-name">Name</label>
  <input id="display-name" name="name" required>
  <button type="submit">Save</button>
</form>
<p id="feedback"></p>
```

```javascript
const form = document.querySelector("#profile");

form.addEventListener("submit", event => {
  event.preventDefault();
  const name = document.querySelector("#display-name").value.trim();
  document.querySelector("#feedback").textContent = `Saved: ${name}`;
});
```

Calling `event.preventDefault()` cancels the form's default submission so your JavaScript can process the data without the browser's usual navigation or reload.

Listen for `submit` on the form to handle submissions from both the button and the keyboard. For example, the same handler can run when Enter submits a valid form.

### 28.2. Keyboard events

`event.key` identifies the key, such as `"Enter"`, `"Escape"`, or `"ArrowDown"`.

```javascript
document.addEventListener("keydown", event => {
  if (event.key === "Escape") {
    console.log("Dismiss requested");
  }
});
```

Keyboard handlers can support interactions such as closing a popup with Escape. Prefer native HTML elements when they already provide the semantics and keyboard behavior the component needs.
