# Max Sum of 2 Smallest Across Subarrays

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array arr[] of integers. Find the maximum sum of the smallest and second smallest elements across all subarrays (of size >= 2) of the given array.

 **Examples :** 

```
Input: arr[] = [4, 3, 5, 1]
Output: 8
Explanation: All subarrays with at least 2 elements and find the two smallest numbers in each:
[4, 3] -> 3 + 4 = 7
[4, 3, 5] -> 3 + 4 = 7
[4, 3, 5, 1] -> 1 + 3 = 4
[3, 5] -> 3 + 5 = 8
[3, 5, 1] -> 1 + 3 = 4
[5, 1] -> 1 + 5 = 6
Maximum Score is 8.
``` ```
Input: arr[] = [1, 2, 3]
Output: 5
Explanation: All subarray with at least 2 elements and find the two smallest numbers in each:
[1, 2] -> 1 + 2 = 3
[1, 2, 3] -> 1 + 2 = 3
[2, 3] -> 2 + 3 = 5
Maximum Score is 5
```

## Solution

**Language:** Java  
**Runtime:** 1.31 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T08:56:41.696Z  

```java
class Solution {
    public int maxSum(int arr[]) {
        // code here
        int maxSum = arr[0] + arr[1];
        
        for (int i = 1; i < arr.length - 1; i++) {
            maxSum = Math.max(maxSum, arr[i] + arr[i + 1]);
        }
        
        return maxSum;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/max-sum-in-sub-arrays0824/1)