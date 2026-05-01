# Island Provinces — COMP2402 Assignment 5

## Overview

This program solves the **Island Provinces** problem by analyzing a rectangular grid of `0`s (water) and `1`s (land).

- A group of connected land cells (including diagonals) forms an **island**
- The number of cells in an island defines its **size**
- Two islands are connected by a **bridge** if their sizes have the same **sum of digits**
- A **province** is a group of islands connected through these bridges
- The **size of a province** is the sum of all island sizes in that group


## Approach

The solution is divided into three main steps:

### 1. Identify Islands (DFS Traversal)
- Traverse the grid using **Depth-First Search (DFS)**
- Explore all 8 directions (horizontal, vertical, diagonal)
- For each unvisited land cell (`1`):
  - Perform DFS to count the size of the island
  - Mark visited cells by setting them to `0` (in-place)

---

### 2. Group Islands into Provinces
- For each island size:
  - Compute the **sum of digits**
- Islands with the same digit sum belong to the same province
- Accumulate province sizes using an array indexed by digit sum

---

### 3. Output Results
- Collect all province sizes
- Sort them in ascending order
- Print each size on a new line

---

## ⚙️ Implementation Details

### Data Structures Used
- `byte[][] grid` → stores input grid (memory efficient)
- `int[] islandSizes` → dynamic array for island sizes
- `int[] provinceSizes` → stores total size per digit sum
- `int[] stackR, stackC` → manual stack for iterative DFS

---

## Complexity Analysis

### Time Complexity
- Grid traversal: **O(rows × cols)**
- DFS visits each cell once
- Sorting: **O(k²)** (k ≤ 100, negligible)

### Space Complexity
- Grid storage: **O(rows × cols)**
- Additional arrays: **O(n)** (small overhead)
- No recursion stack used

---
