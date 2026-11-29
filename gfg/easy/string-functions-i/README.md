# String Functions

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings  **s1**  and  **s2**, perform the following operations on s1:

- trim() should remove all leading and trailing spaces from s1.
- exists() should find the first occurrence of s2 in s1 and return its index. If s2 is not present, return -1.
- titleIt() should convert the first character of each word in s1 to uppercase.
- casesSwap() should swap the case of every character in s1.

Implement these operations and return the required results.

 **Examples:** 

```
Input: s1 = "hello", s2 = "llo"
Output:
hello 
2 
Hello 
HELLO
```

```
Input: s1 = " Hello World ", s2 = "geek"
Output:
Hello World
-1
Hello World
hELLO wORLD
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T10:35:13.764Z  

```java
class Solution {
    public String trim(String s1) {
        // code here
        return s1.trim();
    }

    public int exists(String s1, String s2) {
        // code here
        return s1.indexOf(s2);
    }

        
    public String titleIt(String s1) {
        // code here
        if (s1 == null || s1.isEmpty()) {
            return s1;
        }
    
        StringBuilder result = new StringBuilder(s1.length());
        boolean capitalizeNext = true;
    
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            if (Character.isWhitespace(ch)) {
                result.append(ch);
                capitalizeNext = true;
            } else if (capitalizeNext) {
                result.append(Character.toUpperCase(ch));
                capitalizeNext = false;
            } else {
                result.append(ch);
            }
        }
    
        return result.toString();
    }
        
    public String casesSwap(String s1) {
        // code here
        if (s1 == null || s1.isEmpty()) {
            return s1;
        }
        
        StringBuilder result = new StringBuilder();
        
        for (char ch : s1.toCharArray()) {
            if (Character.isUpperCase(ch)) result.append(Character.toLowerCase(ch));
            else if (Character.isLowerCase(ch)) result.append(Character.toUpperCase(ch));
            else result.append(ch);
        }
        
        return result.toString();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/string-functions-i/1)