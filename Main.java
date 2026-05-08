public class Main {

    public static void main(String[] args) {

        Customer customer1 = new Customer(
                "C001",
                "Rahul",
                "9876543210",
                "rahul@mail.com");

        SavingsAccount savings = new SavingsAccount("SA101", 5000);
        CurrentAccount current = new CurrentAccount("CA201", 3000);

        // Customer opens accounts
        customer1.addAccount(savings);
        customer1.addAccount(current);

        // Perform operations
        savings.deposit(2000);
        savings.withdraw(1500);

        current.withdraw(6000);

        // Record a transaction
        Transaction t1 = new Transaction("T001", 1500, "Withdraw");

        Bank bank = new Bank("MyBank");
        bank.recordTransaction(t1);

        // ATM operations
        ATM atm = new ATM();
        atm.depositCash(savings, 1000);

        // Employee assists
        Employees emp = new Employees("E001", "Amit");
        emp.approveLoan(customer1);

        // List customers
        bank.listCustomers();
    }
}