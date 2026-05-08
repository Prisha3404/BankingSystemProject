import java.util.ArrayList;
import java.util.List;

// Customer demonstrates Aggregation
public class Customer {
    private String customerId;
    private String name;
    private String phone;
    private String email;
    private List<Account> accounts; // aggregation: customer has accounts

    public Customer(String customerId, String name, String phone, String email) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.accounts = new ArrayList<>();
    }

    // Getters
    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    // Account management
    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println(name + " opened an account: " + account.accountNumber);
    }

    public void removeAccount(Account account) {
        accounts.remove(account);
        System.out.println(name + " closed an account: " + account.accountNumber);
    }

    public List<Account> getAccounts() {
        return accounts;
    }
}