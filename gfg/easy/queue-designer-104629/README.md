# Array to Queue

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]** containing non-negative integers. You need to push all elements of the array into a queue and return the queue.

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 4, 5]
Output: [1, 2, 3, 4, 5]
Explanation: The queue after insertion becomes [1, 2, 3, 4, 5]
``` ```
Input: arr[] = [1, 6, 43, 1, 2, 0, 5]
Output: [1, 6, 43, 1, 2, 0, 5]
Explanation: The queue after insertion becomes [1, 6, 43, 1, 2, 0, 5]
```

## Solution

**Language:** Java  
**Runtime:** 0.33 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T11:16:43.823Z  

```java
class Solution {
    public Queue<Integer> qInsertion(int[] arr) {
        // code here
        Queue<Integer> q = new LinkedList<>();
        
        for (int num : arr) {
            q.offer(num);
        }
        
        return q;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/queue-designer--104629/1)