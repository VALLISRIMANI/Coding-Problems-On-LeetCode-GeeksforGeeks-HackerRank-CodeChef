# Self Referential Structure

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Design a class  **Student** that models a student record and maintains a link to another student representing their best friend. A self-referential class contains a reference to an object of its own type, serving as the foundational building block for linked lists, trees, and graphs.

The Student class must support the following methods:

- Student(id, name): Constructor that initializes a student with an integer id, a string name, and sets the best friend reference to null.
- void setBestFriend(Student friend): Sets the given friend reference as this student's best friend.
- void changeBestFriend(Student new_friend): Updates this student's best friend reference to point to new_friend.
- Student getBestFriend(): Returns the reference to the current student's best friend. If no best friend has been assigned, returns null.

Given a sequence of  **q** queries  **queries[][]**  represented in numeric form:

- 1 id name - Create a new student with id and name.
- 2 id1 id2 - Set student id2 as the best friend of student id1.
- 3 id1 id2 - Change student id1's best friend to student id2.
- 4 id - Retrieve the name of student id's best friend, or return "null" if none exists.

The driver code processes the queries, maintains the created student records, invokes the corresponding methods, and prints the result for each query of type `4`. You only need to implement the Student class.

 **Examples:** 

```
Input: queries[][] = [[1, 1, "Alice"], [1, 2, "Bob"], [2, 1, 2], [4, 1]]
Output: ["Bob"]
Explanation: 
Query 1 1 Alice: Student(1, "Alice") is created.
Query 1 2 Bob: Student(2, "Bob") is created.
Query 2 1 2: Alice sets Bob as her best friend.
Query 4 1: Returns Alice's best friend, which is "Bob".
```

```
Input: queries[][] = [[1, 10, "Rahul"], [4, 10], [1, 20, "Aman"], [1, 30, "Pooja"], [2, 10, 20], [3, 10, 30], [4, 10]]
Output: ["null", "Pooja"]
Explanation: 
Query 1 10 Rahul: Rahul is created.
Query 4 10: Rahul has no best friend yet, returns "null".
Query 1 20 Aman & 1 30 Pooja: Aman and Pooja are created.
Query 2 10 20: Rahul sets Aman as best friend.
Query 3 10 30: Rahul changes best friend to Pooja.
Query 4 10: Rahul's best friend is now "Pooja".
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T15:09:25.007Z  

```java
/* Class structure for Student
class Student {
    public int id;
    public String name;
    public Student bestFriend;

    public Student(int id, String name);
    public void setBestFriend(Student friendStudent);
    public void changeBestFriend(Student newFriend);
    public Student getBestFriend();
}
*/

class Student {
    public int id;
    public String name;
    public Student bestFriend;

    // Constructor to initialize student details
    public Student(int id, String name) {
        // code here
        this.id = id;
        this.name = name;
    }

    // Function to set the initial best friend
    public void setBestFriend(Student friendStudent) {
        // code here
        this.bestFriend = friendStudent;
    }

    // Function to update the best friend
    public void changeBestFriend(Student newFriend) {
        // code here
        this.bestFriend = newFriend;
    }

    // Function to return reference to the best friend
    public Student getBestFriend() {
        // code here
        return this.bestFriend;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/self-referential-structures--141631/1)