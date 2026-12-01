# Binary to Decimal

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **b** representing a binary number, return its decimal equivalent as an integer.

 **Examples:** 

```
Input : b = 111
Output : 7
Explanation : The decimal equivalent of the binary number 111 is 22 + 21 + 20 = 7.
```

```
Input : b = 1010
Output : 10
Explanation : The decimal equivalent of the binary number 1010 is 23 + 21 = 10.
```

```
Input: b = 100001
Output: 33
Explanation : The decimal equivalent of the binary number 100001 is 25 + 20 = 33.
```

 **Constraints:** 
1 <= number of bits in binary number  <= 16

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-01T05:07:57.477Z  

```java
class Solution {
    public int binaryToDecimal(String b) {
        // code here
        int result = 0;
        
        for (int i = 0; i < b.length(); i++) {
            int bit = b.charAt(i) - '0';
            result = result * 2 + bit;
        }
        
        return result;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/binary-number-to-decimal-number3525/1)