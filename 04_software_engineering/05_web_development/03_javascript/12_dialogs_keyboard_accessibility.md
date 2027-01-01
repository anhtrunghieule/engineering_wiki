# Dialogs and keyboard accessibility

[Complete JavaScript guide](javascript.md)

- [33. Accessible modal dialogs](#33-accessible-modal-dialogs)
- [34. Keyboard accessibility checklist](#34-keyboard-accessibility-checklist)

## 33. Accessible modal dialogs

### 33.1. Modal requirements

A modal dialog keeps interaction inside the dialog while it is open. If you build one from a `<div>`, provide the following behavior.

- Remember which element had focus before opening the dialog.
- Move focus into the dialog, keep keyboard focus inside it, and make the background inert.
- Let users close the dialog with Escape.
- Restore focus when the dialog closes.
- Give the dialog a semantic role and an accessible name.

The native HTML `<dialog>` element handles much of this behavior.

### 33.2. Native `<dialog>` and `showModal()`

```html
<button id="open-dialog" type="button">Change settings</button>

<dialog id="settings-dialog" aria-labelledby="dialog-title">
  <h2 id="dialog-title">Apply settings?</h2>
  <p>The new settings will replace the previous ones.</p>
  <form method="dialog">
    <button value="apply">Apply</button>
    <button value="cancel" autofocus>Cancel</button>
  </form>
</dialog>
```

```javascript
const openButton = document.querySelector("#open-dialog");
const dialog = document.querySelector("#settings-dialog");

openButton.addEventListener("click", () => {
  dialog.showModal();
});

dialog.addEventListener("close", () => {
  console.log("Dialog closed:", dialog.returnValue);
});
```

| Feature | Behavior in a native modal dialog |
| --- | --- |
| `showModal()` | Opens the dialog in modal mode |
| Focus | The browser moves focus into the dialog, taking `autofocus` into account |
| Inert background | The user cannot interact with content outside the dialog while it is open |
| Escape | Requests to close the modal by default |
| Focus restoration | The browser can restore focus to the previously focused element when the dialog closes |
| Accessible name | `aria-labelledby` points to the ID of the heading that names the dialog |
| Backdrop | Style the overlay using `::backdrop` |

```css
dialog::backdrop {
  background: rgb(0 0 0 / 0.45);
}
```

### 33.3. Closing a dialog

- A `<form method="dialog">` closes the dialog on submission. The submit button's `value` becomes `dialog.returnValue`.
- `dialog.close()` closes the dialog from JavaScript and can set a return value.
- The `close` event lets you run code after the dialog closes.
- `autofocus` chooses the initial focus target. For a confirmation with serious consequences, consider placing focus on the safer option, such as Cancel.

`dialog.returnValue` reflects the value explicitly set for the dialog. Pressing Escape can leave a different value from clicking Cancel.

### 33.4. Modal vs non-modal

| Method / state | Modal? | Background inert? | Default backdrop? |
| --- | --- | --- | --- |
| `dialog.showModal()` | Yes | Yes | Yes |
| `dialog.show()` | No | No | No |
| `<dialog open>` | No | No | No |

Use `showModal()` when the dialog needs modal behavior.

## 34. Keyboard accessibility checklist

When building an interactive component, check the following.

- You can reach every required control with `Tab` and move back with `Shift+Tab`.
- The focus indicator is always visible.
- `Enter` or `Space` activates controls as appropriate for the type of control.
- `Escape` closes menus or dialogs where that behavior is expected.
- `ArrowUp` and `ArrowDown` work in menus or lists that use arrow-key navigation.
- Focus moves to a logical place after a component opens, closes, or is removed.
- The visual expanded or collapsed state matches the ARIA attributes.
- A screen reader can announce important feedback added dynamically.

Tools such as WAVE and Lighthouse can catch some issues automatically. Also test with a keyboard and a screen reader, such as VoiceOver on macOS or NVDA on Windows.
