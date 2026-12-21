package edu.assignment.bank;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.concurrent.Future;
import static org.junit.jupiter.api.Assertions.*;
class BankingTransactionTest {
    @Test void threeTransactionTypesProcess() throws Exception {
        try (BankingService service = new BankingService()) {
            Future<String> transfer = service.submit(new Transaction("T1", "A1", new BigDecimal("100"), TransactionType.FUND_TRANSFER));
            Future<String> bill = service.submit(new Transaction("T2", "A2", new BigDecimal("50"), TransactionType.BILL_PAYMENT));
            Future<String> cash = service.submit(new Transaction("T3", "A3", new BigDecimal("75"), TransactionType.CASH_WITHDRAWAL));
            assertTrue(transfer.get().contains("FUNDS"));
            assertTrue(bill.get().contains("BILL"));
            assertTrue(cash.get().contains("CASH"));
        }
    }
    @Test void invalidAmountIsRejected() {
        assertThrows(IllegalArgumentException.class,
            () -> new Transaction("T4", "A1", BigDecimal.ZERO, TransactionType.BILL_PAYMENT));
    }
    @Test void validationLimitIsEnforced() {
        TransactionValidator validator = new TransactionValidator();
        Transaction tooLarge = new Transaction("T5", "A1", new BigDecimal("1000001"), TransactionType.FUND_TRANSFER);
        assertThrows(IllegalArgumentException.class, () -> validator.validate(tooLarge));
    }
}
