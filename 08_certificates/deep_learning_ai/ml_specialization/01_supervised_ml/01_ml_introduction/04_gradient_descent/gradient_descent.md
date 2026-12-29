# Train the Model with Gradient Descent — C1W1

This document summarizes all concepts, mathematical formulas, geometric intuition, implementation details, and visualizations from the **Train the model with gradient descent** section of Course 1, Week 1 (`C1_W1.pdf`).

*Figures: cropped from the `C1_W1.pdf` slides, © DeepLearning.AI, licensed under [CC BY-SA 2.0](https://creativecommons.org/licenses/by-sa/2.0/legalcode).*

---

## 1. Objective & Gradient Descent Outline

**Gradient Descent** is an iterative optimization algorithm used to minimize any cost function $J(w,b)$ — not only for linear regression, but also for many other models (including functions with multiple parameters $w_1, w_2, \dots, w_n, b$).

* **Objective**: Find parameters $w, b$ such that $\min_{w, b} J(w, b)$.
* **3-Step Outline**:
  1. Start with some initial guesses for $w, b$ (commonly $w = 0, \, b = 0$).
  2. Keep changing $w, b$ to reduce $J(w, b)$.
  3. Repeat until the algorithm settles at or near a minimum (converges).

### Note on Local Minima in Non-Convex Functions
* For complex cost functions with multiple valleys (**non-convex** functions), slightly changing the starting point can cause gradient descent to take two different paths and converge to different **local minima**.

![Two gradient descent paths from nearby starting points on a non-convex surface, ending in different local minima](img/local_minima_paths.png)

---

## 2. Update Rule & Simultaneous Update

### Update Rule
Repeat until convergence:

$$w = w - \alpha \frac{\partial}{\partial w} J(w,b)$$

$$b = b - \alpha \frac{\partial}{\partial b} J(w,b)$$

* **Assignment (`=`) vs. Truth Assertion (`==`)**: The `=` symbol in the update equations denotes **assignment** (computing the right-hand side and storing it back into the variable), not a mathematical equality assertion (like `a == c`).
* **$\alpha$ (alpha)**: The **learning rate** — a positive number that controls how big a step is taken downhill.
* **$\frac{\partial}{\partial w} J(w,b)$ and $\frac{\partial}{\partial b} J(w,b)$**: The **partial derivatives** of the cost function with respect to $w$ and $b$, indicating the slope and direction to move to reduce $J(w,b)$.

### Simultaneous Update
When implementing gradient descent, both $w$ and $b$ must be updated **simultaneously** using their current values before either variable is overwritten:

**Correct Implementation (Simultaneous Update):**
```python
tmp_w = w - alpha * dJ_dw
tmp_b = b - alpha * dJ_db
w = tmp_w
b = tmp_b
```

**Incorrect Implementation:**
```python
tmp_w = w - alpha * dJ_dw
w = tmp_w
tmp_b = b - alpha * dJ_db  # Bug: uses the new w instead of current w
b = tmp_b
```

In the incorrect implementation, assigning `w = tmp_w` early causes `tmp_b` to be computed using the updated `w` instead of the `w` from the current step.

![Update rule, assignment versus truth assertion, and correct versus incorrect simultaneous update](img/simultaneous_update.png)

---

## 3. Gradient Descent Intuition

Consider the simplified 1-parameter case (fixing $b = 0$):

$$w = w - \alpha \frac{d}{dw} J(w)$$

* **Positive Slope ($\frac{d}{dw} J(w) > 0$)**:
  * The current $w$ is to the **right** of the minimum.
  * Subtracting $\alpha \cdot (\text{positive number})$ **decreases $w$**, moving it left toward the minimum.
* **Negative Slope ($\frac{d}{dw} J(w) < 0$)**:
  * The current $w$ is to the **left** of the minimum.
  * Subtracting $\alpha \cdot (\text{negative number})$ **increases $w$**, moving it right toward the minimum.

![A positive slope moves w left and a negative slope moves w right, both toward the minimum of J(w)](img/derivative_sign_intuition.png)
* **At a Local Minimum ($\frac{d}{dw} J(w) = 0$)**:
  * The tangent line is horizontal with slope $0$, so $w = w - \alpha \cdot 0 = w$, meaning $w$ stops changing and the algorithm has converged.

![At a local minimum the slope is 0, so the update leaves w unchanged](img/zero_slope_at_local_minimum.png)

---

## 4. Learning Rate ($\alpha$) & Convergence

Choosing the value of $\alpha$ directly controls how gradient descent behaves:

| Choice of $\alpha$ | Gradient Descent Behavior |
| :--- | :--- |
| **$\alpha$ too small** | Gradient descent takes tiny steps and may be **very slow** to reach the minimum. |
| **$\alpha$ too large** | Gradient descent may **overshoot** the minimum, **fail to converge**, or even **diverge** (the cost increases instead of decreasing). |
| **Fixed $\alpha$ near a minimum** | Even with a **fixed $\alpha$**, as gradient descent approaches a local minimum, the **derivative $\frac{d}{dw}J(w)$ becomes smaller** (the slope flattens). Consequently, the update step $\alpha \frac{d}{dw}J(w)$ automatically becomes smaller, allowing the algorithm to settle at the minimum without needing to decrease $\alpha$. |

![A small learning rate takes many tiny steps; a large one overshoots and moves away from the minimum](img/learning_rate_small_vs_large.png)

![With a fixed learning rate, steps shrink as the slope flattens near the minimum](img/fixed_learning_rate_steps.png)

---

## 5. Gradient Descent for Linear Regression

Applying calculus to the squared error cost function $J(w,b) = \frac{1}{2m} \sum_{i=1}^{m} (f_{w,b}(x^{(i)}) - y^{(i)})^2$ with $f_{w,b}(x^{(i)}) = wx^{(i)} + b$ gives the exact partial derivatives:

$$\frac{\partial}{\partial w} J(w,b) = \frac{1}{m} \sum_{i=1}^{m} \left(f_{w,b}(x^{(i)}) - y^{(i)}\right) x^{(i)}$$

$$\frac{\partial}{\partial b} J(w,b) = \frac{1}{m} \sum_{i=1}^{m} \left(f_{w,b}(x^{(i)}) - y^{(i)}\right)$$

Substituting these into the simultaneous update rule (repeat until convergence):

$$w = w - \alpha \frac{1}{m} \sum_{i=1}^{m} \left(f_{w,b}(x^{(i)}) - y^{(i)}\right) x^{(i)}$$

$$b = b - \alpha \frac{1}{m} \sum_{i=1}^{m} \left(f_{w,b}(x^{(i)}) - y^{(i)}\right)$$

### Key Properties
1. **Convex Cost Function — No Local Minima Trap**:
   * Unlike functions with multiple valleys, the squared error cost function for linear regression is **bowl-shaped (convex)** and has a **single global minimum**.

   ![Bowl-shaped squared error cost surface with a single global minimum](img/convex_cost_surface.png)

   * When applied to the housing price dataset ($m = 47$), the fitted line $f_{w,b}(x)$ gradually rotates and shifts to match the data points while $(w, b)$ moves down the 3D surface and contour rings toward the center (for example, Cost steadily decreases across iterations: `77237` $\to$ `45401` $\to$ `29109` $\to$ `19076` $\to$ `13318` $\to$ `9460` $\to$ `5729` $\to$ `3559` $\to$ `2311`).

   ![Fitted lines, contour plot and 3D surface over successive gradient descent steps, with cost falling from 77237 to 2311](img/running_gradient_descent.png)

2. **"Batch" Gradient Descent**:
   * This algorithm is called **Batch Gradient Descent** because **each step uses all $m$ training examples** (summing from $i = 1$ to $m$) rather than subsets of the training data.

   ![Batch gradient descent sums over all 47 training examples at each step](img/batch_gradient_descent.png)

---

## Summary

**Gradient Descent** trains a linear regression model by initializing $(w, b)$ and repeatedly performing **simultaneous updates** in the opposite direction of the partial derivatives of $J(w,b)$ scaled by the learning rate $\alpha$. Choosing an appropriate $\alpha$ ensures steady progress without being overly slow or diverging; even with a fixed $\alpha$, step sizes naturally shrink near the minimum as the slope flattens. Because the squared error cost function for linear regression is convex, **Batch Gradient Descent** (which uses all $m$ training examples per step) converges to the unique global minimum.
