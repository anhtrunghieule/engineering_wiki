# Vectors in Linear Algebra: Foundations, Operations, and Parametric Lines

The **Vectors** section of Linear Algebra builds the bridge between everyday geometric intuition and the algebraic machinery needed for higher-dimensional mathematics. It covers seven core areas—vector fundamentals, real coordinate spaces, vector addition, scalar multiplication, worked examples, unit vector notation, and parametric representations of lines—showing how simple arrows in two dimensions generalize seamlessly into ordered lists of numbers that operate in three, four, fifty, or $n$ dimensions.

---

## 1. What Is a Vector? Magnitude, Direction, and Notation

Understanding vectors begins by distinguishing quantities that carry directional information from plain numbers. A **scalar** is defined as a quantity that specifies only **magnitude** (size), whereas a **vector** is a quantity that specifies both **magnitude** and **direction**.

A classic physical contrast illustrates this difference clearly:

*   **Speed (Scalar)**: Knowing that an object is moving at $5\text{ mph}$ tells you only how fast it is traveling, with no information about where it is headed.
*   **Velocity (Vector)**: Knowing that an object is moving at $5\text{ mph}$ due east combines a magnitude ($5\text{ mph}$) with a direction (east), making it a vector quantity.

### Visual Representation and Position Independence

In two dimensions, a vector is visualized as an arrow. The **length** of the arrow represents the vector's magnitude (for instance, $5$ units representing $5\text{ mph}$), and the **orientation** of the arrow indicates its direction (for example, pointing right along the horizontal axis for east, with west, north, and south aligned to the remaining coordinate directions).

A crucial property of vectors is **position independence**: a vector is defined solely by its magnitude and direction, not by where it starts. Two arrows of length $5$ pointing due east—even if drawn at completely different locations on a plane—represent the exact same vector.

### Mathematical and Column Vector Notation

Drawing arrows repeatedly is impractical for solving problems, so linear algebra relies on compact symbolic and coordinate notations. Textbooks typically denote a vector with a lowercase bold letter such as $\mathbf{a}$, while handwritten work places a small arrow on top, such as $\vec{a}$.

To express a vector's components numerically in two dimensions, we record how far it moves horizontally first and vertically second. The velocity vector of $5\text{ mph}$ east, which moves $5$ units in the positive horizontal direction and $0$ units vertically, is written as an ordered pair $(5, 0)$ or, more commonly in linear algebra, as a **column vector**:

$$\begin{bmatrix} 5 \\ 0 \end{bmatrix}$$

When a vector moves along both axes, the same convention applies. Consider the vector $\vec{a}$ that moves $3$ units horizontally and $4$ units vertically:

$$\vec{a} = \begin{bmatrix} 3 \\ 4 \end{bmatrix}$$

Because the horizontal and vertical displacements form the legs of a right triangle, the **Pythagorean theorem** gives the true length (magnitude) of $\vec{a}$ as $\sqrt{3^2 + 4^2} = \sqrt{25} = 5$, recognizing the classic $3\text{-}4\text{-}5$ right triangle.

![The vector (5, 0) points east with length 5; the vector (3, 4) is the hypotenuse of a 3-4-5 right triangle](img/01_components_and_magnitude.svg)

> **Why Coordinate Notation Matters**: While humans cannot easily visualize four, five, or twenty spatial dimensions, column vector notation extends without effort. Listing $4$, $5$, or $20$ components in a column lets us compute in higher dimensions even when drawing arrows is impossible.

---

## 2. Real Coordinate Spaces ($\mathbb{R}^2$, $\mathbb{R}^3$, and $\mathbb{R}^n$)

Once vectors are written as ordered lists of numbers, it becomes natural to name the entire collection of all possible vectors of a given dimension. This collection is denoted using a blackboard bold $\mathbb{R}$ (or bold $\mathbf{R}$) with a superscript indicating the dimension.

### Decoding $\mathbb{R}^2$ and Tuples

The symbol $\mathbb{R}^2$ denotes the **two-dimensional real coordinate space**—the set of all possible **real-valued 2-tuples**. Breaking down that phrase clarifies every piece of the definition:

*   A **tuple** is an **ordered list** of numbers. Order matters: $\begin{bmatrix} 3 \\ 4 \end{bmatrix}$ and $\begin{bmatrix} 4 \\ 3 \end{bmatrix}$ are distinct vectors because the first moves $3$ horizontally and $4$ vertically, while the second moves $4$ horizontally and $3$ vertically.
*   **Real-valued** means every component in the list is a real number, with no imaginary parts.

