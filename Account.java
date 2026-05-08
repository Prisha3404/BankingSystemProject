// Abstract base class demonstrating Abstraction + Encapsulation
public abstract class Account {
    protected String accountNumber; // accessible to subclasses
    private double balance;         // encapsulated

    // Constructor
    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Private setter ensures controlled modification
    private void setBalance(double balance) {
        this.balance = balance;
    }

    // Deposit method
    public void deposit(double amount) {
        setBalance(getBalance() + amount);
        System.out.println("Deposited: " + amount);
    }

    // Abstract method: must be implemented by subclasses
    public abstract void withdraw(double amount);

    // Optional abstract method for interest calculation
    public abstract double calculateInterest();

    // Transfer method
    public void transfer(Account toAccount, double amount) {
        this.withdraw(amount);          // withdraw from current account
        toAccount.deposit(amount);      // deposit into target account
        System.out.println("Transfer successful.");
    }
}