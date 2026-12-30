# Triangle

Write a program to read the length of three sides `a`, `b`, `c` of the triangle. Calculate its perimeter and its area.

Known that:

- Perimeter of the triangle: $P = a + b + c$
- Area of triangle: $S = \sqrt[2]{p * (p - a) * (p - b) * (p - c)}$

With `p` is a half of perimeter.

**Input:** A single line consists of three real numbers `a`, `b`, `c` (seperated by a space) is the length of three sides. All values do not exceed 1200 and always guarantee that those sides form a triangle.

**Output:** A single line consists of two real numbers `P` and `S` seperated by a space. `P` is the perimeter, `S` is the area.

**Note:** Results must be printed with 2 digits after the decimal part.

**Example 1:**

Input:

```
4 5 3
```

Output:

```
12.00 6.00
```