Visually, $\mathbb{R}^2$ corresponds to every point and vector on the familiar two-dimensional coordinate plane (whereas $\mathbb{R}^1$ corresponds to points along a single number line). Examples of members of $\mathbb{R}^2$ include $\begin{bmatrix} 3 \\ 4 \end{bmatrix}$, $\begin{bmatrix} 4 \\ 3 \end{bmatrix}$, $\begin{bmatrix} -3 \\ -4 \end{bmatrix}$, and the zero vector $\begin{bmatrix} 0 \\ 0 \end{bmatrix}$, which has zero magnitude and an indeterminate direction.

### Extending to $\mathbb{R}^3$ and $\mathbb{R}^n$

Replacing the superscript $2$ with $3$ gives $\mathbb{R}^3$, the **three-dimensional real coordinate space** consisting of all real-valued 3-tuples. For example, a vector $\vec{b} = \begin{bmatrix} -1 \\ 5 \\ 3 \end{bmatrix}$ is a member of $\mathbb{R}^3$ (written $\vec{b} \in \mathbb{R}^3$).

The table below contrasts valid members of $\mathbb{R}^3$ with expressions that do not belong to $\mathbb{R}^3$, illustrating the two strict requirements of dimension and real-valued components.

| Vector / Tuple | Member of $\mathbb{R}^3$? | Reason |
| :--- | :--- | :--- |
| $\begin{bmatrix} -1 \\ 5 \\ 3 \end{bmatrix}$ | Yes | Ordered list of $3$ real numbers (3-tuple) |
| $\begin{bmatrix} 3 \\ 4 \end{bmatrix}$ | No | Belongs to $\mathbb{R}^2$ (a 2-tuple, not a 3-tuple) |
| $\begin{bmatrix} i \\ 0 \\ 1 \end{bmatrix}$ | No | Contains an imaginary component ($i$), so it is not real-valued |

In general, $\mathbb{R}^n$ denotes the **$n$-dimensional real coordinate space**, the set of all real-valued $n$-tuples. Although we can plot $\mathbb{R}^2$ on paper and visualize $\mathbb{R}^3$ in physical space, linear algebra uses $\mathbb{R}^n$ to reason mathematically in $4, 5, 6, 7, 20$, or $100$ dimensions.

---

## 3. Core Vector Operations: Addition, Scalar Multiplication, and Subtraction

This section covers the three fundamental algebraic operations on vectors—addition, scalar multiplication, and subtraction—and connects each one to a clear geometric picture.

### Standard Position vs. Arbitrary Starting Points

Before comparing operations visually, it helps to distinguish between a vector's **standard position** and arbitrary placements. Putting a vector in **standard position** means placing its tail (initial point) at the origin $(0, 0)$ so its head lands at the coordinates given by its components. However, a vector in $\mathbb{R}^2$ with components $\begin{bmatrix} a_1 \\ a_2 \end{bmatrix}$ can start at *any* point $(x_1, x_2)$ and end at $(x_1 + a_1, x_2 + a_2)$. For instance, drawing $\mathbf{a} = \begin{bmatrix} -1 \\ 2 \end{bmatrix}$ starting from $(-4, 4)$ ends at $(-5, 6)$, while starting from $(4, 6)$ ends at $(3, 8)$; both are equally valid representations of $\mathbf{a}$.

![The vector (-1, 2) drawn from the origin, from (-4, 4) and from (4, 6)](img/02_position_independence.svg)

### Vector Addition: Component-Wise and Head-to-Tail

Algebraically, two vectors of the same dimension are added by summing their corresponding components. For example, given $\vec{a} = \begin{bmatrix} 6 \\ -2 \end{bmatrix} \in \mathbb{R}^2$ and $\vec{b} = \begin{bmatrix} -4 \\ 4 \end{bmatrix} \in \mathbb{R}^2$, their sum is:

$$\vec{a} + \vec{b} = \begin{bmatrix} 6 + (-4) \\ -2 + 4 \end{bmatrix} = \begin{bmatrix} 2 \\ 2 \end{bmatrix}$$

Graphically, this sum corresponds to the **head-to-tail method**:

