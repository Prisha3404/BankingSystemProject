#  Banking System Project
##  Overview
This project is a Java-based Banking System designed to demonstrate core **Object-Oriented Programming (OOP)** concepts through a real-world banking application.
The system models essential banking operations such as account creation, deposits, withdrawals, transactions, customer management, employee interactions, and ATM functionality.

## Features Implemented
###  Encapsulation
Private fields such as account balance are protected using getters and setters, ensuring controlled and secure access to data.

###  Inheritance
`SavingsAccount` and `CurrentAccount` inherit from the abstract `Account` class, allowing code reusability and logical hierarchy.

###  Polymorphism
The `withdraw()` method behaves differently depending on the account type, demonstrating runtime polymorphism.

###  Abstraction
The `Account` class is abstract, ensuring that all account types implement required methods while hiding unnecessary internal details.

###  Immutability
The `Transaction` class is designed using `final` fields and no setters, ensuring transaction records remain unchanged after creation.

###  Composition & Aggregation
* The **Bank** owns customers and transactions (**composition**)
* A **Customer** has one or more accounts (**aggregation**)

###  Association
* The **ATM** interacts with accounts for transactions
* **Employees** interact with customers for approvals and account handling

##  UML Diagrams
* **Class Diagram** — structure of classes and relationships
* **Sequence Diagrams** — deposit and withdrawal workflows
* **State Diagram** — account lifecycle
* **Use Case Diagram** — customer interactions with the system
* **Activity Diagram** — withdrawal process flow

All UML diagrams are available in the `docs/UML/` folder as `.puml` files.

##  How to Run
### Step 1: Navigate to the source folder
```bash
cd BankingSystemProject/src
```
### Step 2: Compile all Java files
```bash
javac *.java
```
### Step 3: Run the main program
```bash
java Main
```

The expected output includes:
* Account creation
* Deposits and withdrawals
* Transaction processing
* ATM operations
* Employee loan approvals
* Customer account management

## Future Improvements
* Adding exception handling for invalid operations
* Implementing transaction logging and audit trails
* Extending support for new account types (e.g., StudentAccount)
* Adding user authentication and PIN verification
* Creating a graphical user interface for better usability

## Conclusion
This Banking System project demonstrates how core OOP principles can be applied to solve real-world problems using Java.
