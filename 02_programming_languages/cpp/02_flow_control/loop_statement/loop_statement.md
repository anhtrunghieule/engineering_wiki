# Loop Statements in C++

This document summarizes all C++-related concepts, syntax rules, common loop techniques, and illustrative code examples.

---

## 1. Overview of Loop Statements in C++

C++ provides **3 loop statements**:
1. `for`
2. `while`
3. `do ... while`

---

## 2. The `for` Loop

Used when **`begin`**, **`end`**, and **`step`** are clearly defined.

### Syntax
```cpp
for(i = begin; i < end; i += step){
    // Process;
}
```
* **Syntax rules**:
  * Uses curly braces `{ }`.
  * **No semicolon `;`** at the end of the `for(...)` line.
  * Indenting the loop body by one tab is not syntactically required (though good practice).

### Example: Sum from `1` to `n`
```cpp
#include<iostream>
using namespace std;
int main(){
    int n;
    cin >> n;
    long ans = 0;
    for(int i = 1; i < n+1; i++){
        ans += i;
    }
    cout << ans;
    return 0;
}
```

---

## 3. The `while` Loop

Used when the **`step` is not clearly determined** in advance.

### Syntax
```cpp
while(Condition){
    // Process;
}
```
* **Syntax rules**:
  * Uses curly braces `{ }`.
  * **No semicolon `;`** at the end of the `while(...)` line.
  * Indenting the loop body is not syntactically required.

### Example: Extracting Digits of `n`
```cpp
while(n > 0){
    digit = n % 10;
    cout << digit << " ";
    n = n / 10;
}
```

---

## 4. The `do ... while` Loop

Used when you need to **execute the body first, then check the condition afterward** (guaranteed to run at least once).

### Syntax
```cpp
do{
    // Process;
}while(Condition);
```
* **Syntax rules**:
  * Uses curly braces `{ }`.
  * Indenting the loop body is not syntactically required.
  * **Must have a semicolon `;`** at the end of `while(Condition);`.
  * `}while(Condition);` is commonly written on the same line.

### Example: Reading a Positive Integer `n`
```cpp
// Read positive integer n
int n;
do{
    cin >> n;
}while(n <= 0);
```

---

## 5. `break` vs. `continue`

### `break` Statement
Immediately **terminates the current loop**.

```cpp
for(int i = 1; i < 10; i++){
    if(i % 2 == 0){
        break;
    }
    cout << i << " ";
}
// Output: 1
```

### `continue` Statement
**Skips the rest of the current iteration** and proceeds to the next iteration.

```cpp
for(int i = 1; i < 10; i++){
    if(i % 2 == 0){
        continue;
    }
    cout << i << " ";
}
// Output: 1 3 5 7 9
```

---

## 6. Common Loop Processing Techniques

### 6.1. Reading a Sequence with Known Length `n`
```cpp
int n, x;
cin >> n;
for(int i = 0; i < n; i++){
    cin >> x;
}
```

### 6.2. Reading a Sequence Until `0` Appears
Uses an infinite loop (`while(1 < 2)`) combined with `break` when the stopping value `0` is read.
```cpp
int x;
while(1 < 2){
    cin >> x;
    if(x == 0){
        break;
    }
    // Do sth if x != 0
}
```

### 6.3. Sentinel Technique (Finding Maximum)
Initialize a sentinel value (e.g., `max = 0` for positive numbers) and update it whenever a larger value is found.
```cpp
int n, x;
int max = 0;
cin >> n;
for(int i = 0; i < n; i++){
    cin >> x;
    if(x > max){
        max = x;
    }
}
cout << max;
```

### 6.4. Flag Technique (Checking a Universal Condition)
Assume the condition holds (`bool flag = true;`), then look for a counterexample inside the loop to flip `flag = false;` and `break`.

**Example**: Check if all `n` numbers in the sequence are divisible by 3:
```cpp
int n, x;
bool flag = true;
cin >> n;
for(int i = 0; i < n; i++){
    cin >> x;
    if(x % 3 != 0){
        flag = false;
        break;
    }
}
if(flag == true){
    cout << "YES";
}
else{
    cout << "NO";
}
```

*(Other standard loop patterns covered in Lecture 03 include **Accumulating a Sum** with `ans = 0; ans += x;`, **Counting** with `count = 0; count += 1;`, and **Existential Flag** starting with `flag = false;` and setting `flag = true;` when a matching element is found.)*

---

## 7. C++ Notes & Common Pitfalls

### 7.1. Omitting Components in a `for` Loop
Any of the three parts (`begin`, `end`, `step`) can be omitted, **as long as both semicolons `;` are kept**:

```cpp
// Omitting begin
int i = 5;
for(;i < 11; i++){
    cout << i << " ";
}

// Omitting end (requires break inside)
for(int i = 5;; i++){
    if(i >= 11)
        break;
    cout << i << " ";
}

// Omitting step (updated inside loop body)
for(int i = 5;i < 11;){
    cout << i << " ";
    i++;
}
```

### 7.2. Multiple `begin` and `step` Expressions in `for`
C++ allows multiple initializations and multiple step updates separated by commas `,`:

```cpp
for(int i = 1, j = 0; i < 11; i++, j+= 2){
    cout << i * j << " ";
}
// Output: 0 4 12 24 40 60 84 112 144 180
```

### 7.3. Beware of Infinite Loops
Common mistakes that cause infinite loops in C++:
1. **Step moves in the wrong direction** (e.g., `i--` while checking `i < 11`).
2. **Forgetting to update the loop variable** inside a `while` loop.
3. **Placing a stray semicolon `;`** after `while(i < 11);`, turning the loop into an empty body that never increments `i`.

```cpp
// 1. Wrong step direction
for(int i = 0; i < 11; i--){
    cout << i << " ";
}

// 2. Missing update in while
int i = 0;
while(i < 11){
    cout << i << " ";
}

// 3. Stray semicolon after while(...)
int i = 0;
while(i < 11);{
    cout << i << " ";
    i++;
}
```

---

## 8. Quick Reference Summary

| Syntax | Purpose |
| :--- | :--- |
| `for (int i = 0; i < n; i++) { ... }` | Repeat a known number of times. |
| `while (c) { ... }` | Repeat while a condition holds (checked first). |
| `do { ... } while (c);` | Run the body at least once, then check the condition. |
| `break;` | Exit the innermost loop immediately. |
| `continue;` | Skip to the next iteration. |
| `while (cin >> x && x != 0)` | Read a sequence until `0` appears. |
| `max = a[0]; if (x > max) max = x;` | Sentinel technique for finding a maximum. |
| `bool ok = true; if (!cond) { ok = false; break; }` | Flag technique for checking a universal condition. |
| `for (;;)` / `for (i = 0, j = n; ...; i++, j--)` | Omitted components / multiple begin and step expressions. |
