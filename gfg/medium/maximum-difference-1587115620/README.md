# Maximum Difference

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array **arr[]** of integers, the task is to find the maximum absolute difference between the nearest **left smaller** element and the nearest **right smaller** element of every element in array arr. If for any component of the arr, the nearest smaller element doesn't exist then consider it as 0.

 **Examples :** 

```
Input: arr[] = [2, 1, 8]
Output: 1
Explanation: left smaller array ls = [0, 0, 1], right smaller array rs = [1, 0, 0]. Maximum Diff of abs(ls[i] - rs[i]) = 1
``` ```
Input: arr[] = [2, 4, 8, 7, 7, 9, 3]
Output: 4
Explanation: left smaller array ls = [0, 2, 4, 4, 4, 7, 2], right smaller rs = [0, 3, 7, 3, 3, 3, 0]. Maximum Diff of abs(ls[i] - rs[i]) = abs(7 - 3) = 4
```

## Solution

**Language:** Java  
**Runtime:** 0.16 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T09:47:02.987Z  

```java
class Solution {
    public int findMaxDiff(int[] arr) {
        // code here
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] left = new int[n];
        
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && st.peek() >= arr[i]) {
                st.pop();
            } 
            
            left[i] = st.isEmpty() ? 0 : st.peek();
            st.push(arr[i]);
        }
        
        st.clear();
        int[] right = new int[n];
        
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && st.peek() >= arr[i]) {
                st.pop();
            } 
            
            right[i] = st.isEmpty() ? 0 : st.peek();
            st.push(arr[i]);
        }
        
        int maxDiff = 0;
        for (int i = 0; i < n; i++) {
            maxDiff = Math.max(maxDiff, Math.abs(left[i] - right[i]));
        }
        
        return maxDiff;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-difference-1587115620/1)