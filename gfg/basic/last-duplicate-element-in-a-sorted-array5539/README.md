# Last Duplicate in Sorted

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a sorted array  **arr[]** that may contain duplicate elements. Your task is to find the index of the last occurrence of any duplicate element and return the  **index**  along with the  **value**  of that element. If no duplicate element is found, return  **[-1, -1]**.

 **Examples :** 

```
Input: arr[] = [1, 5, 5, 6, 6, 7]
Output: [4, 6]
Explanation: Last duplicate element is 6 having index 4.
```

```
Input: arr[] = [1, 2, 3, 4, 5]
Output: [-1, -1]
Explanation: No duplicate elements are present in the array.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T14:37:27.623Z  

```java
class Solution {
    public int[] dupLastIndex(int[] arr) {
        // Complete the function
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int i = arr.length - 1; i >= 0; i--) {
            if (map.containsKey(arr[i])) {
                return new int[]{map.get(arr[i]), arr[i]};
            }
            
            map.put(arr[i], i);
        }
        
        return new int[]{-1, -1};
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/last-duplicate-element-in-a-sorted-array5539/1)