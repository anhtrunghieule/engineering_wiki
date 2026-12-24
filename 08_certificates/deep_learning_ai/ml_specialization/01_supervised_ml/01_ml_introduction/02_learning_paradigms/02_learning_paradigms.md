# Supervised and Unsupervised Learning (C1W1)

## 1. Supervised Learning

* **Core Definition**: The algorithm learns from data that is labeled with the **"right answers"** (each input $x$ is paired with a corresponding target/output label $y$).
* **Two Main Categories of Supervised Learning**:

### A. Regression
* **Goal**: Predict a **number** from **infinitely many possible outputs** (continuous values).
* **Example from C1W1 — Housing Price Prediction**:
  * **Input ($x$)**: House size in $\text{feet}^2$.
  * **Output ($y$)**: Price in $\$1000\text{'s}$.
  * **Model**: Fits a straight line (linear regression) or curve to the data to predict prices for new house sizes (e.g., predicting the price of a $1250\text{ feet}^2$ house).

### B. Classification
* **Goal**: Predict **categories** (classes) from a **small number of possible discrete outputs**.
* **Examples from C1W1**:
  * **Breast Cancer Detection**:
    * Predict whether a tumor is **benign ($0$)** or **malignant ($1$)**, or even multiple malignant types (e.g., benign, malignant type 1, malignant type 2).
    * Can use a single input feature (tumor size in cm) or **two or more inputs** (e.g., tumor size and patient age) separated by a decision boundary.
  * **Spam Filtering**: Classifying emails as spam or not spam.
  * **Diabetes Diagnosis**: Classifying patients as having diabetes or not.

## 2. Unsupervised Learning

* **Core Definition**: Data only comes with inputs $x$, **without output labels $y$**. The algorithm must automatically **find something interesting or discover structure** in unlabeled data.
* **Three Main Types of Unsupervised Learning**:

### A. Clustering
* **Goal**: Group similar data points together into clusters.
* **Examples from C1W1**:
  * **Google News**: Grouping news articles found on the web into sets of articles about the same story.
  * **DNA Microarray Analysis**: Grouping genes (rows) and individuals (columns) with similar expression patterns.
  * **Customer Segmentation**: Automatically discovering market segments in customer data (e.g., grouping learners by their growing skills and knowledge).

### B. Anomaly Detection
* **Goal**: Find unusual data points in a dataset.

### C. Dimensionality Reduction
* **Goal**: Compress data using fewer numbers while preserving important information.

## 3. Comparison: Supervised vs. Unsupervised Learning

| Aspect | Supervised Learning | Unsupervised Learning |
| :--- | :--- | :--- |
| **Data Labels** | Labeled data: inputs $x$ and target "right answers" $y$ | Unlabeled data: inputs $x$ only (no $y$) |
| **Objective** | Learn a mapping from $x$ to $y$ to make predictions | Find hidden structure or patterns in the data |
| **Key Tasks** | Regression, Classification | Clustering, Anomaly Detection, Dimensionality Reduction |
| **Example Tasks** | Housing price prediction, breast cancer detection, spam filtering | Grouping news articles, customer market segmentation, DNA microarray clustering |

![Regression, classification and clustering compared side by side](img/learning_paradigms.png)

## Summary

**Supervised learning** uses labeled examples with known "right answers" to perform **regression** (predicting continuous numbers) or **classification** (predicting discrete categories). In contrast, **unsupervised learning** works on unlabeled data to uncover underlying structure through **clustering**, **anomaly detection**, or **dimensionality reduction**.
