# Java Interface

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Like a class, an interface can have methods and variables, but the methods declared in interface are by default abstract (only method signature, no body).  

Given an inteface in1 which includes a method display which takes an integer as input.

```
interface in1
{
    void display(int p);
}
```

Task is to write a class testClass which implements interface in1 and has a method named display which takes an integer as input and output total number of prime numbers between 2 and integer k (including it). Main function in written for you in the editor.

 **Input:** 
The first line will contain an integer  **T** (number of test cases). Each test case consists of an integer n.

 **Output:** 
Print total number of prime numbers between 2 and the given number (including them).

 **Constraints:** 
1 < =  **T**  < = 1000
2<= n <= 104

**Example:
Input:**
2
13
19

 **Output:** 
6
8

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T15:11:49.053Z  

```java
class testClass implements in1 {
    public void display(int k) {
        // Add your code here.
        if (k < 2) {
            System.out.println(0);
            return;
        }

        boolean[] isPrime = new boolean[k + 1];
        for (int i = 2; i <= k; i++) {
            isPrime[i] = true;
        }

        for (int p = 2; (long) p * p <= k; p++) {
            if (isPrime[p]) {
                for (int multiple = p * p; multiple <= k; multiple += p) {
                    isPrime[multiple] = false;
                }
            }
        }

        int count = 0;
        for (int i = 2; i <= k; i++) {
            if (isPrime[i]) {
                count++;
            }
        }

        System.out.println(count);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/java-interface/1)