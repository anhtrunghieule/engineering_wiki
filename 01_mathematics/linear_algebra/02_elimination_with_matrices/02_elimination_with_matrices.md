---
title: "02. Elimination with Matrices"
date: 2026-12-23
tags: [linear-algebra, mit-18-06, notes]
---

# 02. Elimination with Matrices

Convention: a vector written $(1,2,3)$ in the text is a column vector. Practice: [15 problems](02_problem_set.md) · [solutions](02_solutions.md).

## What this topic is about

Elimination is the systematic way to solve $Ax=b$. It turns $A$ into an upper triangular matrix $U$, after which the unknowns are found from last to first. Each step can also be written as multiplication by an **elimination matrix**, which opens the way to $A=LU$.

## 1. The idea

Subtract multiples of one equation from the equations below it, to remove unknowns:

$$
\begin{aligned}x-2y&=1\cr 3x+2y&=11\end{aligned}
\quad\longrightarrow\quad
\begin{aligned}x-2y&=1\cr 8y&=8\end{aligned}
$$

We subtracted $3$ times equation 1 from equation 2. The new system is triangular, and **back substitution** gives $y=1$, then $x=3$. The solution set does not change, because each step can be reversed.

**Vocabulary**

- **Pivot:** the first nonzero entry in the row that does the eliminating. Here the pivots are $1$ and $8$. *A pivot is never zero.*
- **Multiplier:** $\ell_{ij}=\dfrac{\text{entry to eliminate in row }i}{\text{pivot in row }j}$. Here $\ell_{21}=3$.

## 2. The algorithm for $n$ equations

1. Use the first pivot to create zeros below it in column 1.
2. Move to row 2, column 2. Use the new second pivot to create zeros below it.
3. Continue to column $n$. The result is $Ux=c$, with $U$ upper triangular.
4. Back substitution: solve for $x_n$ first, then $x_{n-1}$, up to $x_1$.

Work on the **augmented matrix** $[A\ \ b]$, so that $b$ goes through the same steps.

### Worked example

$$
[A\ b]=\left[\begin{array}{rrr|r}1&2&1&2\cr 3&8&1&12\cr 0&4&1&2\end{array}\right]
\to\left[\begin{array}{rrr|r}1&2&1&2\cr 0&2&-2&6\cr 0&4&1&2\end{array}\right]
\to\left[\begin{array}{rrr|r}1&2&1&2\cr 0&2&-2&6\cr 0&0&5&-10\end{array}\right]
$$

Multipliers: $\ell_{21}=3,\ \ell_{31}=0,\ \ell_{32}=2$. Pivots: $1,2,5$.

Back substitution: $5z=-10\Rightarrow z=-2$; $2y-2z=6\Rightarrow y=1$; $x+2y+z=2\Rightarrow x=2$. Solution $(2,1,-2)$.

## 3. Breakdown

A zero appears where a pivot should be. There are two cases.

| Case | What to do | Outcome |
|---|---|---|
| Temporary | A nonzero entry exists below the zero: exchange rows | Elimination continues |
| Permanent | All entries below are also zero | Fewer than $n$ pivots: $A$ is singular |

In the permanent case, look at the last equations:

- $0=\text{nonzero}$: **no solution**.
- $0=0$: **infinitely many solutions** (as long as no other equation fails).

A square matrix is invertible exactly when elimination, with row exchanges allowed, produces $n$ nonzero pivots.

## 4. Elimination matrices

Multiplying on the **left** by a matrix acts on the **rows**:

$$
E_{21}=\begin{bmatrix}1&0&0\cr -3&1&0\cr 0&0&1\end{bmatrix},\qquad
E_{21}A=\text{(row 2 replaced by row 2}-3\thinspace \text{row 1)}
$$

**Rule.** $E_{ij}$ is the identity with $-\ell_{ij}$ placed in position $(i,j)$. The minus sign is there because we subtract.

A **permutation matrix** exchanges rows: $P_{23}=\begin{bmatrix}1&0&0\cr 0&0&1\cr 0&1&0\end{bmatrix}$ is the identity with rows 2 and 3 exchanged.

- Left multiplication ($EA$) combines **rows**.
- Right multiplication ($AE$) combines **columns**.

The whole of elimination is a product. For the example above:

$$
E_{32}(E_{31}(E_{21}A))=U .
$$

By associativity this is $(E_{32}E_{31}E_{21})A=U$. The order may not be changed, because matrix multiplication is generally not commutative.

## 5. Undoing a step

To undo "subtract $3$ times row 1 from row 2", add $3$ times row 1 to row 2:

$$
E_{21}^{-1}=\begin{bmatrix}1&0&0\cr 3&1&0\cr 0&0&1\end{bmatrix},\qquad E_{21}^{-1}E_{21}=I .
$$

Only the sign of the multiplier changes.

## 6. Cost

For a full $n\times n$ matrix:

- Elimination on $A$: about $\tfrac13n^3$ multiply–subtract pairs, from $\sum_{k=1}^{n}(k^2-k)=\dfrac{n^3-n}{3}$.
- Forward elimination on $b$ plus back substitution: exactly $n^2$ multiply–subtract or divide steps.

Doubling $n$ makes elimination on $A$ about 8 times as expensive, but each right-hand side only 4 times.

## Common mistakes

- Using the wrong sign: the multiplier is $+\ell_{ij}$, the entry in $E_{ij}$ is $-\ell_{ij}$.
- Forgetting to apply each step to $b$.
- Using original rows after they have changed. Always use the *current* pivot row.
- Declaring a matrix singular when a zero pivot appears, before trying a row exchange.

## Summary

1. Elimination: $[A\ b]\to[U\ c]$, then back substitution.
2. $n$ pivots ⇔ $A$ invertible ⇔ unique solution for each $b$.
3. Each step is a left multiplication by $E_{ij}$ or $P_{ij}$.
4. Cost is about $n^3/3$ for $A$ and $n^2$ for each $b$.

## Sources

- Session title and order: [18.06 calendar, MIT OpenCourseWare](https://ocw.mit.edu/courses/18-06-linear-algebra-spring-2010/pages/calendar/)
- Assigned reading: Strang, *Introduction to Linear Algebra*, 4th ed. sections 2.2–2.3; 5th ed. sections 2.2–2.3 ([readings page](https://ocw.mit.edu/courses/18-06-linear-algebra-spring-2010/pages/readings/))
- Related video: [Lecture 2](https://ocw.mit.edu/courses/18-06-linear-algebra-spring-2010/resources/lecture-2-elimination-with-matrices/)

The explanations and examples are written for these notes, not copied from the course.

Related: [01. The Geometry of Linear Equations](../01_geometry_of_linear_equations/01_geometry_of_linear_equations.md) · [04. LU and LDU Factorization](../04_lu_and_ldu_factorization/04_lu_and_ldu_factorization.md)
