# Lambda Expression

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You need to use lambda expression to calculate square of a given number  **n**.

 **Examples :** 

```
Input: n = 5 
Output: 25
```

```
Input: n = 6
Output: 36

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T15:16:58.609Z  

```java
@FunctionalInterface
interface Square {
    int calculate(int n);
}
class Solution {
    public static int square(int n) {
        // code here
        Square sq = x -> x * x;
        return sq.calculate(n);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/lambda-expression-in-c/1)