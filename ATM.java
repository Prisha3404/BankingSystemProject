// ATM demonstrates Association with Account
public class ATM {

    public void depositCash(Account account, double amount) {
        account.deposit(amount);
        System.out.println("ATM deposited " + amount + " into account " + account.accountNumber);
    }

    public void withdrawCash(Account account, double amount) {
        account.withdraw(amount);
        System.out.println("ATM withdrew " + amount + " from account " + account.accountNumber);
    }
}
    