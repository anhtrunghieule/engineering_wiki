# Calculate Score

Today is a day off, and Ben is playing a game with his friends. The rules are very simple: each person receives a positive integer with 5 digits, and whoever has the highest score wins. Help Ben calculate the score of his number.

The score of a number is the last digit of the sum of its digits. For example, the number 12345 has a digit sum of 1 + 2 + 3 + 4 + 5 = 15, so its score is the last digit of 15, which is 5.

**Input:** A single line contains a positive integer `x` with 5 digits, satisfying $10000 \le x \le 99999$.

**Output:** Print the score of the number `x` that Ben received.

**Explanation:** The given number is 45676, and the sum of the digits of 45676 is 4 + 5 + 6 + 7 + 6 = 28. Therefore, the result is the last digit of 28, which is 8.

**Example 1:**

Input:

```
45676
```

Output:

```
8
```

**Example 2:**

Input:

```
14104
```

Output:

```
0
```