1.  Draw the first vector $\vec{a}$ (for example, starting at the origin and ending at $(6, -2)$).
2.  Place the tail of the second vector $\vec{b}$ at the head of $\vec{a}$ (moving $-4$ horizontally and $+4$ vertically from $(6, -2)$).
3.  Draw the resultant vector from the tail of $\vec{a}$ to the head of $\vec{b}$, which lands at $(2, 2)$.

Vector addition is **commutative** ($\vec{a} + \vec{b} = \vec{b} + \vec{a}$). Algebraically, $\begin{bmatrix} -4 + 6 \\ 4 + (-2) \end{bmatrix} = \begin{bmatrix} 2 \\ 2 \end{bmatrix}$. Graphically, starting with $\vec{b}$ and placing $\vec{a}$'s tail at $\vec{b}$'s head reaches the exact same net displacement $\begin{bmatrix} 2 \\ 2 \end{bmatrix}$. Another example reinforces this with $\mathbf{a} = \begin{bmatrix} -1 \\ 2 \end{bmatrix}$ and $\mathbf{b} = \begin{bmatrix} 3 \\ 1 \end{bmatrix}$, where $\mathbf{a} + \mathbf{b} = \begin{bmatrix} 2 \\ 3 \end{bmatrix}$ both algebraically and head-to-tail.

![Head-to-tail addition of a = (6, -2) and b = (-4, 4) in both orders reaches (2, 2)](img/03_vector_addition.svg)

### Scalar Multiplication: Scaling and Flipping

Multiplying a vector by a scalar $c$ means multiplying every component of the vector by $c$. The term *scalar* reflects its geometric role: it **scales** the vector's magnitude.

*   **Positive Scalar ($c > 0$)**: Keeps the **same direction** and multiplies the magnitude by $c$. For $\vec{a} = \begin{bmatrix} 2 \\ 1 \end{bmatrix}$, multiplying by $3$ gives $3\vec{a} = \begin{bmatrix} 6 \\ 3 \end{bmatrix}$, which points in the same direction as $\vec{a}$ but is $3$ times as long. Similarly, for $\mathbf{v} = \begin{bmatrix} 1 \\ 2 \end{bmatrix}$, $2\mathbf{v} = \begin{bmatrix} 2 \\ 4 \end{bmatrix}$ is twice as long and **collinear** with $\mathbf{v}$ when drawn in standard position.
*   **Negative Scalar ($c = -1$)**: Preserves the magnitude but **flips the direction** to the exact opposite direction—just as multiplying $5$ by $-1$ on a number line yields $-5$. Thus, $(-1)\vec{a} = \begin{bmatrix} -2 \\ -1 \end{bmatrix}$, and for $\mathbf{x} = \begin{bmatrix} 2 \\ 3 \end{bmatrix}$, $-\mathbf{x} = \begin{bmatrix} -2 \\ -3 \end{bmatrix}$ is parallel to $\mathbf{x}$ with equal length but opposite orientation.
*   **Negative Scalar ($c < 0, |c| \neq 1$)**: Combines scaling and flipping. For $\vec{a} = \begin{bmatrix} 2 \\ 1 \end{bmatrix}$, $-2\vec{a} = \begin{bmatrix} -4 \\ -2 \end{bmatrix}$ flips the direction and doubles the length. For $\mathbf{v} = \begin{bmatrix} 1 \\ 2 \end{bmatrix}$, $-4\mathbf{v} = \begin{bmatrix} -4 \\ -8 \end{bmatrix}$ lies along the same line in the opposite direction with $4$ times the length.

![Scalar multiples of a = (2, 1): 3a, -a and -2a all lie on the same line through the origin](img/04_scalar_multiplication.svg)

### Vector Subtraction

Vector subtraction is built directly from scalar multiplication and addition:

$$\mathbf{x} - \mathbf{y} = \mathbf{x} + (-1)\mathbf{y}$$

Two cases illustrate how subtraction behaves algebraically and geometrically:

1.  **Collinear vectors**: For $\mathbf{x} = \begin{bmatrix} 2 \\ 4 \end{bmatrix}$ and $\mathbf{y} = \begin{bmatrix} -1 \\ -2 \end{bmatrix}$, adding $-\mathbf{y} = \begin{bmatrix} 1 \\ 2 \end{bmatrix}$ gives $\mathbf{x} - \mathbf{y} = \begin{bmatrix} 3 \\ 6 \end{bmatrix}$.
2.  **Non-collinear vectors**: For $\mathbf{x} = \begin{bmatrix} 2 \\ 3 \end{bmatrix}$ and $\mathbf{y} = \begin{bmatrix} -4 \\ -2 \end{bmatrix}$, subtracting component-wise gives $\mathbf{x} - \mathbf{y} = \begin{bmatrix} 2 - (-4) \\ 3 - (-2) \end{bmatrix} = \begin{bmatrix} 6 \\ 5 \end{bmatrix}$.

