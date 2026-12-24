# 01. The Geometry of Linear Equations

Convention: a vector written $(1,2,3)$ in the text is a column vector. Practice: [15 problems with solutions](01_problem_set.md).

## What this topic is about

The central problem of linear algebra is solving $Ax=b$: $m$ equations in $n$ unknowns. This topic gives two ways to *see* the problem, by rows and by columns, before any algorithm is introduced. The column view is the one that carries the rest of the course.

## 1. Vectors and linear combinations

A vector $v$ in $\mathbb{R}^n$ is a list of $n$ real numbers. Two operations are allowed: addition (component by component) and multiplication by a scalar. Together they give the most important operation in the subject:

$$
c_1v_1+c_2v_2+\cdots+c_kv_k \qquad\text{(a linear combination of } v_1,\dots,v_k)
$$

What do all the combinations fill?

| Vectors in $\mathbb{R}^3$ | All combinations fill |
|---|---|
| one nonzero $u$ | a line through $0$ |
| $u,v$ not parallel | a plane through $0$ |
| $u,v,w$ with $w$ not in the plane of $u,v$ | all of $\mathbb{R}^3$ |

![Combinations of one vector fill a line, of two non-parallel vectors a plane, of three independent vectors all of R3](img/01_linear_combinations.svg)

The zero vector is always included, because all the coefficients may be zero.

## 2. Dot product, length and angle

$$
v\cdot w=v^Tw=v_1w_1+\cdots+v_nw_n,\qquad \lVert v\rVert=\sqrt{v\cdot v}
$$

- **Unit vector:** $v/\lVert v\rVert$ has length 1 (for $v\ne0$).
- **Angle:** $\cos\theta=\dfrac{v\cdot w}{\lVert v\rVert\thinspace \lVert w\rVert}$ for nonzero vectors.
- **Perpendicular:** $v\cdot w=0$.
- **Cauchy–Schwarz inequality:** $|v\cdot w|\le\lVert v\rVert\thinspace \lVert w\rVert$.
- **Triangle inequality:** $\lVert v+w\rVert\le\lVert v\rVert+\lVert w\rVert$.

*Why the triangle inequality follows from Cauchy–Schwarz:*

$$
\lVert v+w\rVert^2=\lVert v\rVert^2+2\thinspace v\cdot w+\lVert w\rVert^2\le\lVert v\rVert^2+2\lVert v\rVert\lVert w\rVert+\lVert w\rVert^2=(\lVert v\rVert+\lVert w\rVert)^2 .
$$

![The dot product is positive for an acute angle, zero for a right angle and negative for an obtuse angle; v, w and v+w form a triangle](img/02_dot_product_and_angle.svg)

## 3. Matrix times vector, two ways

For $A$ with columns $a_1,\dots,a_n$:

- **By columns:** $Ax=x_1a_1+x_2a_2+\cdots+x_na_n$. The product is a combination of the columns.
- **By rows:** component $i$ of $Ax$ is (row $i$ of $A$) $\cdot\thinspace x$.

Example:

$$
\begin{bmatrix}2&5\cr 1&3\end{bmatrix}\begin{bmatrix}1\cr 2\end{bmatrix}
=1\begin{bmatrix}2\cr 1\end{bmatrix}+2\begin{bmatrix}5\cr 3\end{bmatrix}
=\begin{bmatrix}12\cr 7\end{bmatrix}
$$

Both ways use the same multiplications. The column way explains what the answer *means*.

![The same product computed by rows as dot products and by columns as a combination](img/03_matrix_times_vector.svg)

## 4. The row picture and the column picture

Take

$$
\begin{aligned}2x-y&=0\cr -x+2y&=3\end{aligned}
\qquad\Longleftrightarrow\qquad
\begin{bmatrix}2&-1\cr -1&2\end{bmatrix}\begin{bmatrix}x\cr y\end{bmatrix}=\begin{bmatrix}0\cr 3\end{bmatrix}
$$

**Row picture.** Each equation is a line in the $xy$-plane. The lines $y=2x$ and $-x+2y=3$ meet at $(1,2)$. That point is the solution.

**Column picture.** Look for the combination of columns that produces $b$:

$$
x\begin{bmatrix}2\cr -1\end{bmatrix}+y\begin{bmatrix}-1\cr 2\end{bmatrix}=\begin{bmatrix}0\cr 3\end{bmatrix}
$$

With $x=1,\ y=2$: $(2,-1)+(-2,4)=(0,3)$. Same answer, different geometry.

