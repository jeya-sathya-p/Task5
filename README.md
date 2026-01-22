# Data Analysis & Array System (Task 5)

A Java application demonstrating fundamental Data Structure concepts including 1D/2D arrays, manual algorithm implementation (Sorting), and statistical analysis.

## 🛠 Features Implemented

### 1. Manual Sorting (Bubble Sort)
* **Requirement:** "Implement sorting manually without using built-in methods."
* **Logic:** I implemented **Bubble Sort**, which works by repeatedly stepping through the list, comparing adjacent elements, and swapping them if they are in the wrong order. 
* **Why:** This demonstrates understanding of algorithmic logic (nested loops) rather than just calling `Arrays.sort()`.

### 2. Array Statistics
* The system calculates Sum, Average, Maximum, and Minimum values in a single pass (O(n) complexity) for efficiency.

### 3. Multi-Dimensional Arrays
* Demonstrated a 2D Array (Matrix) representing a dataset (Student vs Subjects) and used nested loops to traverse and display it in a grid format.

### 4. Exception Handling
* **Requirement:** Handle `ArrayIndexOutOfBoundsException`.
* **Logic:** Included a specific demo where the user can intentionally try to access an invalid index (e.g., index 5 in a size-3 array) to see how the `try-catch` block prevents a crash.

---

## 🧪 Sample Test Output

**Test Case 1: Analysis & Sorting**
```text
How many numbers do you want to analyze? 5
Enter 5 numbers:
Data [0]: 45
Data [1]: 12
Data [2]: 89
Data [3]: 5
Data [4]: 23

--- STATISTICAL REPORT ---
Sum     : 174
Average : 34.80
Max     : 89
Min     : 5

Original Data: [ 45 12 89 5 23 ]
Sorted Data  : [ 5 12 23 45 89 ]