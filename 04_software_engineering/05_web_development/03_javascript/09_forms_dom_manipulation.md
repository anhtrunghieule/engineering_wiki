# Form inputs and DOM manipulation

[Complete JavaScript guide](javascript.md)

- [21. Reading form inputs](#21-reading-form-inputs)
- [22. Creating and removing elements](#22-creating-and-removing-elements)
- [23. DOM traversal](#23-dom-traversal)

## 21. Reading form inputs

```html
<input id="username" type="text">
<input id="quantity" type="number">
<input id="notify" type="checkbox">
<textarea id="note"></textarea>
<select id="country">
  <option value="fi">Finland</option>
  <option value="vn">Vietnam</option>
</select>
<label><input name="size" type="radio" value="s" checked> Small</label>
<label><input name="size" type="radio" value="l"> Large</label>
```

```javascript
const username = document.querySelector("#username").value;
const quantity = Number(document.querySelector("#quantity").value);
const notify = document.querySelector("#notify").checked;
const note = document.querySelector("#note").value;
const country = document.querySelector("#country").value;

const selected = document.querySelector('input[name="size"]:checked');
const size = selected ? selected.value : null;
```

| Control | How to read it | Result type |
| --- | --- | --- |
| Text input / textarea | `el.value` | String |
| Number input | `Number(el.value)` | Number after conversion |
| Checkbox | `el.checked` | Boolean |
| Radio group | `querySelector('input[name="size"]:checked')` followed by `.value` | String if a radio button is selected |
| Select | `el.value` | String containing the selected option's value |

`.value` returns a string even for a number input. For example, `"3" + "4"` produces `"34"`, while `Number("3") + Number("4")` produces `7`.

`Number("")` returns `0`, and invalid numeric text can produce `NaN`. Check for an empty string before converting if a blank field and zero have different meanings.

## 22. Creating and removing elements

Start with a container in the HTML.

```html
<ul id="topics"></ul>
```

Create an element, set its content or properties, and then append it to the container.

```javascript
const list = document.querySelector("#topics");
const item = document.createElement("li");
item.textContent = "DOM";
item.classList.add("topic");
list.appendChild(item);
```

- `document.createElement(tagName)` creates an element outside the document tree.
- Set the element's text, classes, or properties.
- `parent.appendChild(child)` adds the element as the last child of the parent.

Either of the following methods removes the element. Use one method per removal.

```javascript
item.remove(); // modern method
// list.removeChild(item); // alternative: use instead of item.remove()
```

This pattern is useful for adding list items, cards, and result rows dynamically.

## 23. DOM traversal

After selecting an element, you can navigate from it to related elements in the DOM tree.

| Property | Result |
| --- | --- |
| `el.parentElement` | Parent element or `null` |
| `el.children` | Collection of direct child elements |
| `el.nextElementSibling` | Next sibling element or `null` |
| `el.previousElementSibling` | Previous sibling element or `null` |

```javascript
const item = document.querySelector(".topic");
if (item) {
  console.log(item.parentElement);
  console.log(item.children);
  console.log(item.nextElementSibling);
  console.log(item.previousElementSibling);
}
```

For example, start at a button inside a list item and use traversal to find the item you want to update or remove.
