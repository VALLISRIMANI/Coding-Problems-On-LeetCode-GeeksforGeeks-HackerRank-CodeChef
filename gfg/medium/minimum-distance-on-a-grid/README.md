# Minimum Distance in Grid

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a starting point **(sx, sy)** and a destination point **(dx, dy)** on a special grid. From any point (x, y), you may move only right to **(x + 1, y)** or up to **(x, y + 1)**, and each move costs 1 unit of distance.

Find the minimum distance required to reach (dx, dy) from (sx, sy). If it is impossible to reach the destination using only right or up moves, return -1.

```
Input: sx = 1, sy  = 1, dx = 2, dy = 2
Output: 2
Explanation: The starting coordinate is (1,1) and ending (2,2). We can move either up or right. So, we move right to (2,1) then move up to (2,2). So a minimum of 2 steps.
``` ```
Input: sx = 3, sy = 5, dx = 2, dy = 7
Output: -1
Explanation: The starting point is (3,5) and the destination is (2,7). Since we can move only right (increase x) or up (increase y), we can never reduce x from 3 to 2. Therefore, reaching (2,7) is impossible, and the answer is -1.
```

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T11:18:09.255Z  

```java
class Solution {
    public int minDistance(int sx, int sy, int dx, int dy) {
        // code here
        if (sx > dx || sy > dy) return -1;
        
        return (dx - sx) + (dy - sy);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-distance-on-a-grid/1)