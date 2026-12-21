package edu.assignment.fraud;
public class TransactionProcessor {
    private final FraudEvaluator evaluator;
    private final AuditLog audit;
    public TransactionProcessor(FraudEvaluator evaluator, AuditLog audit) {
        if (evaluator == null) throw new IllegalArgumentException("Evaluator is required");
        if (audit == null) throw new IllegalArgumentException("Audit log is required");
        this.evaluator = evaluator; this.audit = audit;
    }
    public boolean process(Transaction transaction) {
        if (transaction == null) throw new InvalidTransactionException("Transaction is missing");
        try {
            boolean fraudulent = evaluator.isFraudulent(transaction);
            if (fraudulent) { audit.rejected(transaction, "AI_FRAUD_RULE"); return false; }
            audit.accepted(transaction); return true;
        } catch (FraudEvaluationException e) {
            audit.rejected(transaction, "EVALUATION_FAILURE_FAIL_SAFE");
            throw e;
        }
    }
}
