# Accessible UI state, feedback, and focus

[Complete JavaScript guide](javascript.md)

- [29. Dynamic accessibility](#29-dynamic-accessibility)
- [30. UI state and aria-expanded](#30-ui-state-and-aria-expanded)
- [31. Live regions](#31-live-regions)
- [32. Focus management](#32-focus-management)

## 29. Dynamic accessibility

People looking at a page may notice a visual change immediately. Screen reader and keyboard users may need an announcement or a focus update to understand what changed.

Make dynamic changes accessible in two ways.

1. Announce important changes and keep ARIA state attributes in sync with the interface.
2. Manage focus so keyboard users can continue navigating after the content changes.

Prefer semantic HTML. A native `<button>` provides focus and keyboard activation. A clickable `<div>` requires additional work to provide both.

## 30. UI state and aria-expanded

### 30.1. Synchronizing visible state and accessible state

UI state describes the current condition of an interface, such as whether a panel is open or closed. Keep the visual state and the information conveyed to assistive technology in sync.

| State / attribute | Purpose |
| --- | --- |
| `element.hidden` | Controls whether the element is hidden |
| `aria-expanded="false"` | Indicates that the associated content is collapsed |
| `aria-expanded="true"` | Indicates that the associated content is expanded |
| `aria-controls="panel-id"` | Identifies the element controlled by the button |

### 30.2. Disclosure toggle example

```html
<button id="details-toggle" type="button"
        aria-expanded="false" aria-controls="details">
  Show or hide details
</button>
<section id="details" hidden>
  <p>Course information</p>
</section>
```

```javascript
const toggle = document.querySelector("#details-toggle");
const panel = document.querySelector("#details");

toggle.addEventListener("click", () => {
  const nextExpanded = panel.hidden;
  panel.hidden = !nextExpanded;
  toggle.setAttribute("aria-expanded", String(nextExpanded));
});
```

| Current panel state | After clicking | `aria-expanded` |
| --- | --- | --- |
| Hidden | Visible | `"true"` |
| Visible | Hidden | `"false"` |

`setAttribute()` updates an HTML attribute. Update `aria-expanded` when you change the panel's visibility so the attribute reflects the current state.

## 31. Live regions

`aria-live` lets assistive technology announce changes in a region. Use it for updates such as search results, success messages, or errors that need attention.

| Setting | Behaviour | Typical use |
| --- | --- | --- |
| `aria-live="polite"` | Announces the update at a convenient time | Status, result counts, and success messages |
| `aria-live="assertive"` | Announces a high-priority update that may interrupt other announcements | Urgent errors or warnings |

`role="status"` has an implicit live-region priority of `polite`. `role="alert"` has an implicit priority of `assertive`.

```html
<p id="status" role="status" aria-live="polite"></p>
```

```javascript
const status = document.querySelector("#status");
status.textContent = "3 results found.";
```

### 31.1. Live region timing

- Include the live region in the initial HTML so it exists before you change its text.
- Update its content after the event occurs or a result becomes available.
- Creating the region and filling it in the same step may prevent the screen reader from announcing the change.
- Setting the same message again may produce no new announcement.

To repeat a message, the lesson demonstrates clearing the region and restoring the text after a short delay.

```javascript
function announce(message) {
  const status = document.querySelector("#status");
  status.textContent = "";
  setTimeout(() => {
    status.textContent = message;
  }, 100);
}

announce("Enter a valid value.");
```

The delay in this example is 100 milliseconds. Behavior varies across browsers and screen readers, so test the combinations your users rely on.

## 32. Focus management

Focus identifies the element that receives keyboard input. Keep focus visible and move it to a logical place when the interface changes.

### 32.1. Setting focus

```javascript
const field = document.querySelector("#username");
field.focus();
```

Links with `href`, buttons, and appropriate form controls can generally receive focus by default. Use `tabindex` when another element needs to receive focus for accessibility.

| Attribute | Behavior |
| --- | --- |
| `tabindex="-1"` | Allows programmatic focus and leaves the element outside the normal Tab order |
| `tabindex="0"` | Includes the element in the normal Tab order |

Use semantic elements when they already provide the focus behavior you need.

### 32.2. Focus during UI changes

| UI change | Where to put focus |
| --- | --- |
| Open a modal dialog | An appropriate element inside the dialog |
| Close a dialog | The control that opened it, when appropriate |
| Remove the focused element | The next logical element, so navigation can continue |

Keep the default focus outline or replace it with an equally visible indicator.
