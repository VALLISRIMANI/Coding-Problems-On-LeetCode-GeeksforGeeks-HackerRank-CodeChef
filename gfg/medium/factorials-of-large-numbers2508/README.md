# Factorials of Large

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer  **n,**  find its factorial. Return a list of integers denoting the digits that make up the factorial of n.

 **Examples:** 

```
Input: n = 5
Output: [1, 2, 0]
Explanation: 5! = 1 *2* 3 *4* 5 = 120

```

```
Input: n = 10
Output: [3, 6, 2, 8, 8, 0, 0]
Explanation: 10! = 1 *2* 3 *4* 5 *6* 7 *8* 9*10 = 3628800

```

```
Input: n = 1
Output: [1]
Explanation: 1! = 1 
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T07:25:45.986Z  

```java
class Solution {
    public ArrayList<Integer> factorial(int n) {
        // code here
        ArrayList<Integer> digits = new ArrayList<>();
        digits.add(1);

        for (int multiplier = 2; multiplier <= n; multiplier++) {
            int carry = 0;
            for (int i = 0; i < digits.size(); i++) {
                int product = digits.get(i) * multiplier + carry;
                digits.set(i, product % 10);
                carry = product / 10;
            }
            while (carry > 0) {
                digits.add(carry % 10);
                carry /= 10;
            }
        }

        Collections.reverse(digits);
        return digits;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/factorials-of-large-numbers2508/1)