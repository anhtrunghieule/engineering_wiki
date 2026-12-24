---
title: "01. Problem Set: The Geometry of Linear Equations"
date: 2026-12-23
tags: [linear-algebra, mit-18-06, problem-set]
---

# 01. Problem Set: The Geometry of Linear Equations

Convention: a vector written $(1,2,3)$ in the text is a column vector. Try each problem before you open the [solutions](#solutions). Theory: [01. The Geometry of Linear Equations](01_geometry_of_linear_equations.md).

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

## Solutions

**1.** $3u-2v=(3,12,-6)-(4,-2,10)=(-1,14,-16)$.

**2.** $\lVert v\rVert=\sqrt{4+9+36}=7$. Unit vector: $(2/7,-3/7,6/7)$.

**3.** Rows: $(1\cdot2+3\cdot1,\ 2\cdot2-1\cdot1,\ 0\cdot2+4\cdot1)=(5,3,4)$. Columns: $2(1,2,0)+1(3,-1,4)=(5,3,4)$.

**4.** The dot product is $2-2+4=4$ and both lengths are $3$, so $\cos\theta=4/9$.

**5.** $4+2k-6=0$ gives $k=1$.

**6.** From the second equation $y=3x-1$. Then $x+6x-2=5$, so $x=1,\ y=2$. Row picture: two lines crossing at $(1,2)$. Column picture: $1(1,3)+2(2,-1)=(5,1)$. ✓

**7.** Solve $c+3d=7,\ 2c+d=4$. Substituting $d=4-2c$: $c+12-6c=7$, so $c=1,\ d=2$. Check: $(1,2)+2(3,1)=(7,4)$. ✓

**8.** Row 2 of the matrix is twice row 1, so consistency needs $b_2=6$. (a) $b_2=6$: infinitely many. (b) Any $b_2\ne6$: none. Column picture: both columns lie on the line through $(1,2)$, and $b=(3,b_2)$ is on that line only if $b_2=6$.

**9.** (a) A line, since the second vector is twice the first. (b) A plane, the set of vectors $(a,b,b)$. (c) All of $\mathbb{R}^3$: $(0,1,1)-(0,0,1)=(0,1,0)$, so all three coordinate vectors can be produced.

**10.** Column 3 $=2(1,2,3)+1(0,1,1)=(2,5,7)$. So $2a_1+a_2-a_3=0$, and $A$ is singular.

**11.** $x_1=1,\ x_2=3+x_1=4,\ x_3=5+x_2=9$. So $x=(1,4,9)$: sums of consecutive odd numbers are squares.

**12.** Adding the three equations $x_1-x_3=b_1,\ x_2-x_1=b_2,\ x_3-x_2=b_3$ gives $0=b_1+b_2+b_3$. For $b=(1,2,-3)$ the sum is $0$. Let $x_3=t$: $x_1=1+t,\ x_2=2+x_1=3+t$. Third equation: $t-(3+t)=-3$ ✓. All solutions: $(1,3,0)+t(1,1,1)$.

**13.** The left side of equation 3 is the sum of the left sides of equations 1 and 2, so $c=5$ is required. Subtracting equation 1 from equation 2 gives $y=1$, then $x+z=1$. The common points form the line $(1,1,0)+t(-1,0,1)$.

**14.** Expand: $\lVert v\pm w\rVert^2=\lVert v\rVert^2\pm2v\cdot w+\lVert w\rVert^2$. Adding the two cancels the cross terms. In a parallelogram, the sum of the squared diagonals equals the sum of the squares of the four sides.

**15.** Let $z=x+t(y-x)$ for any real $t$. Then $Az=Ax+t(Ay-Ax)=b+t(b-b)=b$. Since $y-x\ne0$, different $t$ give different solutions: the whole line through $x$ and $y$.

Related: [01. The Geometry of Linear Equations](01_geometry_of_linear_equations.md)
