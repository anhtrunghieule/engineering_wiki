---
title: "02. Solutions: Elimination with Matrices"
date: 2026-12-24
tags: [linear-algebra, mit-18-06, solutions]
---

# 02. Solutions: Elimination with Matrices

Convention: a vector written $(1,2,3)$ in the text is a column vector. Problems: [02. Problem Set](02_problem_set.md). Theory: [02. Elimination with Matrices](02_elimination_with_matrices.md).

**1.** Multiplier $\ell_{21}=2$. Row 2 becomes $5y=10$, so $y=2$ and $x=1$. Pivots $2$ and $5$.

**2.** $E_{31}=\begin{bmatrix}1&0&0\cr 0&1&0\cr -4&0&1\end{bmatrix}$, $\ E_{31}^{-1}=\begin{bmatrix}1&0&0\cr 0&1&0\cr 4&0&1\end{bmatrix}$.

**3.** $P=\begin{bmatrix}0&0&1\cr 0&1&0\cr 1&0&0\end{bmatrix}$ and $P^2=I$: exchanging twice restores the order.

**4.** $z=2$; $3y+4=13\Rightarrow y=3$; $2x+3-2=3\Rightarrow x=1$. So $x=(1,3,2)$.

**5.** Exchange rows 2 and 3 (temporary breakdown). This gives $U=\begin{bmatrix}1&4&2\cr 0&5&1\cr 0&0&3\end{bmatrix}$ with pivots $1,5,3$.

**6.** Subtract: $y+2z=8$ and $y+3z=11$. Subtract again: $z=3$. Then $y=2,\ x=1$. Solution $(1,2,3)$.

**7.** $\ell_{21}=2$ gives rows $(2,1,0),(0,1,1),(0,2,5)$. $\ell_{32}=2$ gives

$$
E_{21}=\begin{bmatrix}1&0&0\cr -2&1&0\cr 0&0&1\end{bmatrix},\quad E_{32}=\begin{bmatrix}1&0&0\cr 0&1&0\cr 0&-2&1\end{bmatrix},\quad U=\begin{bmatrix}2&1&0\cr 0&1&1\cr 0&0&3\end{bmatrix}.
$$

**8.** (a) $k=0$: the first pivot is zero, but a row exchange fixes it ($3x=-6,\ 3y=6$, so $(-2,2)$). (b) The second pivot is $k-9/k$, zero when $k=\pm3$. For $k=3$: $3x+3y=6$ and $3x+3y=-6$, no solution. For $k=-3$: $-3x+3y=6$ and $3x-3y=-6$ are the same line, infinitely many solutions.

**9.** (a) Any $b$ with $b_2\ne2b_1$, e.g. $(1,0)$. (b) Any $b$ with $b_2=2b_1$, e.g. $(1,2)$: then $x=(1,0)+t(-3,1)$.

**10.** 

$$
E_{32}E_{21}=\begin{bmatrix}1&0&0\cr -2&1&0\cr 6&-3&1\end{bmatrix},\qquad E_{21}E_{32}=\begin{bmatrix}1&0&0\cr -2&1&0\cr 0&-3&1\end{bmatrix}.
$$

In the first product row 2 has already changed when it is used on row 3, so row 3 also feels row 1 (the entry $6$). In the second order row 3 uses the original row 2.

**11.** Equations: $a+b+c=4,\ a+2b+4c=8,\ a+3b+9c=14$. Subtracting: $b+3c=4,\ 2b+8c=10$. Then $2c=2$, so $c=1,\ b=1,\ a=2$. The parabola is $y=2+x+x^2$.

**12.** Subtracting row 1 from rows 2 and 3 gives $(0,a-2,1)$ and $(0,a-2,a-3)$. Subtracting again gives $(0,0,a-4)$. The pivots are $a,\ a-2,\ a-4$, so it fails for $a=0,2,4$. In each case a row exchange does not help. For $a=0$ the first column is zero. For $a=2$ the last two rows are $(0,0,1),(0,0,-1)$. For $a=4$ the last row is zero.

**13.** Pivots: $2,\ 2-\tfrac12=\tfrac32,\ 2-\tfrac23=\tfrac43,\ 2-\tfrac34=\tfrac54$. The $n$-th pivot is $\dfrac{n+1}{n}$. Induction: $2-\dfrac{n}{n+1}=\dfrac{n+2}{n+1}$.

**14.** With $k$ rows still active there are $k-1$ rows below the pivot. For each one we compute one multiplier and update $k-1$ entries: $k$ operations. That is $k(k-1)=k^2-k$. For $n=3$: $0+2+6=8=\dfrac{27-3}{3}$.

**15.** If $Ax=b$, then (row 1 + row 2) $\cdot\ x=b_1+b_2$ and (row 3) $\cdot\ x=b_3$. These must be equal, so solvability needs $b_1+b_2=b_3$. For $(1,0,0)$ this says $1=0$: impossible. If elimination gave three pivots, $Ax=b$ would be solvable for every $b$, a contradiction.

Related: [02. Elimination with Matrices](02_elimination_with_matrices.md) · [Problem Set](02_problem_set.md)
