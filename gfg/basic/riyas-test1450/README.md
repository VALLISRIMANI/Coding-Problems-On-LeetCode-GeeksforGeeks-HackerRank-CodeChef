# Same Frequency in Two Halves

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a string  **s**, split it into two halves from the middle. If the length of s is odd, ignore the middle character before splitting.

 **Examples:** 

```
Input: s = "abcdbca"
Output: true
Explanation: The string has length 7 which is odd, hence we ignore the middle character 'd'. The frequency of 'a', 'b' and 'c' is same in both the halves.
```

```
Input: s = "abbaab"
Output: false
Explanation: The first half "abb" and the second half "aab" do not have the same character frequencies.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T16:01:08.998Z  

```java
class Solution {
    public boolean halvesMatch(String s) {
        // code here
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        int half = s.length() / 2;

        for (int i = 0; i < half; i++) {
            freq1[s.charAt(i) - 'a']++;
        }

        for (int i = s.length() - half; i < s.length(); i++) {
            freq2[s.charAt(i) - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            if (freq1[i] != freq2[i]) {
                return false;
            }
        }

        return true;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/riyas-test1450/1)