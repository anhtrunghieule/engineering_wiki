# Lecture 09: Recursion

This document summarizes all concepts, mechanisms, classic examples, performance considerations, and exercise solutions from **Lecture 09: Recursion**, with **C++** implementations (plus language notes from the lecture).

---

## 1. Functions Calling Functions & Recursive Functions

### Normal Function Calls
A function can call another function to handle a smaller or separate task:
* `main()` → `isPrime()`: Check whether a single number is prime.
* `main()` → `countPrimes()` → `isPrime()`: Count how many prime numbers are in an array.

### Recursive Function
**Recursion** is a technique where a function **calls itself**, with each subsequent call operating on smaller data or a smaller subproblem (`f(n)` → `f(n - 1)`).

![main() calls isPrime() directly or through countPrimes(); a recursive f(n) calls f(n - 1), f(n - 2) and so on down to the base case](img/01_function_calls.svg)

---

## 2. Iterative vs. Recursive Approach: Factorial (`n!`)

Definition: `n! = 1 × 2 × 3 × ... × n` (for example, `5! = 120`).

### Iterative Solution (Loop)
Uses a loop starting from `i = 1`, `ans = 1`, repeating while `i <= n`:
* `i = 1` → `ans = 1`
* `i = 2` → `ans = 2`
* `i = 3` → `ans = 6`
* `i = 4` → `ans = 24`
* `i = 5` → `ans = 120`

![Flowchart of the factorial loop, with ans growing 1, 2, 6, 24, 120 for n = 5](img/02_factorial_loop.svg)

```cpp
long long factorialIterative(int n) {
    long long ans = 1;
    for (int i = 1; i <= n; i++) {
        ans *= i;
    }
    return ans;
}
```

### Recursive Solution
Each call to `f(n)` pauses and remains on the call stack to continue its multiplication after `f(n - 1)` returns.

1. **Push Phase (Function Calls)**:
   ```text
   main()
   main() -> f(5)
   main() -> f(5) -> f(4)
   main() -> f(5) -> f(4) -> f(3)
   main() -> f(5) -> f(4) -> f(3) -> f(2)
   main() -> f(5) -> f(4) -> f(3) -> f(2) -> f(1)
   ```
2. **Pop Phase (Returning Results)**:
   * `f(1)` returns `1`
   * `f(2)` returns `2 × 1 = 2`
   * `f(3)` returns `3 × 2 = 6`
   * `f(4)` returns `4 × 6 = 24`
   * `f(5)` returns `5 × 24 = 120`

![Call stack growing from main() to f(1), then the results 1, 2, 6, 24, 120 returning from f(1) to f(5)](img/03_factorial_call_stack.svg)

---

## 3. Base Case & Recursive Case

Every valid recursive function consists of two parts:

1. **Base Case (Stopping Condition)**:
   * Returns a result directly without making any further recursive calls.
   * For factorial: `f(0) = 1` and `f(1) = 1`.
   * *Why it matters*: Without a proper base case, the function would call itself indefinitely (`f(1) = 1 × f(0)`, `f(0) = 0 × f(-1)`, ...).
2. **Recursive Case**:
   * Expresses the problem in terms of a smaller subproblem and **must progress toward the base case**.
   * For factorial: `f(n) = n × f(n - 1)`.

![With a base case f(3) stops at f(1) and returns; without one the calls continue to f(0), f(-1) and overflow the stack](img/04_base_case.svg)

### Factorial Implementation (from Lecture)

**C++**
```cpp
int factorial(int n) {
    if (n <= 1) return 1;
    return n * factorial(n - 1);
}
```

*(Note from lecture: In Python, the default recursion depth limit is typically `1000`, which can be inspected with `sys.getrecursionlimit()` and adjusted with `sys.setrecursionlimit(10003)`.)*

---

## 4. Divide-and-Conquer & Classic Applications

Many recursive algorithms follow the **Divide-and-Conquer** paradigm:

| Step | Description |
| :--- | :--- |
| **Divide** | Break the problem into smaller subproblems. |
| **Conquer** | Solve each subproblem (recursively). |
| **Combine** | Merge the subproblem results into the final solution. |

![Merge sort splits 5, 2, 4, 1 down to single elements, then merges them into 1, 2, 4, 5](img/05_divide_and_conquer.svg)

### Classic Recursive Applications
* **Directory size calculation**: Total size of files plus the sizes of all subdirectories.
* **Merge Sort**: Sorting by splitting an array in half, sorting each half, and merging.
* **Classic puzzles**: Tower of Hanoi, 8 Queens, Knight's Tour.
* **Fractals (Sierpinski Triangle)**: Self-similar geometric shapes where a structure repeats at smaller scales.

