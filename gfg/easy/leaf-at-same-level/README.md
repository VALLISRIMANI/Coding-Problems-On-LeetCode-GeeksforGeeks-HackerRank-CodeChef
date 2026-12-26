# Leaves at Same Level or Not

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given the root of a binary tree, find if all its leaf nodes are present at the same level or not.

 **Examples :** 

```
Input: root = [12, 5, 7, 3, N, N, 1]

Output: true
Explanation: The tree has two leaf nodes: 1 and 3. Both leaf nodes are present at the same level, so the output is true. 
``` ```
Input: root = [12, 5, 7, 3, N]

Output: false
Explanation: The leaf nodes are 3 and 7. Node 3 is at a deeper level than node 7, so all leaf nodes are not at the same level.

``` ```
Input: root = [3]
 
Output: true
Explanation: There is only one leaf node, so all leaf nodes are at the same level.
```

 **Constraints:** 1 ≤ n ≤ 105

## Solution

**Language:** Java  
**Runtime:** 0.31 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T08:10:32.955Z  

```java
/* Definition for Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    private int leafLevel = -1;
    
    public boolean check(Node root) {
        // code here
        return checkLevel(root, 0);
    }

    private boolean checkLevel(Node node, int level) {
        if (node == null) {
            return true;
        }
        if (node.left == null && node.right == null) {
            if (leafLevel == -1) {
                leafLevel = level;
                return true;
            }
            return level == leafLevel;
        }
        return checkLevel(node.left, level + 1) && checkLevel(node.right, level + 1);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/leaf-at-same-level/1)