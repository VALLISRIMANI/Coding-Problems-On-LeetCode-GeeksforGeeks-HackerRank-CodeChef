# Regular Expression

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s**, check whether it is a valid password. A valid password must contain at least one lowercase character (a-z), one uppercase character (A-Z), one digit (0-9) and one special character from $, # and @.

Return true if the string satisfies all the conditions; otherwise, return false.

 **Examples:** 

```
Input: s = XSeD2h@BC
Output: true
Explanation: The string contains uppercase characters, lowercase characters, a digit (2) and a special character (@).

```

```
Input: s = XSeD2hBC
Output: false
Explanation: : The string does not contain any special character from $, # or @.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T16:03:37.257Z  

```java
class Solution {
    public boolean isValidPassword(String s) {
        // code here
        return s.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[$#@]).+$");
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/regex-python/1)