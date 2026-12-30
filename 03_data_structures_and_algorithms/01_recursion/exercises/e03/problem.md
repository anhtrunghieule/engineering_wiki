# Fibonacci number

Find the n-th element in Fibonacci sequence using recursion, knowing that the sequence is defined by the recurrence relation:

$$
f(n) = \begin{cases} 1, & \text{when } n = 0 \text{ or } n = 1 \\ f(n - 1) + f(n - 2), & \text{when } n \ge 2 \end{cases}
$$

The first numbers of the sequence are 1, 1, 2, 3, 5, etc.

**Input:** The only line of input contains a non-negative integer $n$ ($n \le 30$).

**Output:** In the only line print the n-th element in Fibonacci sequence.

**Example 1:**

Input:

```
2
```

Output:

```
2
```
