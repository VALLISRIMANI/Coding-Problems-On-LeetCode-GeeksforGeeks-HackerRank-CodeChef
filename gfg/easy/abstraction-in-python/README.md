# Abstraction in OOP

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Implement classes  **Shape** and  **Square** to demonstrate abstraction.

- Shape is an abstract class with attribute color, a concrete method getColor() returning color and an abstract method getArea()
- Square inherits from Shape with attribute side (float), constructor with parameters color and side). The constructor calls super with color. The Square  class also has setter methods side, and method getArea() returning side * side.

 **Note:**  The driver code handles class instantiation and output printing.

 **Examples:** 

```
Input: color = "red", side = 5.0
Output: red 25.0
Explanation: Shape has color "red". Square inherits color "red", has side 5.0, and area 5.0 * 5.0 = 25.0.
```

```
Input: color = "blue", side = 2.5
Output: blue 6.25
Explanation: Shape has color "blue". Square inherits color "blue", has side 2.5, and area 2.5 * 2.5 = 6.25.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T15:01:55.920Z  

```java
abstract class Shape {
    // Code Here
    private String color;
    
    public Shape(String color) {
        this.color = color;
    }
    
    public String getColor() {
        return this.color;
    }
    
    public abstract double getArea();
}

class Square extends Shape {
    //Code Here
    private double side;
    
    public Square(String color, double side) {
        super(color);
        this.side = side;
    }
    
    public void setSide(float side) {
        this.side = side;
    }
    
    @Override
    public double getArea() {
        return this.side * this.side;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/abstraction-in-python/1)