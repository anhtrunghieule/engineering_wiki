---
title: "01. Solutions: The Geometry of Linear Equations"
date: 2026-12-24
tags: [linear-algebra, mit-18-06, solutions]
---

# 01. Solutions: The Geometry of Linear Equations

Convention: a vector written $(1,2,3)$ in the text is a column vector. Problems: [01. Problem Set](01_problem_set.md). Theory: [01. The Geometry of Linear Equations](01_geometry_of_linear_equations.md).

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

Related: [01. The Geometry of Linear Equations](01_geometry_of_linear_equations.md) · [Problem Set](01_problem_set.md)
