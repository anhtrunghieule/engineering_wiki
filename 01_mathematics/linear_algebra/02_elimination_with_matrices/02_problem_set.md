---
title: "02. Problem Set: Elimination with Matrices"
date: 2026-12-23
tags: [linear-algebra, mit-18-06, problem-set]
---

# 02. Problem Set: Elimination with Matrices

Convention: a vector written $(1,2,3)$ in the text is a column vector. Try each problem before you open the [solutions](02_solutions.md). Theory: [02. Elimination with Matrices](02_elimination_with_matrices.md).

## Problems

### Warm-up

**1.** Solve by elimination: $2x+3y=8,\ 4x+11y=26$. Name the multiplier and the two pivots.

**2.** Write the $3\times3$ matrix that subtracts $4$ times row 1 from row 3, and write its inverse.

**3.** Which matrix $P$ exchanges rows 1 and 3 of a $3\times3$ matrix? What is $P^2$?

**4.** Solve $Ux=c$ by back substitution: $U=\begin{bmatrix}2&1&-1\cr 0&3&2\cr 0&0&4\end{bmatrix},\ c=(3,13,8)$.

**5.** Elimination on a $3\times3$ matrix reaches $\begin{bmatrix}1&4&2\cr 0&0&3\cr 0&5&1\end{bmatrix}$. What is the next step, and what are the pivots?

### Core

**6.** Solve by elimination: $x+y+z=6,\ x+2y+3z=14,\ 2x+3y+5z=23$.

**7.** For $A=\begin{bmatrix}2&1&0\cr 4&3&1\cr 0&2&5\end{bmatrix}$ find $E_{21}$, $E_{32}$ and $U=E_{32}E_{21}A$.

**8.** For which numbers $k$ does elimination break down (a) temporarily, (b) permanently, in $kx+3y=6,\ 3x+ky=-6$? What happens to the solutions in the permanent cases?

**9.** Choose $b$ so that $\begin{bmatrix}1&3\cr 2&6\end{bmatrix}x=b$ has (a) no solution, (b) infinitely many. Give all solutions in your case (b).

**10.** Multiply $E_{32}E_{21}$ and $E_{21}E_{32}$, where $E_{21}$ subtracts $2$(row 1) from row 2 and $E_{32}$ subtracts $3$(row 2) from row 3. Why are they different?

**11.** Find the parabola $y=a+bx+cx^2$ through $(1,4),(2,8),(3,14)$ using elimination.

### Challenge

**12.** For which $a$ does $\begin{bmatrix}a&2&3\cr a&a&4\cr a&a&a\end{bmatrix}$ fail to have three pivots?

**13.** Find the pivots of the $4\times4$ matrix with $2$ on the diagonal and $-1$ directly above and below it. Guess the $n$-th pivot.

**14.** Explain why the count of multiply–subtract operations on the $n\times n$ matrix $A$ is $\sum_{k=1}^{n}(k^2-k)$, and evaluate it for $n=3$.

**15.** Suppose the rows of a $3\times3$ matrix satisfy row 1 + row 2 = row 3. Prove that $Ax=(1,0,0)$ has no solution, and that elimination cannot produce three pivots.

Related: [02. Elimination with Matrices](02_elimination_with_matrices.md) · [Solutions](02_solutions.md)
