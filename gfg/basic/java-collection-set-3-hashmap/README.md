# Hash Map or Dictionary Operations

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Implement a class MyMap that supports the following operations:

- insert(int x, int y): Add an entry with key x and value y to the map.
- get(int x): Return the value of key x if it is present in the map, otherwise return -1.
- size(): Return the number of entries currently in the map.
- remove(int x): If key x exists in the map, remove it; otherwise, the map remains unchanged.

There will be a sequence of q  **queries[][]**. The queries are represented in numeric form:

- 1 x y - Call insert(x, y)
- 2 x - Call get(x)
- 3 - Call size()
- 4 x - Call remove(x)

The driver code will process the queries, call the corresponding functions, and print the outputs of get() and size() operations. You only need to implement the above four functions.

 **Examples:** 

```
Input: queries[][] = [[1, 1, 2], [1, 66, 3], [2, 66], [4, 1], [3]]
Output: [3, 1]
Explanation: Operations on the map will process as follows:
insert(1, 2): Add entry with key 1 and value 2. Map = {1: 2}.
insert(66, 3): Add entry with key 66 and value 3. Map = {1: 2, 66: 3}.
get(66): Key 66 exists with value 3, so return 3.
remove(1): Key 1 exists, remove key 1. Map = {66: 3}.
size(): The map contains 1 entry, so return 1.
```

```
Input: queries[][] = [[2, 5], [1, 10, 100], [1, 10, 500], [2, 10], [4, 10], [3]]
Output: [-1, 500, 0]
Explanation: Operations on the map will process as follows:
get(5): Key 5 is not present, so return -1.
insert(10, 100): Add entry with key 10 and value 100. Map = {10: 100}.
insert(10, 500): Key 10 already exists, update its value to 500. Map = {10: 500}.
get(10): Key 10 exists with value 500, so return 500.
remove(10): Key 10 exists, remove key 10. Map = {}.
size(): The map is empty, so return 0.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T14:40:19.093Z  

```java
class MyMap {
    public void insert(Map<Integer, Integer> mp, int x, int y) {
        // code here
        mp.put(x, y);
    }

    public int get(Map<Integer, Integer> mp, int x) {
        // code here
        return mp.containsKey(x) ? mp.get(x) : -1;
    }

        
    public int size(Map<Integer, Integer> mp) {
        // code here
        return mp.size();
    }
        

    public void remove(Map<Integer, Integer> mp, int x) {
        // code here
        mp.remove(x);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/java-collection-set-3-hashmap/1)