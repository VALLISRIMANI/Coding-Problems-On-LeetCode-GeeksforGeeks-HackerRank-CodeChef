# Missing in Another Shuffled Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr1**. The contents of arr are copied into another array **arr2** and numbers are shuffled. Also, one element is removed from arr2. The task is to find the missing element.

 **Examples:** 
```
Input: arr1[] = [4, 8, 1, 3, 7] and arr2[] = [7, 4, 3, 1]
Output: 8
Explanation: 8 is the only element missing from arr2.

``` ```
Input: arr1[] = [12, 10, 15, 23, 11, 30] and arr2[] = [15, 12, 23, 11, 30]
Output: 10
Explanation: 10 is the only element missing from arr2.
```

## Solution

**Language:** Java  
**Runtime:** 0.12 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T15:30:48.270Z  

```java
class Solution {
    public int findMissing(int[] arr1, int[] arr2) {
        // code here
        int xorSum = 0;
        for (int num : arr1) {
            xorSum ^= num;
        }
        
        for (int num : arr2) {
            xorSum ^= num;
        }
        
        return xorSum;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/missing-number-in-shuffled-array0938/1)