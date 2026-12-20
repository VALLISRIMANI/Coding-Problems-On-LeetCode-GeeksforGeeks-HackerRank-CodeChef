# Equal Row and Column Pairs

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a **0-indexed** `n x n` integer matrix `grid`, *return the number of pairs* `(ri, cj)` *such that row* `ri` *and column* `cj` *are equal*.

A row and column pair is considered equal if they contain the same elements in the same order (i.e., an equal array).

 

Original
Java
 **Example 1:** 

```
Input: grid = [[3,2,1],[1,7,6],[2,7,7]]
Output: 1
Explanation: There is 1 equal row and column pair:
- (Row 2, Column 1): [2,7,7]

```

 **Example 2:** 

```
Input: grid = [[3,1,2,2],[1,4,4,5],[2,4,2,2],[2,4,2,2]]
Output: 3
Explanation: There are 3 equal row and column pairs:
- (Row 0, Column 0): [3,1,2,2]
- (Row 2, Column 2): [2,4,2,2]
- (Row 3, Column 2): [2,4,2,2]

```

 

 **Constraints:** 

- `n == grid.length == grid[i].length`
- `1 <= n <= 200`
- `1 <= grid[i][j] <= 105`

## Solution

**Language:** Java  
**Runtime:** 19 ms (beats 88.17%)  
**Memory:** 53.9 MB (beats 30.16%)  
**Submitted:** 2026-12-20T13:46:39.207Z  

```java
class Solution {
    public int equalPairs(int[][] grid) {
        int n = grid.length;
        Map<List<Integer>, Integer> rowsCount = new HashMap<>();

        for (int r = 0; r < n; r++) {
            List<Integer> row = new ArrayList<>();
            for (int c = 0; c < n; c++) {
                row.add(grid[r][c]);
            }
            rowsCount.put(row, rowsCount.getOrDefault(row, 0) + 1);
        }

        int pairs = 0;
        for (int c = 0; c < n; c++) {
            List<Integer> col = new ArrayList<>();
            for (int r = 0; r < n; r++) {
                col.add(grid[r][c]);
            }
            pairs += rowsCount.getOrDefault(col, 0);
        }

        return pairs;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/equal-row-and-column-pairs/)