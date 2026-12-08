# Nth Fibonacci using Java BigInteger

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given one integer  **n**. Your task is to find nth Fibonacci Number. You have to return value of nth fibonacci number in BigInteger.

 **Examples:** 

```
Input: n = 50
Output: 12586269025
Explanation: 50th Fibonacci number is 12586269025.

```

```
Input: n = 6
Output: 8
Explanation: 6th Fibonacci number is 8.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T07:27:51.219Z  

```java
import java.math.BigInteger;

class Solution {
    public static BigInteger fib(int n) {
        // code here
        if (n == 1 || n == 2) {
            return BigInteger.ONE;
        }

        BigInteger prev2 = BigInteger.ONE; // F(1)
        BigInteger prev1 = BigInteger.ONE; // F(2)
        BigInteger current = BigInteger.ONE;

        for (int i = 3; i <= n; i++) {
            current = prev1.add(prev2);
            prev2 = prev1;
            prev1 = current;
        }

        return current;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/nth-fibonacci-number-using-bigintegers/1)