# Functions and scope

[Complete JavaScript guide](javascript.md)

- [8. Functions](#8-functions)
- [9. Scope](#9-scope)

## 8. Functions

A function is a reusable block of logic. Define it once and call it as often as needed with different inputs.

### 8.1. Function declaration

```javascript
function calculateTotal(price, quantity) {
  return price * quantity;
}

const cost = calculateTotal(15, 3);
console.log(cost); // 45
```

| Part | Meaning |
| --- | --- |
| `calculateTotal` | Function name |
| `price`, `quantity` | Parameters that name the inputs |
| `{ ... }` | Function body |
| `return` | Ends the call and sends a value back to the caller |
| `15`, `3` | Arguments passed to the function when it is called |

A function returns `undefined` if it reaches the end without returning a value. Use `console.log()` to display a value and `return` to pass one back to the caller.

### 8.2. Function expression

You can also assign a function expression to a variable.

```javascript
const double = function (n) {
  return n * 2;
};

console.log(double(6)); // 12
```

### 8.3. Arrow functions

Arrow functions offer a concise syntax for calculations and callbacks like the ones in this lesson.

```javascript
const multiply = (a, b) => {
  return a * b;
};

const cube = n => n * n * n;
console.log(multiply(3, 4)); // 12
console.log(cube(3));        // 27
```

- If the body is a single expression, you can omit `{}` and `return` for an implicit return.
- With a block body enclosed in `{}`, write `return` when the function should return a result.
- You can omit parentheses for a single simple parameter. Use parentheses for zero or multiple parameters.

### 8.4. Default parameters

A default parameter supplies a value when the caller omits the argument or passes `undefined`.

```javascript
function welcome(name = "Visitor") {
  return `Welcome, ${name}!`;
}

console.log(welcome("Aline")); // Welcome, Aline!
console.log(welcome());        // Welcome, Visitor!
```

## 9. Scope

Scope determines where you can access a variable.

| Scope | Behavior |
| --- | --- |
| Global / outer scope | Code in a nested scope can access declarations from enclosing scopes |
| Function scope | A variable declared inside a function is accessible only within that function and its nested scopes |
| Block scope | `let` and `const` are accessible within the declaring block `{}` and scopes nested inside it |

```javascript
const siteName = "Study Portal";

function showMessage() {
  const message = "Welcome";
  if (true) {
    const punctuation = "!";
    console.log(`${message} to ${siteName}${punctuation}`);
  }
  // console.log(punctuation); // ReferenceError
}

showMessage();
// console.log(message); // ReferenceError
```

Declare variables in the smallest scope that needs them. Local variables keep functions independent and prevent naming conflicts.