![Row picture: two lines meeting at (1,2). Column picture: one copy of column 1 plus two copies of column 2 reaches (0,3)](img/04_row_and_column_picture.svg)

In three dimensions:

| | Row picture | Column picture |
|---|---|---|
| Objects | 3 planes in $\mathbb{R}^3$ | 3 column vectors in $\mathbb{R}^3$ |
| Question | Where do the planes meet? | Which combination equals $b$? |
| Good case | one common point | columns fill all of $\mathbb{R}^3$ |

For $n=9$ nobody can draw nine hyperplanes in $\mathbb{R}^9$, but "combine nine columns to reach $b$" still makes sense.

## 5. When things go wrong: singular matrices

For a square $n\times n$ matrix the key question is: **can $Ax=b$ be solved for every $b$?** This is the same as asking whether the combinations of the columns fill $\mathbb{R}^n$.

- **Nonsingular (invertible):** the columns are independent. There is exactly one solution for every $b$.
- **Singular:** the columns lie in a smaller space (a line or plane when $n=3$). If $b$ is outside that space there is no solution. If $b$ is inside it there are infinitely many solutions.

In the row picture for $n=3$, singular cases include two parallel planes, three planes whose pairwise intersection lines are parallel (no common point), and three planes sharing a whole line.

![Three singular cases: two parallel planes, parallel intersection lines, and one shared line](img/05_singular_row_picture.svg)

Example with dependent columns, where column 3 = column 1 + column 2:

$$
A=\begin{bmatrix}1&0&1\cr 2&1&3\cr 0&4&4\end{bmatrix}
$$

All combinations of its columns stay in one plane, so most vectors $b$ cannot be reached.

![The three columns lie in one plane: b in the plane has infinitely many solutions, b outside it has none](img/05_singular_column_picture.svg)

Rows and columns fail together. A square matrix has dependent rows exactly when it has dependent columns. (The proof comes with rank.)

## 6. Useful special matrices

- **Identity** $I$: $Ix=x$ for every $x$.
- **Difference matrix** $D$, which takes differences of neighbouring components:

$$
Dx=\begin{bmatrix}1&0&0\cr -1&1&0\cr 0&-1&1\end{bmatrix}\begin{bmatrix}x_1\cr x_2\cr x_3\end{bmatrix}=\begin{bmatrix}x_1\cr x_2-x_1\cr x_3-x_2\end{bmatrix}
$$

- Its inverse is the **sum matrix** $S$, just as integration undoes differentiation:

$$
S=D^{-1}=\begin{bmatrix}1&0&0\cr 1&1&0\cr 1&1&1\end{bmatrix}
$$

- The **cyclic** difference matrix, with rows $x_1-x_3,\ x_2-x_1,\ x_3-x_2$, is singular: every constant vector gives $0$, and the components of $Cx$ always add to $0$.

![For x = (2,5,4), D gives the differences (2,3,-1) and S adds them back to x; the cyclic differences -2, 3, -1 add to 0](img/06_difference_and_sum_matrices.svg)

## Common mistakes

- Reading the *columns* of $A$ as if they were the equations. Rows are equations; columns are vectors to combine.
- Forgetting that a plane $ax+by+cz=d$ has normal vector $(a,b,c)$, which is a row of $A$.
- Believing that "singular" means "no solution". It means *no solution or infinitely many*, depending on $b$.

## Summary

1. $Ax$ is a combination of the columns of $A$.
2. Row picture: intersecting hyperplanes. Column picture: combining columns to reach $b$.
3. $Ax=b$ is solvable exactly when $b$ is a combination of the columns.
4. For square $A$: columns fill $\mathbb{R}^n$ ⇔ unique solution for every $b$.

## Sources

- Session title and order: [18.06 calendar, MIT OpenCourseWare](https://ocw.mit.edu/courses/18-06-linear-algebra-spring-2010/pages/calendar/)
- Assigned reading: Strang, *Introduction to Linear Algebra*, 4th ed. sections 1.1–2.1; 5th ed. sections 1.1–2.1 ([readings page](https://ocw.mit.edu/courses/18-06-linear-algebra-spring-2010/pages/readings/))
- Related video: [Lecture 1](https://ocw.mit.edu/courses/18-06-linear-algebra-spring-2010/resources/lecture-1-the-geometry-of-linear-equations/)

The explanations and examples are written for these notes, not copied from the course.

Related: [02. Elimination with Matrices](../02_elimination_with_matrices/02_elimination_with_matrices.md) · [06. Vector Spaces and Subspaces](../06_vector_spaces_and_subspaces/06_vector_spaces_and_subspaces.md)
