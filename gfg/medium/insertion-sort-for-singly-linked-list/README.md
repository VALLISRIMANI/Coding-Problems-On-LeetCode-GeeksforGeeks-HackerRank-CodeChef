# Sort Singly Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a singly linked list, sort the list in ascending order.

 **Examples:** 

```
Input: head: 30->23->28->30->11->14->19->16->21->25 
Output: 11->14->16->19->21->23->25->28->30->30 
Explanation: The resultant linked list is sorted.

``` ```
Input: head: 19->20->16->24->12->29->30 
Output: 12->16->19->20->24->29->30
Explanation: The resultant linked list is sorted.

```
 **Constraints:** 
0 ≤ number of nodes ≤ 103
0 ≤ node->data ≤ 104

## Solution

**Language:** Java  
**Runtime:** 0.26 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T13:10:13.638Z  

```java
/* Structure of a Linked List Node
class Node
{
    int data;
    Node next;
    Node(int d) {
       data = d;
       next = null;
    }
}*/
class Solution {
    public Node sortLL(Node head) {
        // code here
        if (head == null || head.next == null) return head;
        
        Node prev = null;
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        
        prev.next = null;
        
        Node left = sortLL(head);
        Node right = sortLL(slow);
        
        return merge(left, right);
    }
    
    private Node merge(Node l1, Node l2) {
        Node dummy = new Node(0);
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

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/insertion-sort-for-singly-linked-list/1)