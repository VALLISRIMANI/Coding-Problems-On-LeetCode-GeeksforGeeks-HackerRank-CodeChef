# Java LinkedHashMap Operations

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Implement the following operations on a LinkedHashMap map:

- void put(LinkedHashMap<Integer, Integer> map, int key, int value): Insert the key-value pair (key, value) into the map. If key is already present, update its value to value.
- int get(LinkedHashMap<Integer, Integer> map, int key): Return the value associated with key if it is present in the map; otherwise, return -1.
- int remove(LinkedHashMap<Integer, Integer> map, int key): Remove the mapping for key from the map if it is present and return its associated value; otherwise, return -1.
- boolean containsKey(LinkedHashMap<Integer, Integer> map, int key): Return true if key exists in the map; otherwise, return false.
- int size(LinkedHashMap<Integer, Integer> map): Return the number of key-value mappings currently present in the map.
- boolean isEmpty(LinkedHashMap<Integer, Integer> map): Return true if the map is empty; otherwise, return false.

You are given a sequence of q  **queries[][]**, represented in numeric form:

- 1 k v - Call put(map, key, value)
- 2 k - Call get(map, key)
- 3 k - Call remove(map, key)
- 4 k - Call containsKey(map, key)
- 5 - Call size(map)
- 6 - Call isEmpty(map)

The driver code will process the queries, call the corresponding functions, and print the outputs of get(), remove(), containsKey(), size(), and isEmpty() operations. You only need to implement the above six functions.

 **Examples:** 

```
Input: queries[][] = [[1, 10, 100], [1, 5, 50], [1, 10, 200], [2, 10], [4, 5], [3, 5], [3, 99], [5], [6]]
Output: [200, true, 50, -1, 1, false]
Explanation: Operations on the LinkedHashMap will process as follows:
put(10, 100): Insert (10, 100) into the map. LinkedHashMap = {10=100}.
put(5, 50): Insert (5, 50) into the map. LinkedHashMap = {10=100, 5=50}.
put(10, 200): Key 10 is already in the map, so update its value to 200 (insertion order is preserved). LinkedHashMap = {10=200, 5=50}.
get(10): Key 10 is present with value 200, so return 200.
containsKey(5): Key 5 is present in the map, so return true.
remove(5): Remove key 5 from the map and return its value 50. LinkedHashMap = {10=200}.
remove(99): Key 99 is not present in the map, so return -1.
size(): The map contains one key-value pair, so return 1.
isEmpty(): The map is not empty, so return false.

```

```
Input: queries[][] = [[1, 4, 40], [6], [3, 4], [6], [2, 4], [4, 4], [5]]
Output: [false, 40, true, -1, false, 0]
Explanation: Operations on the LinkedHashMap will process as follows:
put(4, 40): Insert (4, 40) into the map. LinkedHashMap = {4=40}.
isEmpty(): The map is not empty, so return false.
remove(4): Remove key 4 from the map and return its value 40. LinkedHashMap = {}.
isEmpty(): The map is empty, so return true.
get(4): Key 4 is not present in the map, so return -1.
containsKey(4): Key 4 is not present in the map, so return false.
size(): The map contains zero key-value pairs, so return 0.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:31:36.911Z  

```java
class Solution {
    public void put(LinkedHashMap<Integer, Integer> map, int key, int value) {
        // code here
        map.put(key, value);
    }

    public int get(LinkedHashMap<Integer, Integer> map, int key) {
        // code here
        return map.containsKey(key) ? map.get(key) : -1;
    }

        
    public int remove(LinkedHashMap<Integer, Integer> map, int key) {
        // code here
        return map.containsKey(key) ? map.remove(key) : -1;
    }
        

    public boolean containsKey(LinkedHashMap<Integer, Integer> map, int key) {
        // code here
        return map.containsKey(key);
    }

    public int size(LinkedHashMap<Integer, Integer> map) {
        // code here
        return map.size();
    }

    public boolean isEmpty(LinkedHashMap<Integer, Integer> map) {
        // code here
        return map.isEmpty();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/java-linkedhashmap-operations/1)