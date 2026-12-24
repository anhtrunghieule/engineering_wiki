# Regression Model: Linear Regression with One Variable (C1W1)

This document provides a complete summary of the concepts, mathematical notation, numerical examples, and visualizations from the **Regression Model** (*Linear Regression with One Variable*) section of Course 1, Week 1 (`C1_W1.pdf`).

---

## 1. Problem Setup, Terminology & Notation

Throughout the section, **Housing Price Prediction** is used as the running example with a dataset of $m = 47$ houses:

| Notation | Term | Meaning & Example in `C1_W1` |
| :--- | :--- | :--- |
| **Training Set** | Training dataset | The dataset used to train the model. |
| **$x$** | Input variable (**feature**) | Input feature; in the housing example, **house size** in $\text{feet}^2$. |
| **$y$** | Output variable (**target**) | Target value to predict; in the housing example, **house price** in $\$1000\text{'s}$. |
| **$m$** | Number of training examples | Total number of examples in the training set (e.g., $m = 47$). |
| **$(x, y)$** | A single training example | A pair consisting of one input feature and its corresponding target output. |
| **$(x^{(i)}, y^{(i)})$** | The $i^{\text{th}}$ training example | The superscript $(i)$ is an **index** (1st, 2nd, 3rd, ...), **not an exponent** (e.g., $x^{(2)} \neq x^2$). |
| **$\hat{y}$** (*y-hat*) | **Prediction** | The estimated value of $y$ produced by the model $f$. |

### Sample Training Data (Housing Prices)
* $(x^{(1)}, y^{(1)}) = (2104, 400)$ (some slides show $460$)
* $(x^{(2)}, y^{(2)}) = (1416, 232)$
* $(x^{(3)}, y^{(3)}) = (1534, 315)$
* $(x^{(4)}, y^{(4)}) = (852, 178)$
* $\dots$
* $(x^{(47)}, y^{(47)}) = (3210, 870)$

---

## 2. Linear Regression Model Representation

### How the Model Works
1. The **Training set** (containing input *features* $x$ and output *targets* $y$) is fed into a **Learning algorithm**.
2. The learning algorithm produces a function **$f$** (historically called a *hypothesis*, now simply referred to as the **function** or **model**).
3. Given a new input $x$ (house size), the function $f$ outputs a prediction $\hat{y}$ (estimated house price).

![Flow from training set to learning algorithm to model f, which maps a new input x to a prediction y-hat](img/model_pipeline.png)

### Univariate Linear Regression
The model represents the relationship between $x$ and $y$ using a straight line:

$$\hat{y} = f_{w,b}(x) = wx + b$$

* **$w$ and $b$** are the **parameters** (coefficients/weights) of the model:
  * **$w$** (*slope*): Controls the steepness/angle of the line.
  * **$b$** (*y-intercept*): Controls where the line crosses the vertical $y$-axis.

### Examples of Parameter Effects $(w, b)$
* **$w = 0, \, b = 1.5$**: $f(x) = 0 \cdot x + 1.5 = 1.5 \implies$ A horizontal line at $\hat{y} = 1.5$.
* **$w = 0.5, \, b = 0$**: $f(x) = 0.5x \implies$ A line passing through the origin $(0, 0)$ with slope $0.5$.
* **$w = 0.5, \, b = 1$**: $f(x) = 0.5x + 1 \implies$ A line crossing the $y$-axis at $b = 1$ with slope $0.5$.
* **Housing price example**: With $w = 0.06, \, b = 50$, the model $f_{w,b}(x) = 0.06x + 50$ produces a line that sits below most of the actual housing price data points.

![Three lines showing how w sets the slope and b sets the y-intercept](img/parameter_effects.png)

---

## 3. Cost Function (Squared Error Cost Function)

To measure how well the line $f_{w,b}(x)$ fits the training data, we compute the **Squared Error Cost Function**:

$$J(w,b) = \frac{1}{2m} \sum_{i=1}^{m} \left(\hat{y}^{(i)} - y^{(i)}\right)^2 = \frac{1}{2m} \sum_{i=1}^{m} \left(f_{w,b}(x^{(i)}) - y^{(i)}\right)^2$$

* **Error term**: $\hat{y}^{(i)} - y^{(i)}$ is the difference between the predicted value and the actual target value for the $i^{\text{th}}$ training example.
* **Purpose of the $\frac{1}{2m}$ factor**:
  * Dividing by $m$ computes the average squared error per example so the cost does not grow arbitrarily with dataset size.
  * The extra factor of $\frac{1}{2}$ is included by convention to simplify derivative calculations in optimization (such as Gradient Descent).
* **Objective**: Find parameters $(w, b)$ that **minimize $J(w,b)$**, making $\hat{y}^{(i)}$ as close as possible to $y^{(i)}$ across all training examples $(x^{(i)}, y^{(i)})$.

![Vertical errors between five housing examples and the line f(x) = 0.06x + 50](img/squared_error_residuals.png)

---

## 4. Cost Function Intuition & Visualization

### Simplified Case ($b = 0$)
When $b = 0$ is fixed, the model depends only on the single parameter $w$:

$$f_w(x) = wx \qquad \text{and} \qquad J(w) = \frac{1}{2m} \sum_{i=1}^{m} \left(wx^{(i)} - y^{(i)}\right)^2$$

* **Distinguishing the two functions**:
  * For a fixed $w$, $f_w(x)$ is a **function of the input $x$**.
  * $J(w)$ is a **function of the parameter $w$**.

#### Worked Example with $m = 3$ Data Points: $(1, 1), (2, 2), (3, 3)$
| Value of $w$ | Prediction line $f_w(x)$ | Computation $J(w) = \frac{1}{2 \cdot 3}\sum (wx^{(i)} - y^{(i)})^2$ | Result $J(w)$ |
| :--- | :--- | :--- | :--- |
| **$w = 1$** | $f(1)=1, f(2)=2, f(3)=3$ | $\frac{1}{6}\left[(1-1)^2 + (2-2)^2 + (3-3)^2\right]$ | **$0$** (minimum) |
| **$w = 0.5$** | $f(1)=0.5, f(2)=1, f(3)=1.5$ | $\frac{1}{6}\left[(0.5-1)^2 + (1-2)^2 + (1.5-3)^2\right] = \frac{3.5}{6}$ | **$\approx 0.58$** |
| **$w = 0$** | $f(1)=0, f(2)=0, f(3)=0$ | $\frac{1}{6}\left[(0-1)^2 + (0-2)^2 + (0-3)^2\right] = \frac{14}{6}$ | **$\approx 2.33$** |
| **$w = -0.5$** | $f(x) = -0.5x$ | $\frac{1}{6}\left[(-0.5-1)^2 + (-1-2)^2 + (-1.5-3)^2\right]$ | **$5.25$** |

Plotting $J(w)$ against $w$ yields a **U-shaped (parabolic) curve** with a single minimum at $w = 1$ ($J(1) = 0$).

![Lines for w = 1, 0.5, 0 and -0.5 beside the matching points on the parabola J(w)](img/cost_vs_w.png)

---

### Full Case ($w$ and $b$) — 3D Surface & Contour Plots
When both $w$ and $b$ are included:
* **3D Surface Plot**: Plotting $J(w,b)$ against $w$ and $b$ produces a **bowl-shaped (convex) 3D surface** with a single global minimum at the bottom.
* **Contour Plot**:
  * Explained via an analogy to **topographic contour lines on Mount Fuji**, where each closed loop connects points of equal elevation.
  * In the $(w, b)$ parameter space, a contour plot is a **2D top-down view** of the 3D bowl using concentric oval/elliptical rings.
  * Every point $(w, b)$ on the same ring has the **exact same cost $J(w,b)$**.
  * **The center of the concentric ovals** corresponds to the pair $(w, b)$ that achieves the **minimum cost $J(w,b)$**.

![The cost function J(w, b) as a 3D bowl and as a contour plot with the same rings](img/cost_surface_and_contour.png)
* **Visualizing the connection between $f_{w,b}(x)$ and $J(w,b)$**:
  * Points $(w, b)$ far from the center of the contour ovals (such as $w \approx -0.15, b \approx 800$ or $w = 0, b \approx 360$) correspond to lines $f_{w,b}(x)$ that fit the housing data poorly and sit high up on the 3D cost surface.
  * Choosing $(w, b)$ at the center of the concentric ovals (around $w \approx 0.13, b \approx 71$) yields a line $f_{w,b}(x)$ that closely fits the housing data and minimizes $J(w,b)$.

![Three (w, b) choices shown as lines over simulated housing data and as points on the contour plot](img/line_and_contour_points.png)

---

## Summary

The **Regression Model** section introduces **univariate linear regression** $f_{w,b}(x) = wx + b$ to predict continuous values (such as house prices from square footage) along with standard notation $(x, y, m, (x^{(i)}, y^{(i)}), \hat{y})$. Model fit is measured by the **squared error cost function** $J(w,b)$—a convex function taking the shape of a parabola (when $b=0$) or a 3D bowl / 2D concentric contour plot (when varying both $w$ and $b$)—reducing training to finding the parameters $(w, b)$ at the minimum center of $J(w,b)$.
