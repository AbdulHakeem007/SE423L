package edu.assignment.bank;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
public class BankingDemo {
    public static void main(String[] args) throws Exception {
        try (BankingService service = new BankingService()) {
            List<Transaction> requests = List.of(
                new Transaction("TX1", "AC1", new BigDecimal("500"), TransactionType.FUND_TRANSFER),
                new Transaction("TX2", "AC2", new BigDecimal("125"), TransactionType.BILL_PAYMENT),
                new Transaction("TX3", "AC3", new BigDecimal("300"), TransactionType.CASH_WITHDRAWAL),
                new Transaction("TX4", "AC1", new BigDecimal("750"), TransactionType.FUND_TRANSFER),
                new Transaction("TX5", "AC2", new BigDecimal("80"), TransactionType.BILL_PAYMENT),
                new Transaction("TX6", "AC3", new BigDecimal("200"), TransactionType.CASH_WITHDRAWAL));
            List<Future<String>> futures = new ArrayList<>();
            for (Transaction request : requests) futures.add(service.submit(request));
            for (Future<String> future : futures) System.out.println(future.get());
        }
    }
}
