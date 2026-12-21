package edu.assignment.bank;
public class FundTransferProcessor implements TransactionProcessor {
    public String process(Transaction transaction) {
        return "FUNDS TRANSFERRED: " + transaction.amount() + " from " + transaction.accountId();
    }
}