![Sierpinski triangle at depths 0 to 3, made of 1, 3, 9 and 27 filled triangles](img/06_sierpinski_triangle.svg)

### Tower of Hanoi (Recursive vs. Non-Recursive)
* Goal: Move all disks from the starting peg to the destination peg using an auxiliary peg.
* The lecture highlights code conciseness: a **recursive** solution takes **11 lines**, whereas an equivalent **non-recursive** solution takes **136 lines**.

![Three disks: move two disks from A to B, move disk 3 from A to C, then move two disks from B to C](img/07_tower_of_hanoi.svg)

```cpp
#include <iostream>
using namespace std;

void towerOfHanoi(int n, char fromPeg, char toPeg, char auxPeg) {
    if (n == 1) {
        cout << "Move disk 1 from " << fromPeg << " to " << toPeg << "\n";
        return;
    }
    towerOfHanoi(n - 1, fromPeg, auxPeg, toPeg);
    cout << "Move disk " << n << " from " << fromPeg << " to " << toPeg << "\n";
    towerOfHanoi(n - 1, auxPeg, toPeg, fromPeg);
}
```

---

## 5. Stack & Call Stack Mechanics

### Stack vs. Array
* **Array**: Supports random access to any position by index (e.g., `a[0]`, `a[2]`, `a[n - 1]`).
* **Stack**: A **LIFO** (*Last In, First Out*) data structure—only the element at the **top** can be accessed or removed:
  * `push(x)`: Inserts `x` onto the top of the stack.
  * `pop()`: Removes the element from the top of the stack.
  * Example: Pushing `10, 20, 30, 40, 50` sets `Top = 50`. Popping removes elements in reverse order: `50, 40, 30, 20, 10`, leaving the stack empty.

![An array can be read at any index; a stack holding 10 to 50 can only be pushed and popped at the top](img/08_array_vs_stack.svg)

### How the Call Stack Works
When a program runs, the system maintains a **call stack** to track active function calls:
* Calling a function **pushes** a new **stack frame** onto the call stack.
* When the function returns or finishes, its stack frame is **popped**.

**Example**: Counting primes in `[7, 8, 9, 2]` via `main()` → `countPrimes()` → `isPrime(x)`:
* `countPrimes()` pauses on the stack while `isPrime(7)` is pushed, returns `true`, and is popped; then `isPrime(8)` is pushed, returns `false`, and is popped; and so on. Result: `2` primes (`7` and `2`).

![isPrime(7), isPrime(8), isPrime(9) and isPrime(2) each sit in turn on top of countPrimes() and main(); the count ends at 2](img/09_count_primes_call_stack.svg)

### Anatomy of a Stack Frame
Each stack frame stores the execution context needed to run the function and return to its caller:
* **Parameters** passed to the function
* **Return address** (where to resume in the caller)
* **Local variables** of the function
* Tracked via **Stack Pointer** (top of stack) and **Frame Pointer**.

![The DrawLine frame sits on top of the DrawSquare frame; each holds local variables, a return address and parameters](img/10_stack_frame.svg)

---

## 6. Stack Overflow & Eliminating Recursion

### Stack Overflow
When a recursive function goes too deep (e.g., calling `f(100)` for `100!`, or missing a base case), every nested call adds another stack frame before any frame returns. If the number of active frames exceeds the call stack's memory capacity, the program crashes with a **Stack Overflow**. *(Note: `100!` is used in the lecture to illustrate stack depth growth, not as a fixed overflow threshold.)*

![Frames for f(100), f(99), f(98), f(97) pile up until one more frame passes the stack limit](img/11_stack_overflow.svg)

### Two Ways to Eliminate Recursion
1. **Using a loop** (iterative rewrite).
2. **Using an explicit stack** (simulating the call stack manually).

---

## 7. Fibonacci & Inefficiency of Naive Recursion

### The Rabbit Pair Problem
* Each pair consists of one male and one female.
* At 2 months old, a pair begins producing 1 new pair every month.
* Rabbits never die. Month 1 starts with 1 newborn pair.
* Monthly pair counts: `1, 1, 2, 3, 5, 8, ...`
  * Total pairs this month = pairs from last month + newborn pairs (where newborn pairs = pairs that existed two months ago).

![Rabbit pairs in months 1 to 6, split into pairs already alive and newborn pairs: 1, 1, 2, 3, 5, 8](img/12_rabbit_pairs.svg)

### Lecture Convention
* **Base cases**: `F(0) = 1`, `F(1) = 1`
* **Recurrence**: `F(n) = F(n - 1) + F(n - 2)` for `n > 1`

```cpp
long long fibonacci(int n) {
    if (n <= 1) return 1;
    return fibonacci(n - 1) + fibonacci(n - 2);
}
```

