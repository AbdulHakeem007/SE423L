package edu.assignment.bank;
public class BillPaymentProcessor implements TransactionProcessor {
    public String process(Transaction transaction) {
        return "BILL PAID: " + transaction.amount() + " for account " + transaction.accountId();
    }
}
