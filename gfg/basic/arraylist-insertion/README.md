# Array to ArrayList in Java

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr[]**  containing integers. The task is to insert elements of given array to an  **ArrayList** and return that ArrayList.

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 4]
Output: 1 2 3 4
Explanation: Simply insert into ArrayList and return it.
```

```
Input: arr[] = [3, 2, 1]
Output: 3 2 1 
Explanation: Simply insert into ArrayList and return it.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-04T16:47:19.293Z  

```java
class Solution {
    public static ArrayList<Integer> fillArrayList(int arr[]) {
        // Your code here
        ArrayList<Integer> result = new ArrayList<Integer>();
        
        for (int num : arr) {
            result.add(num);
        }
        
        return result;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/arraylist-insertion/1)