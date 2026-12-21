package edu.assignment.fraud;
import java.math.BigDecimal;
public class FraudDemo {
    public static void main(String[] args) {
        TransactionProcessor processor = new TransactionProcessor(new RuleBasedFraudEvaluator(), new AuditLog());
        Transaction[] transactions = {
            new Transaction("TX1", "AC1", new BigDecimal("250"), "UK"),
            new Transaction("TX2", "AC2", new BigDecimal("12000"), "US"),
            new Transaction("TX3", "AC3", new BigDecimal("500"), "UNKNOWN")
        };
        for (Transaction transaction : transactions) {
            System.out.println(transaction.id() + " accepted=" + processor.process(transaction));
        }
    }
}
