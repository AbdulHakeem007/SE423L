package edu.assignment.bank;
import java.math.BigDecimal;
public record Transaction(String id, String accountId, BigDecimal amount, TransactionType type) {
    public Transaction {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Transaction id is required");
        if (accountId == null || accountId.isBlank()) throw new IllegalArgumentException("Account id is required");
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (type == null) throw new IllegalArgumentException("Transaction type is required");
    }
}
