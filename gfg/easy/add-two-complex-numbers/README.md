# Add two Complex Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two complex numbers  **c1**  and  **c2**, add them and return the resulting complex number.

A structure (or class)  **Complex**  is already defined with the following data members:

- real: stores the real part of the complex number.
- img: stores the imaginary part of the complex number.

 **Example :** 

```
Input: c1.real = 3, c1.img = 6, c2.real = -1, c2.img = 4
Output: 2 + 10i
Explanation: The real part of the result is 3 + (-1) = 2. The imaginary part of the result is 6 + 4 = 10. Therefore, the resulting complex number is 2 + 10i.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-01T05:20:50.659Z  

```java
/*Structure of a Complex Number
class Complex {
    public int real;
    public int img;
};
*/

class Solution {
    public Complex add(Complex c1, Complex c2) {
        // code here
        Complex result = new Complex();
        result.real = c1.real + c2.real;
        result.img = c1.img + c2.img;
        return result;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/add-two-complex-numbers/1)