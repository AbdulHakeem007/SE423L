package edu.assignment.bank;
import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
public class BankingService implements AutoCloseable {
    private final TransactionValidator validator = new TransactionValidator();
    private final ExecutorService pool = Executors.newFixedThreadPool(4);
    private final Map<TransactionType, TransactionProcessor> processors =
        new EnumMap<>(TransactionType.class);
    public BankingService() {
        processors.put(TransactionType.FUND_TRANSFER, new FundTransferProcessor());
        processors.put(TransactionType.BILL_PAYMENT, new BillPaymentProcessor());
        processors.put(TransactionType.CASH_WITHDRAWAL, new CashWithdrawalProcessor());
    }
    public Future<String> submit(Transaction transaction) {
        return pool.submit(() -> {
            validator.validate(transaction);
            String result = processors.get(transaction.type()).process(transaction);
            Thread.sleep(100);
            return transaction.id() + ": " + result + " [thread=" + Thread.currentThread().getName() + "]";
        });
    }
    @Override public void close() { pool.shutdownNow(); }
}
