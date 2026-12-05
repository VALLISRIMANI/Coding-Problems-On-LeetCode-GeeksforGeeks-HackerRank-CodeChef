# Queue Traversal

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a Queue  **q[]**  containing integer elements, traverse the queue and return all its elements in an array.

 **Examples:** 

```
Input : q[] = [3, 4, 2, 2, 4]
Output : 3 4 2 2 4 
```

```
Input : q[] = [3, 2, 2, 7]
Output : 3 2 2 7 
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T14:26:38.537Z  

```java
class Solution {
    public ArrayList<Integer> queueTraversal(Queue<Integer> q) {
        // code here
        ArrayList<Integer> result = new ArrayList<Integer>();
        
        while (!q.isEmpty()) {
            result.add(q.poll());
        }
        return result;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/queue-traversal-1594111322/1)