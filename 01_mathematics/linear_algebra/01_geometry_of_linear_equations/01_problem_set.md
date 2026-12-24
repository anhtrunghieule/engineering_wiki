---
title: "01. Problem Set: The Geometry of Linear Equations"
date: 2026-12-23
tags: [linear-algebra, mit-18-06, problem-set]
---

# 01. Problem Set: The Geometry of Linear Equations

Convention: a vector written $(1,2,3)$ in the text is a column vector. Try each problem before you open the [solutions](01_solutions.md). Theory: [01. The Geometry of Linear Equations](01_geometry_of_linear_equations.md).

## Problems

### Warm-up

**1.** Compute $3u-2v$ for $u=(1,4,-2)$ and $v=(2,-1,5)$.

**2.** Find the length of $v=(2,-3,6)$ and a unit vector in its direction.

**3.** Compute this product twice: once by rows, once as a combination of columns.

$$
\begin{bmatrix}1&3\cr 2&-1\cr 0&4\end{bmatrix}\begin{bmatrix}2\cr 1\end{bmatrix}
$$

**4.** Find the cosine of the angle between $(1,2,2)$ and $(2,-1,2)$.

**5.** For which value of $k$ is $(1,k,3)$ perpendicular to $(4,2,-2)$?

### Core

**6.** Solve $x+2y=5,\ 3x-y=1$. Describe the row picture and verify the column picture.

**7.** Write $b=(7,4)$ as a combination of $(1,2)$ and $(3,1)$.

**8.** For the system $x+2y=3,\ 2x+4y=b_2$, find the values of $b_2$ that give (a) infinitely many solutions, (b) no solution. Explain both cases with the column picture.

**9.** Describe geometrically all combinations of (a) $(1,2,3)$ and $(2,4,6)$; (b) $(1,0,0)$ and $(0,1,1)$; (c) $(1,0,0),(0,1,1),(0,0,1)$.

**10.** The columns of $A$ are $(1,2,3),(0,1,1),(2,5,7)$. Find a combination of the columns that gives the zero vector (not all coefficients zero). Is $A$ singular?

**11.** With the difference matrix

$$
D=\begin{bmatrix}1&0&0\cr -1&1&0\cr 0&-1&1\end{bmatrix}
$$

solve $Dx=(1,3,5)$. What do you notice about $x$?

### Challenge

**12.** The cyclic difference matrix is

$$
C=\begin{bmatrix}1&0&-1\cr -1&1&0\cr 0&-1&1\end{bmatrix}
$$

Show that $Cx=b$ is solvable only if $b_1+b_2+b_3=0$, and find all solutions of $Cx=(1,2,-3)$.

**13.** Three planes: $x+y+z=2,\ x+2y+z=3,\ 2x+3y+2z=c$. For which $c$ do they have common points? Describe the common points geometrically.

**14.** Prove that $\lVert v+w\rVert^2+\lVert v-w\rVert^2=2\lVert v\rVert^2+2\lVert w\rVert^2$ and state what it says about parallelograms.

**15.** Suppose $Ax=b$ has two different solutions $x$ and $y$. Prove that it has infinitely many.

Related: [01. The Geometry of Linear Equations](01_geometry_of_linear_equations.md) · [Solutions](01_solutions.md)
