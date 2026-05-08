// SavingsAccount demonstrates Inheritance + Polymorphism
public class SavingsAccount extends Account {

    private static final double INTEREST_RATE = 0.04; // 4% annual interest

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance()) {
            // use deposit(-amount) trick to reduce balance safely
            deposit(-amount);
            System.out.println("Withdrawn from Savings: " + amount);
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE;
    }
}