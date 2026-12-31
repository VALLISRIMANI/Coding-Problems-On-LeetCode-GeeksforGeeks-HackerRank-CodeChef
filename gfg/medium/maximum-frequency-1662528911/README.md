# Maximum Frequency with K Increments

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array **arr[]**. In one operation, you can choose an index and increment its value by 1.

Find the maximum possible frequency of any element after performing at most k operations.

 **Examples:** 

```
Input: arr[] = [2, 2, 4], k = 4
Output: 3
Explanation: Apply two increment operations on index 0 and two operations on index 1 to make arr[]= [4, 4, 4]. Frequency of 4 is 3.

``` ```
Input: arr[] = [7, 7, 7, 7], k = 5
Output: 4
Explanation: The frequency of 7 is already 4, so no operations are needed.
```

## Solution

**Language:** Java  
**Runtime:** 0.34 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T09:20:56.867Z  

```java
class Solution {
    public int maxFrequency(int[] arr, int k) {
        // code here
        Arrays.sort(arr);
        int left = 0;
        long current = 0;

        for (int right = 0; right < arr.length; right++) {
            long target = arr[right];
            current += target;

            if ((right - left + 1) * target - current > k) {
                current -= arr[left];
                left++;
            }
        }

        return arr.length - left;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-frequency-1662528911/1)