# Box office shift

[All exercises](../README.md) · [Study notes](../../01_browser_variables.md)

You run the ticket desk at a theater. Use the browser console to follow one shift.

## 1. Open the box office

1. Create `index.html` with a heading inside `<body>`.
2. In `<head>`, load an external file named `script.js` using `defer`.
3. In `script.js`, print `Box office open` with `console.log()`.

**Try it.** Open DevTools, select Console, and reload. You should see the message once per load.

**Find a loading error.** Temporarily change the filename in the HTML to `missing.js`. Reload and look for the failed request in the Network tab. Restore `script.js` and reload before continuing.

## 2. Count the seats left

The theater has 48 seats. Each booking takes one seat. **Print how many seats are free** at each stage.

1. Store the capacity in a `const` and the 12 starting bookings in a `let`.
2. Print the opening count. For example, 48 seats minus 12 bookings leaves 36 free.
3. Sell 5 more tickets. Update the bookings and print the free seats.
4. Cancel 2 bookings. Update the bookings and print the free seats again.

| Stage | Available seats |
| --- | ---: |
| Opening | 36 |
| After sales | 31 |
| After cancellations | 33 |

## 3. Check the type of each value

```javascript
const seat = "12";
const paid = false;
let receipt;
const discount = 0;
```

1. Predict what `typeof` will give for each variable.
2. Print the four types in the order shown above.
3. Change `"12"` to `12` and run the script again. Which type changed, and why?

**First run, in order**

```text
string
boolean
undefined
number
```
