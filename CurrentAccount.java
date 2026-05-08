// CurrentAccount demonstrates Inheritance + Polymorphism
public class CurrentAccount extends Account {

    private double overdraftLimit = 5000; // allows overdraft up to 5000

    public CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance() + overdraftLimit) {
            // safely reduce balance using deposit(-amount)
            deposit(-amount);
            System.out.println("Withdrawn from Current Account: " + amount);
        } else {
            System.out.println("Overdraft Limit Exceeded.");
        }
    }

    @Override
    public double calculateInterest() {
        // Current accounts typically don’t earn interest
        return 0.0;
    }
}