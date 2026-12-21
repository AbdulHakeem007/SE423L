package edu.assignment.fraud;
import java.math.BigDecimal;
public class RuleBasedFraudEvaluator implements FraudEvaluator {
    @Override
    public boolean isFraudulent(Transaction transaction) {
        if (transaction == null) throw new FraudEvaluationException("Cannot evaluate a null transaction", new IllegalArgumentException());
        return transaction.amount().compareTo(new BigDecimal("10000")) > 0
            || "UNKNOWN".equalsIgnoreCase(transaction.country());
    }
}
