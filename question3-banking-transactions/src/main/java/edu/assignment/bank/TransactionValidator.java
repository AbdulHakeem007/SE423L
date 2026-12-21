package edu.assignment.bank;
public class TransactionValidator {
    public void validate(Transaction transaction) {
        if (transaction == null) throw new IllegalArgumentException("Transaction cannot be null");
        if (transaction.amount().compareTo(java.math.BigDecimal.valueOf(1_000_000)) > 0)
            throw new IllegalArgumentException("Amount exceeds processing limit");
    }
}
