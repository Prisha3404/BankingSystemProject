import java.util.ArrayList;
import java.util.List;

// Bank demonstrates Composition + Orchestration
public class Bank {

    private String bankName;
    private List<Customer> customers;
    private List<Transaction> transactions;

    public Bank(String bankName) {
        this.bankName = bankName;
        this.customers = new ArrayList<>();
        this.transactions = new ArrayList<>();
    }

    // Create a new account for a customer
    public void createAccount(Customer customer, Account account) {
        customer.addAccount(account);
        customers.add(customer);
        System.out.println("Account created for " + customer.getName());
    }

    // Authenticate user (simple demo)
    public void authenticateUser(Customer customer) {
        System.out.println("Authenticating user " + customer.getName());
        // In a real system, you’d check credentials here
    }

    // Record a transaction
    public void recordTransaction(Transaction transaction) {
        transactions.add(transaction);
        System.out.println("Processing transaction: " + transaction.getTransactionId());
    }

    // Show all customers
    public void listCustomers() {
        System.out.println("Bank Customers:");
        for (Customer c : customers) {
            System.out.println("- " + c.getName());
        }
    }
}