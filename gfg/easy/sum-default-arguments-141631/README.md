# Default Arguments

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Implement a single member function **sum()** that accepts two, three, or four integers and returns their total sum using default arguments.

The function should be able to handle calls with different numbers of arguments:

-

sum(a, b) -> returns a + b

-

sum(a, b, c) -> returns a + b + c

-

sum(a, b, c, d) -> returns a + b + c + d

Define default values for the optional parameters so that a single function handles all three calls without method overloading.

 **Examples :** 

```
Input: a = 5, b = 2
Output: 7
Explanation: sum(5, 2) is invoked. The optional parameters c and d take their default value 0, returning 5 + 2 + 0 + 0 = 7.
``` ```
Input: a = 4, b = 5, c = 1
Output: 10
Explanation: sum(4, 5, 1) is invoked. The optional parameter d takes its default value 0, returning 4 + 5 + 1 + 0 = 10.
``` ```
Input: a = 1, b = 2, c = 3, d = 4
Output: 10
Explanation: sum(1, 2, 3, 4) is invoked, returning 1 + 2 + 3 + 4 = 10.
```

 **Internal Working:** The driver code reads input as an array of size 2, 3, or 4 and invokes sum(arr[0], arr[1]), sum(arr[0], arr[1], arr[2]), or sum(arr[0], arr[1], arr[2], arr[3]) based on the number of elements provided.

## Solution

**Language:** Python  
**Runtime:** 0.02 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T10:48:17.055Z  

```py
class Solution:
    # Implement sum function using default arguments
    def sum(self, a, b, c = 0, d = 0):
        return a + b + c + d
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-default-arguments--141631/1)