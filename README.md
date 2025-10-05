# Assignment 2: Algorithmic Analysis and Peer Code Review

## Table of Contents
1. [Project Overview](#project-overview)
2. [Implemented Algorithm](#implemented-algorithm)
3. [Complexity Analysis](#complexity-analysis)
4. [Code Review](#code-review)
5. [Empirical Results](#empirical-results)
6. [Git Workflow](#git-workflow)
7. [Testing](#testing)
8. [Conclusion](#conclusion)

---

## Project Overview

This project implements **Selection Sort** with **early termination optimizations**, tracking performance metrics like **comparisons**, **swaps**, and **array accesses**. It is evaluated based on **asymptotic complexity analysis**, **empirical results**, and **code quality**.

The main goals of the assignment are:
- Implement a sorting algorithm with optimizations.
- Track performance metrics.
- Validate theoretical analysis through empirical measurements.
- Conduct a professional peer code review.

---

## Implemented Algorithm

### **Selection Sort with Early Termination**

**Selection Sort** is a basic comparison-based sorting algorithm that repeatedly finds the minimum element from the unsorted part of the array and places it at the beginning. **Early termination** optimizations are added, where the algorithm exits early if no swaps are needed in a pass (i.e., the array is already sorted).

#### **Key Operations:**
- **Comparisons**: To find the minimum element.
- **Swaps**: To place the minimum element at the correct position.
- **Array accesses**: Each time an element is compared or swapped.

```java
public class SelectionSort {

    public static void sort(int[] arr, PerformanceTracker tracker) {
        int n = arr.length;
        
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            
            for (int j = i + 1; j < n; j++) {
                tracker.incrementComparisons();
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                tracker.incrementSwaps();
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            } else {
                break;
            }
        }
    }
}
