# Encapsulation in OOP

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Implement a Person class that demonstrates encapsulation. This class should have two “private” attributes:

- name (string) with a default value of “Guest”.
- age (integer) with a default value of 18.

The class should provide public methods to access and modify these private attributes:

- Getter Methods: getName() and getAge()
- Setter Methods: setName(name) and setAge(age)

 **Note:**  You only need to implement the Person class. Input reading, method calls, and printing the output are all handled by the driver code.

 **Example:** 

```
Input: Function calls: [Person(), getName(), setName("John"), setAge(21), getName(), getAge()]
Output: Guest John 21
Explanation: A new Person starts with the default name “Guest”. After the setters, the name becomes “John” and the age becomes 21.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-01T05:22:50.148Z  

```java
class Person {
    // Code Here
    String name = "Guest";
    int age = 18;
    
    public String getName() {
        return this.name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return this.age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/encapsulation-in-python/1)