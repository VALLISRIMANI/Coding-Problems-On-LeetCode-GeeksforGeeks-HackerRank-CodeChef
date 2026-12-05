# Sort in Descending

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array  **arr[]**  of integers, sort the array in  **descending**  order, driver code will print arr to verify the solution.

 **Examples :** 

```
Input: arr = [324, 5, 2, 2]
Output: 324 5 2 2
```

```
Input: arr = [54, 43, 2, 1, 5]
Output: 54 43 5 2 1
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T14:50:42.714Z  

```java


class Solution {
    public void sortInDesc(int[] arr) {
        // code here
        int[] sorted = Arrays.stream(arr)
                              .boxed()
                              .sorted((a, b) -> b.compareTo(a))
                              .mapToInt(Integer::intValue)
                              .toArray();
        
        System.arraycopy(sorted, 0, arr, 0, arr.length);                              
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sort-in-descending--141631/1)