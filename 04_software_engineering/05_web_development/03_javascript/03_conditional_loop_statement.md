# Control flow and loops

[Complete JavaScript guide](javascript.md)

- [6. Control flow](#6-control-flow)
- [7. Loops](#7-loops)

## 6. Control flow

### 6.1. `if`, `else if`, `else`

JavaScript checks the conditions in order and runs the first block whose condition is true. The `else` block runs if all preceding conditions are false.

```javascript
const score = 78;

if (score >= 90) {
  console.log("Excellent");
} else if (score >= 50) {
  console.log("Passed");
} else {
  console.log("Failed");
}
```

### 6.2. `switch`

Use `switch` to compare an expression with several fixed values. `break` exits the `switch`. When execution reaches the end of a case without a `break`, it can fall through to the next case. `default` handles values that match none of the cases.

```javascript
const command = "start";

switch (command) {
  case "start":
  case "resume":
    console.log("Running");
    break;
  case "stop":
    console.log("Stopped");
    break;
  default:
    console.log("Unknown command");
}
```

## 7. Loops

A loop runs a block of code repeatedly.

### 7.1. `for` loop

A `for` loop has an initializer, a condition, and an update. Use it when you need an index or control over the number of iterations.

```javascript
for (let i = 0; i < 4; i++) {
  console.log(i); // 0, 1, 2, 3
}
```

- `let i = 0` initializes the counter once.
- `i < 4` checks the condition before each iteration.
- `i++` increments the counter after each run of the loop body.

### 7.2. `while` loop

A `while` loop runs as long as its condition is true. Update the value that controls the condition so the loop can end.

```javascript
let remaining = 4;
while (remaining > 0) {
  console.log(remaining); // 4, 3, 2, 1
  remaining--;
}
```

### 7.3. `for...of` loop

A `for...of` loop visits each value directly, which is convenient for arrays.

```javascript
const prices = [8, 12, 15];
let total = 0;

for (const price of prices) {
  total += price;
}
console.log(total); // 35
```

| Loop | When to use it |
| --- | --- |
| `for` | You need an index or control over the number of iterations |
| `while` | You want to keep looping until a condition changes |
| `for...of` | You want to visit the values in an array |
