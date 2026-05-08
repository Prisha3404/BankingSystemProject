// Immutable class: Transaction records cannot be changed once created
public final class Transaction {
    private final String transactionId;
    private final double amount;
    private final String type; // e.g., "Deposit", "Withdrawal", "Transfer"

    public Transaction(String transactionId, double amount, String type) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.type = type;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public double getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }
}