Geometrically, when $\mathbf{x}$ and $\mathbf{y}$ are drawn in standard position, $\mathbf{x} - \mathbf{y}$ is the vector connecting the **head of $\mathbf{y}$ to the head of $\mathbf{x}$**. This mirrors scalar arithmetic: just as $7 - 5 = 2$ means $5 + 2 = 7$, the vector equation $\mathbf{y} + (\mathbf{x} - \mathbf{y}) = \mathbf{x}$ means $\mathbf{x} - \mathbf{y}$ is the displacement needed to get from $\mathbf{y}$ to $\mathbf{x}$. Reversing the order gives $\mathbf{y} - \mathbf{x} = \begin{bmatrix} -6 \\ -5 \end{bmatrix} = -(\mathbf{x} - \mathbf{y})$, which has the exact same length but points in the opposite direction.

![For x = (2, 3) and y = (-4, -2), x - y = (6, 5) joins the head of y to the head of x and equals x + (-y)](img/05_vector_subtraction.svg)

### Extending Operations to $\mathbb{R}^4$

Because vector addition and scalar multiplication operate component by component, they generalize to spaces we cannot graph. For an example in $\mathbb{R}^4$, given $\mathbf{a} = \begin{bmatrix} 0 \\ -1 \\ 2 \\ 3 \end{bmatrix}$ and $\mathbf{b} = \begin{bmatrix} 4 \\ -2 \\ 0 \\ 5 \end{bmatrix}$, computing $4\mathbf{a} - 2\mathbf{b}$ proceeds identically:

$$4\mathbf{a} - 2\mathbf{b} = 4\begin{bmatrix} 0 \\ -1 \\ 2 \\ 3 \end{bmatrix} - 2\begin{bmatrix} 4 \\ -2 \\ 0 \\ 5 \end{bmatrix} = \begin{bmatrix} 0 \\ -4 \\ 8 \\ 12 \end{bmatrix} - \begin{bmatrix} 8 \\ -4 \\ 0 \\ 10 \end{bmatrix} = \begin{bmatrix} -8 \\ 0 \\ 8 \\ 2 \end{bmatrix}$$

---

## 4. Unit Vector Notation ($\hat{\imath}$, $\hat{\jmath}$, and $\hat{k}$)

Combining vector addition and scalar multiplication leads to an alternative way to write vectors: **unit vector notation**. A **unit vector** is defined for each coordinate direction, denoted with a hat rather than an arrow.

In two dimensions ($\mathbb{R}^2$), the two standard unit vectors are:

$$\hat{\imath} = \begin{bmatrix} 1 \\ 0 \end{bmatrix}, \qquad \hat{\jmath} = \begin{bmatrix} 0 \\ 1 \end{bmatrix}$$

Here, $\hat{\imath}$ moves $1$ unit in the positive horizontal direction and $0$ vertically, while $\hat{\jmath}$ moves $1$ unit in the positive vertical direction and $0$ horizontally. When moving into three dimensions ($\mathbb{R}^3$), a third unit vector $\hat{k}$ is introduced for the third coordinate axis.

Any vector in $\mathbb{R}^2$ can be written as a sum of scaled versions of $\hat{\imath}$ and $\hat{\jmath}$. For example, the vector $\mathbf{v} = \begin{bmatrix} 2 \\ 3 \end{bmatrix}$ is the sum of a horizontal vector $2\hat{\imath}$ (length $2$) and a vertical vector $3\hat{\jmath}$ (length $3$):

$$\mathbf{v} = \begin{bmatrix} 2 \\ 3 \end{bmatrix} = (2, 3) = 2\hat{\imath} + 3\hat{\jmath}$$

![The unit vectors i-hat and j-hat, and v = (2, 3) built head-to-tail from 2 i-hat and 3 j-hat](img/06_unit_vectors.svg)

