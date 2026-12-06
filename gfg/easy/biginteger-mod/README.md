# BigInteger mod

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two BigIntegers  **a**  and  **b**. You have to find the remainder when a divides b.

 **Examples:** 

```
Input: a = 3, b = 4
Output: 1
Explanation: 1 is the remainder when a divides b.
```

```
Input: a = 8, b = 2 
Output: 2
Explanation: 2 is the remainder when a divides b.
```

 **Constraints:** 
1 <=  a, b  <= 1030

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:35:42.424Z  

```java
import java.math.BigInteger;

class MathematicalOperation {
    static BigInteger mod(BigInteger a, BigInteger b) {
        // Code here
        return b.mod(a);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/biginteger-mod/1)