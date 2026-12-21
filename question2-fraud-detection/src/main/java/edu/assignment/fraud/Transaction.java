package edu.assignment.fraud;
import java.math.BigDecimal;
public record Transaction(String id, String accountId, BigDecimal amount, String country) {
    public Transaction {
        if (id == null || id.isBlank()) throw new InvalidTransactionException("Transaction id is required");
        if (accountId == null || accountId.isBlank()) throw new InvalidTransactionException("Account id is required");
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) throw new InvalidTransactionException("Amount must be positive");
        if (country == null || country.isBlank()) throw new InvalidTransactionException("Country is required");
    }
}