Placed head-to-tail, $2\hat{\imath}$ and $3\hat{\jmath}$ reconstruct $\mathbf{v}$ geometrically. Vector addition in unit vector notation works by combining like unit-vector terms, which is completely equivalent to adding column vector components. Given $\mathbf{v} = 2\hat{\imath} + 3\hat{\jmath}$ and $\mathbf{b} = -1\hat{\imath} + 4\hat{\jmath}$ (i.e., $\begin{bmatrix} -1 \\ 4 \end{bmatrix}$):

$$\mathbf{v} + \mathbf{b} = (2 + (-1))\hat{\imath} + (3 + 4)\hat{\jmath} = \hat{\imath} + 7\hat{\jmath} \quad \Longleftrightarrow \quad \begin{bmatrix} 2 \\ 3 \end{bmatrix} + \begin{bmatrix} -1 \\ 4 \end{bmatrix} = \begin{bmatrix} 1 \\ 7 \end{bmatrix}$$

---

## 5. Parametric Representations of Lines in $\mathbb{R}^2$, $\mathbb{R}^3$, and Beyond

Parametric representations of lines demonstrate why vector notation and sets are worth the abstraction: they provide a unified way to describe lines not only in $\mathbb{R}^2$, where slope-intercept form ($y = mx + b$) already works, but also in $\mathbb{R}^3$ and higher-dimensional spaces where $y = mx + b$ breaks down.

### Position Vectors and Lines Through the Origin

When every vector in a set is drawn in **standard position** (tail at the origin), its head corresponds to a specific coordinate point. Viewed this way, vectors are called **position vectors**.

Consider the vector $\vec{v} = \begin{bmatrix} 2 \\ 1 \end{bmatrix} \in \mathbb{R}^2$ and the set $S$ of all scalar multiples of $\vec{v}$:

$$S = \{c\vec{v} \mid c \in \mathbb{R}\}$$

Testing values such as $c = 2$ (giving $\begin{bmatrix} 4 \\ 2 \end{bmatrix}$), $c = 1.5$ (giving $\begin{bmatrix} 3 \\ 1.5 \end{bmatrix}$), $c = 0.001$, $c = -0.01$, and $c = -10$ produces a collection of collinear position vectors whose heads trace out an entire line passing through the origin with slope $\frac{1}{2}$. In this sense, $\vec{v}$ acts like a direction (or "slope") vector for the line.

### Shifting a Line Off the Origin

To describe a line parallel to $S$ that passes through a point off the origin—such as $(2, 4)$, represented by the position vector $\vec{x} = \begin{bmatrix} 2 \\ 4 \end{bmatrix}$—we add $\vec{x}$ to every vector in $S$. Replacing the scalar label $c$ with the parameter $t$, the shifted line is the set:

$$L = \{\vec{x} + t\vec{v} \mid t \in \mathbb{R}\}$$

For any real number $t$, $t\vec{v}$ lands on the line through the origin, and adding $\vec{x}$ shifts that point onto the parallel line passing through $(2, 4)$.

### Finding a Line Through Two Points in $\mathbb{R}^2$

Given two position vectors $\vec{a} = \begin{bmatrix} 2 \\ 1 \end{bmatrix}$ and $\vec{b} = \begin{bmatrix} 0 \\ 3 \end{bmatrix}$ in $\mathbb{R}^2$, the difference vector $\vec{b} - \vec{a} = \begin{bmatrix} 0 - 2 \\ 3 - 1 \end{bmatrix} = \begin{bmatrix} -2 \\ 2 \end{bmatrix}$ points along the line connecting them. Scaling $\vec{b} - \vec{a}$ by $t \in \mathbb{R}$ gives a line through the origin parallel to the desired line; adding either $\vec{b}$ or $\vec{a}$ shifts it onto the two points:

$$L = \left\{\begin{bmatrix} 0 \\ 3 \end{bmatrix} + t\begin{bmatrix} -2 \\ 2 \end{bmatrix} \,\middle|\, t \in \mathbb{R}\right\}$$

Reading off the horizontal ($x$) and vertical ($y$) components yields the traditional **parametric equations** of the line:

$$x = -2t, \qquad y = 2t + 3$$

![Left: adding x = (2, 4) shifts the line of multiples of v = (2, 1). Right: the line through (2, 1) and (0, 3)](img/07_parametric_lines.svg)

### Why Parametric Form Is Essential in $\mathbb{R}^3$ and $\mathbb{R}^n$

In $\mathbb{R}^2$, a single linear equation in $x$ and $y$ defines a line. In $\mathbb{R}^3$, however, a single linear equation such as $x + y + z = c$ defines a **plane**, not a line. To describe a one-dimensional line or trajectory in three dimensions (such as the straight path of a fly or a projectile), a **parametric representation is the only way**.

