# Static Method

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Implement a class  **BankAccount**  to manage individual bank accounts and keep track of the total amount deposited across all accounts.

The class should support the following:

- BankAccount(id): Constructor creates a bank account with the given ID and an initial balance of 0.
- deposit(amount): Adds the given amount to the account's balance and updates the total amount deposited across all accounts.
- balance: An instance variable that stores the current balance of an individual account.
- totalDeposits: A static variable shared by all bank accounts that stores the total amount deposited across all accounts. It is already declared and initialized to 0 in the provided class declaration.
- getBalance(): Returns the current balance of that account.
- getTotalDeposits(): A static method that returns the total amount deposited across all accounts.

The driver code creates n bank accounts with IDs from 1 to n, then processes q  **queries[][]** :

- 1 x amount: Deposits the given amount into account x.
- 2 x: Prints the balance of account x.
- 3: Prints the total amount deposited across all accounts using BankAccount::getTotalDeposits().

 **Note:** 

- The static variable totalDeposits is already declared and initialized to 0. You only need to implement the required constructor and methods.
- Static methods are called using the class name. Every class name, method name, and variable name in your code must be exactly the same as mentioned in the question, since the driver code depends on them.

 **Examples:** 

```
Input: n = 3, q = 6, queries = [[1, 1, 500], [1, 2, 300], [2, 1], [3], [1, 1, 200], [3]]
Output: 500 800 1000
Explanation: 
Account 1 receives a deposit of 500, and account 2 receives a deposit of 300. 
Query [2, 1] returns 500 (balance of account 1). 
Query [3] returns 800 (total deposits across all accounts). 
Then, account 1 receives another deposit of 200. 
The final query [3] returns 1000 (total deposits across all accounts).
```

```
Input: n = 4, q = 7, queries = [[1, 3, 1000], [1, 4, 500], [1, 3, 250], [2, 3], [2, 4], [3], [2, 1]]
Output: 1250 500 1750 0
Explanation: 
Account 3 receives deposits of 1000 and 250, while account 4 receives a deposit of 500. 
Query [2, 3] returns 1250 (balance of account 3), and query [2, 4] returns 500 (balance of account 4). 
Query [3] returns 1750 (total deposits across all accounts). 
Finally, query [2, 1] returns 0 because no deposit has been made into account 1.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T14:49:28.490Z  

```java
class BankAccount {
    // Code Here
    private int id;
    private long balance;
    public static long totalDeposits = 0;
    
    BankAccount(int id) {
        // Code Here
        this.id = id;    
        this.balance = 0;
    }

    void deposit(int amount) {
        // Code Here
        this.balance += amount;
        totalDeposits += amount;
    }

    int getBalance() {
        // Code Here
        return (int) this.balance;
    }

    static int getTotalDeposits() {
        // Code Here
        return (int) totalDeposits;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/static-method-in-python/1)