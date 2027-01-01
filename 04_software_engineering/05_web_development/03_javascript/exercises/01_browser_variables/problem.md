# Box office shift

[All exercises](../README.md) · [Study notes](../../01_browser_variables.md)

## 1. Load the shift log

Create `index.html` with a heading and load an external `script.js` from the document head using `defer`. Log `Box office open` in the script. Reload the page with DevTools open.

**Check** that the message appears once per load. Temporarily change the script filename in the HTML and identify the failed request in DevTools. Restore the correct filename before continuing.

## 2. Track available seats

The theater has 48 seats. Start with 12 bookings, sell 5 tickets, then cancel 2. Use `const` for capacity and `let` for bookings. Log the remaining seats after each change.

| Stage | Available seats |
| --- | ---: |
| Opening | 36 |
| After sales | 31 |
| After cancellations | 33 |

## 3. Inspect the booking

Predict the result of `typeof` for each variable, then check in the console.

```javascript
const seat = "12";
const paid = false;
let receipt;
const discount = 0;
```

**Check** that you get `string`, `boolean`, `undefined`, and `number` in order. Change the seat to the number `12` and explain which result changes.
