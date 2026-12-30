# K Sum Paths

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the root of a binary tree and an integer **k**, count the number of downward-only paths where the sum of the node values in the path equals k.

 **Note:** A path can start and end at any node within the tree but must always move downward (from parent to child).

 **Examples:** 

```
Input: root = [8, 4, 5, 3, 2, N, 2, 3, -2, N, 1], k = 7

Output: 3
Explanation: The following paths sum to k
 
``` ```
Input: root = [1, 2, 3], k = 3

Output: 2 
Explanation: The following paths sum to k

```

## Solution

**Language:** Java  
**Runtime:** 0.14 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T01:54:04.157Z  

```java
/* Structure of Tree Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}
*/

class Solution {
    public int countAllPaths(Node root, int k) {
        // code here
        Map<Long, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0L, 1);
        return dfs(root, 0L, k, prefixCount);
    }
    
    private int dfs(Node node, long currSum, long k, Map<Long, Integer> prefixCount) {
        if (node == null) return 0;
        
        currSum += node.data;
        int paths = prefixCount.getOrDefault(currSum - k, 0);
        
        prefixCount.put(currSum, prefixCount.getOrDefault(currSum, 0) + 1);
        paths += dfs(node.left, currSum, k, prefixCount);
        paths += dfs(node.right, currSum, k, prefixCount);
        
        prefixCount.put(currSum, prefixCount.get(currSum) - 1);
        return paths;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/k-sum-paths/1)