### Why Naive Recursive Fibonacci Is Slow
Computing `F(40)` directly causes massive redundant recalculation of overlapping subproblems:
* `f(40)` calls `f(39)` and `f(38)`
* `f(39)` calls `f(38)` and `f(37)`
* `f(38)` is computed `2` times, `f(37)` `3` times, `f(36)` `5` times, `f(35)` `8` times, etc.
* Under the lecture's `F(0) = F(1) = 1` convention, computing `F(40)` triggers **`165,580,141`** total base-case calls (`f(0)` and `f(1)` combined), with `f(0)` alone called **`63,245,986`** times.

![Top of the f(40) call tree: f(38) is computed 2 times, f(37) 3 times, f(36) 5 times and f(35) 8 times](img/13_fibonacci_call_tree.svg)

---

## 8. Practice Exercises (with C++ Solutions)

*(Note: In the original lecture PDF, exercises are numbered **BT1, BT2, BT3, BT4, and BT6**—there is no BT5.)*

### BT1 — Recursive Factorial (`n!`)
Compute `n! = 1 × 2 × ... × n` recursively.
* **Hint**: Multiply `n` by `f(n - 1)`; return `1` when `n <= 1`.

```cpp
#include <iostream>
using namespace std;

long long factorial(int n) {
    if (n <= 1) return 1;
    return n * factorial(n - 1);
}

int main() {
    int n;
    cin >> n;
    cout << factorial(n) << "\n";
    return 0;
}
```

---

### BT2 — Largest Odd Divisor
Find the largest odd divisor of a positive integer `n` using recursion.
* **Hint**: If `n` is odd, return `n`; if `n` is even, recurse on `n / 2`.
* **Trace (`n = 100`)**: `f(100)` → `f(50)` → `f(25)` → `25`.

![f(100) calls f(50), which calls f(25); 25 is odd and is returned through every call](img/14_largest_odd_divisor.svg)

```cpp
#include <iostream>
using namespace std;

int largestOddDivisor(int n) {
    if (n % 2 != 0) return n;
    return largestOddDivisor(n / 2);
}

int main() {
    int n;
    cin >> n;
    cout << largestOddDivisor(n) << "\n";
    return 0;
}
```

---

### BT3 — Count Number of Digits
Read an integer `N` and count its digits recursively.
* **Hint**: Drop the last digit using integer division by `10` at each step; stop when only 1 digit remains.
* **Trace (`N = 2017`)**: `c(2017)` → `c(201)` → `c(20)` → `c(2)` → returns `4`.

![c(2017) calls c(201), c(20), c(2); the returns add up 1, 2, 3, 4](img/15_count_digits.svg)

```cpp
#include <iostream>
#include <cstdlib>
using namespace std;

int countDigits(long long n) {
    n = llabs(n);
    if (n < 10) return 1;
    return 1 + countDigits(n / 10);
}

int main() {
    long long n;
    cin >> n;
    cout << countDigits(n) << "\n";
    return 0;
}
```

---

### BT4 — Find the First Digit
Given an integer `n`, find its first (most significant) digit recursively.
* **Hint**: Divide by `10` until only a single digit remains.
* **Trace (`n = 2017`)**: `f(2017)` → `f(201)` → `f(20)` → `f(2)` → returns `2`.

![f(2017) calls f(201), f(20), f(2); the digit 2 is returned through every call](img/16_first_digit.svg)

```cpp
#include <iostream>
#include <cstdlib>
using namespace std;

int firstDigit(long long n) {
    n = llabs(n);
    if (n < 10) return static_cast<int>(n);
    return firstDigit(n / 10);
}

int main() {
    long long n;
    cin >> n;
    cout << firstDigit(n) << "\n";
    return 0;
}
```

---

### BT6 — Sum of Even Elements in a 1D Array
Write a recursive program to calculate the sum of all even integers in a 1D array.
* **Example**: Array `[4, 2, 5, 6]` → `4 + 2 + 6 = 12`.
* **Call Stack**: `s(a, 4)` → `s(a, 3)` → `s(a, 2)` → `s(a, 1)`.
* **Hint**: Reduce the number of elements `n` by `1` in each recursive call; add the current element `a[n - 1]` if it is even.

![sumEven on 4, 2, 5, 6 shrinks n from 4 to 0, then returns 0, 4, 6, 6, 12](img/17_sum_even.svg)

```cpp
#include <iostream>
using namespace std;

int sumEven(int a[], int n) {
    if (n == 0) return 0;
    int current = (a[n - 1] % 2 == 0) ? a[n - 1] : 0;
    return current + sumEven(a, n - 1);
}

int main() {
    int a[] = {4, 2, 5, 6};
    int n = 4;
    cout << sumEven(a, n) << "\n"; // Output: 12
    return 0;
}
```
