# Sort Alternate Sorted Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a linked list that is sorted in alternating ascending and descending order, sort the linked list in non-decreasing order.

 **Examples:** 

```
Input: head: 13 -> 99 ->21 -> 80 -> 50
 
Output: 13 -> 21-> 50 -> 80 -> 99

Explanation: After sorting the given linked list, the elements are arranged in non-decreasing order.
``` ```
Input: head: 1 -> 9 -> 2 -> 8 -> 3 -> 7

Output: 1 -> 2 -> 3 -> 7 -> 8 -> 9

Explanation: After sorting the given linked list, the elements are arranged in non-decreasing order.

```

## Solution

**Language:** Java  
**Runtime:** 0.34 s  
**Memory:** N/A  
**Submitted:** 2026-12-20T14:03:36.787Z  

```java
/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/
class Solution {
    public Node sort(Node head) {
        // code here
        if (head == null || head.next == null) {
            return head;
        }

        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node secondHalf = slow.next;
        slow.next = null;

        Node left = sort(head);
        Node right = sort(secondHalf);

        return merge(left, right);
    }

    private Node merge(Node l1, Node l2) {
        Node dummy = new Node(-1);
        Node tail = dummy;

        while (l1 != null && l2 != null) {
            if (l1.data <= l2.data) { 
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }

        tail.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/linked-list-that-is-sorted-alternatingly/1)