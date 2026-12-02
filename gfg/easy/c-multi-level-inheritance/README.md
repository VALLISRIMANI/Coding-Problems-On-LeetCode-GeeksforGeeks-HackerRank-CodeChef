# Multilevel Inheritance in OOP

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A company wants to store each employee’s personal details (name and age), their employee ID (empId), and, if the employee is a manager, the number of members in their team (teamSize). Implement multi-level inheritance using the following class hierarchy:

 **Person → Employee → Manager** 

Create the following 2 classes:

 **Employee** (inherits from Person): Has a method setEmpId() that accepts the employee ID and stores it.

 **Manager**  (inherits from Employee): Has the following methods:

- setTeamSize() accepts the number of team members and stores it.
- display() prints name, age, empId and teamSize, separated by spaces.

 **Note:** 

- The Person class is already implemented. It stores name and age and provides a method setPersonDetails() to set them. You do not need to implement this class.
- The driver code creates an object of the Manager class, sets the name, age, employee ID and team size, and calls display() to print the result.

 **Examples:** 

```
Input: name = "Amit", age = 25, empId = 1, teamSize = 5
Output: Amit 25 1 5
Explanation: Name is Amit, age is 25, Employee ID is 1 and the manager has 5 members in the team.
```

```
Input: name = "Neha", age = 34, empId = 102, teamSize = 12
Output: Neha 34 102 12
Explanation: Name is Neha, age is 34, Employee ID is 102 and the manager has 12 members in the team.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T15:06:17.947Z  

```java
class Person {
    protected String name;
    protected int age;

    public void setPersonDetails(String n, int a) {
        name = n;
        age = a;
    }
}

class Employee extends Person {
    protected int id;
    
    // Add setEmpId() method here
    public void setEmpId(int id) {
        this.id = id;
    }
}

class Manager extends Employee {
    protected int teamSize;
    // Add setTeamSize() and display() methods here
    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }
    
    public void display() {
        System.out.println(name + " " + age + " " + id + " " + teamSize);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/c-multi-level-inheritance/1)