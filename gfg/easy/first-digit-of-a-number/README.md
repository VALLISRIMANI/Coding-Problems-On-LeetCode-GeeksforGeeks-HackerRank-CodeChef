# First Digit of Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number  **n,** find the first digit of the number.

 **Examples:** 

```
Input: n = 123
Output: 1

```

```
Input: n = 976
Output: 9
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T10:40:04.019Z  

```java
class Solution {
    public int firstDigit(int n) {
        // code here
        int result = 0;
        
        while (n > 0) {
            result = n % 10;
            n /= 10;
        }
        
        return result;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/first-digit-of-a-number/1)