# Sum of Big Integers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two positive integers  **a**  and  **b**. You have to add two integers and return their sum.

 **Examples:** 

```
Input: a = 3, b = 4
Output: 7
Explanation: Sum of a and b is 7
```

```
Input: a = 8, b = 2 
Output: 10
Explanation: Sum of a and b is 10.
```

 **Constraints:** 
1 <= a, b <= 1030

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:34:57.947Z  

```java
/* Class Solution with add fucntion
 * a, b : Two parameters of BigIntegers to add
 */
import java.math.BigInteger;

class Solution {

    static BigInteger add(BigInteger a, BigInteger b) {

        // Your code here
        return a.add(b);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-big-integers/1)