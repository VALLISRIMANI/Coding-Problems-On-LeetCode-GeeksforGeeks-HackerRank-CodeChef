# Original Array from Prefix Sums

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array  **presum[],**  representing the prefix sums of an original array, reconstruct and return the original array.

 **Examples:** 

```
Input: presum[] = [5, 7, 10, 11, 18]
Output: [5, 2, 3, 1, 7]
Explanation:  Starting with the first element 5, add each subsequent element to the previous prefix sum: 5, 5 + 2 = 7, 7 + 3 = 10, 10 + 1 = 11, and 11 + 7 = 18. Hence, the prefix sum array is [5, 7, 10, 11, 18].
```

```
Input: presum[] = [45, 57, 63, 78, 89, 97]
Output: [45, 12, 6, 15, 11, 8]
Explanation: Starting with the first element 45, add each subsequent element to the previous prefix sum: 45, 45 + 12 = 57, 57 + 6 = 63, 63 + 15 = 78, 78 + 11 = 89, and 89 + 8 = 97. Hence, the prefix sum array is [45, 57, 63, 78, 89, 97].
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T15:46:59.930Z  

```java
class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        // code here
        ArrayList<Integer> result = new ArrayList<Integer>();
        result.add(presum[0]);
        
        for (int i = 1; i < presum.length; i++) {
            result.add(presum[i] - presum[i - 1]);
        }
        
        return result;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/original-array-from-prefix-sums/1)