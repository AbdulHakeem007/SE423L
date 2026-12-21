package edu.assignment.bank;
public class CashWithdrawalProcessor implements TransactionProcessor {
    public String process(Transaction transaction) {
        return "CASH WITHDRAWN: " + transaction.amount() + " from " + transaction.accountId();
    }
}
