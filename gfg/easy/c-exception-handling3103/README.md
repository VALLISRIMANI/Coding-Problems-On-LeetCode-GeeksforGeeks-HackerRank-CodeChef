# Exception Handling

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two integers  **a**  and  **b**, perform each of the following arithmetic operations: addition (+), subtraction (-), multiplication (*), and floor division (/). Return the minimum value obtained from these operations as a.

- Do not consider division while finding minimum if b is 0.
- You must use exception handling to avoid division by 0.

 **Examples:** 

```
Input: a = 5, b = -5
Output: -25
Explanation:
5+(-5) = 0,
5-(-5) = 10,
5*(-5) = -25,
5/(-5) = -1.
Minimum of all is 5*(-5) = -25.
```

```
Input: a = 5, b = 0
Output: 0
Explanation:
5+0 = 5,
5-0 = 5,
5*0 = 0,
5/0 = Undefined (Creates Arithmetic Exception so we ignore this).
Minimum of all is 5*0 = 0.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T07:20:17.756Z  

```java
class Solution {
    public int findMin(int a, int b) {
        // code here
        int minVal = Math.min(a + b, Math.min(a - b, a * b));
        
        try {
            int div = a / b;
            minVal = Math.min(minVal, div);
        } catch (ArithmeticException e) {
            
        }
        
        return minVal;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/c-exception-handling3103/1)