The vector set method handles $\mathbb{R}^3$ with no extra effort. Given two points $\vec{P}_1 = \begin{bmatrix} -1 \\ 2 \\ 7 \end{bmatrix}$ and $\vec{P}_2 = \begin{bmatrix} 0 \\ 3 \\ 4 \end{bmatrix}$ in $\mathbb{R}^3$, we first compute the direction vector $\vec{P}_1 - \vec{P}_2$ (either order works because $t$ takes all positive and negative real values):

$$\vec{P}_1 - \vec{P}_2 = \begin{bmatrix} -1 - 0 \\ 2 - 3 \\ 7 - 4 \end{bmatrix} = \begin{bmatrix} -1 \\ -1 \\ 3 \end{bmatrix}$$

Using $\vec{P}_1$ as the starting position vector, the line is:

$$L = \left\{\begin{bmatrix} -1 \\ 2 \\ 7 \end{bmatrix} + t\begin{bmatrix} -1 \\ -1 \\ 3 \end{bmatrix} \,\middle|\, t \in \mathbb{R}\right\}$$

Separating the three components gives the parametric equations of the line in $\mathbb{R}^3$:

$$x = -1 - t, \qquad y = 2 - t, \qquad z = 7 + 3t$$

![The line through P1 = (-1, 2, 7) and P2 = (0, 3, 4) in three dimensions](img/08_line_in_3d.svg)

Because this vector formulation depends only on vector addition and scalar multiplication, it extends without modification to $50$ dimensions or any $\mathbb{R}^n$.

---

## 6. Chapter Summary and Quick Reference

The table below consolidates the core concepts, notations, and formulas covered in the **Vectors** chapter.

| Concept | Notation / Formula | Geometric Meaning |
| :--- | :--- | :--- |
| **Vector** | $\mathbf{a}$, $\vec{a}$, $(a_1, a_2)$, $\begin{bmatrix} a_1 \\ a_2 \end{bmatrix}$ | Quantity with both magnitude and direction; position-independent |
| **Magnitude in $\mathbb{R}^2$** | $\sqrt{a_1^2 + a_2^2}$ | Length of the arrow via the Pythagorean theorem |
| **Real Coordinate Space** | $\mathbb{R}^n$ | Set of all ordered, real-valued $n$-tuples |
| **Vector Addition** | $\begin{bmatrix} a_1 + b_1 \\ a_2 + b_2 \end{bmatrix}$ | Head-to-tail placement; commutative ($\vec{a} + \vec{b} = \vec{b} + \vec{a}$) |
| **Scalar Multiplication** | $c\vec{a} = \begin{bmatrix} ca_1 \\ ca_2 \end{bmatrix}$ | Scales length by $|c|$; $c < 0$ flips to the opposite direction |
| **Vector Subtraction** | $\mathbf{x} - \mathbf{y} = \mathbf{x} + (-1)\mathbf{y}$ | Displacement from the head of $\mathbf{y}$ to the head of $\mathbf{x}$ |
| **Unit Vector Notation** | $a_1\hat{\imath} + a_2\hat{\jmath}$ (with $\hat{k}$ in $\mathbb{R}^3$) | Sum of scaled unit vectors along each coordinate axis |
| **Parametric Line** | $L = \{\vec{P}_1 + t(\vec{P}_1 - \vec{P}_2) \mid t \in \mathbb{R}\}$ | Line through $\vec{P}_1$ and $\vec{P}_2$ in $\mathbb{R}^2$, $\mathbb{R}^3$, or $\mathbb{R}^n$ |

### Key Takeaways

*   **Vectors unify geometry and algebra**: An arrow's length and direction in $\mathbb{R}^2$ or $\mathbb{R}^3$ translate directly into component-wise arithmetic on $n$-tuples, allowing identical operations in $\mathbb{R}^4$, $\mathbb{R}^{50}$, and $\mathbb{R}^n$.
*   **Position independence enables geometric operations**: Because a vector can be shifted freely without changing its identity, we can place vectors head-to-tail to add them or place them in standard position to treat their heads as coordinate points.
*   **Parametric equations generalize lines**: While $y = mx + b$ is restricted to $\mathbb{R}^2$, the vector form $\vec{x} + t\vec{v}$ defines lines cleanly in three dimensions and beyond.
