package edu.assignment.fraud;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FraudDetectionTest {
    @Test void validTransactionAtNormalAmount() {
        assertEquals("UK", new Transaction("T1", "A1", new BigDecimal("9999"), "UK").country());
    }

    @Test void invalidZeroAmountIsRejected() {
        assertThrows(InvalidTransactionException.class,
            () -> new Transaction("T1", "A1", BigDecimal.ZERO, "UK"));
    }

    @Test void missingAccountInformationIsRejected() {
        assertThrows(InvalidTransactionException.class,
            () -> new Transaction("T1", "", new BigDecimal("10"), "UK"));
    }

    @Test void boundaryExactly10000IsNotFraudulent() {
        RuleBasedFraudEvaluator evaluator = new RuleBasedFraudEvaluator();
        assertFalse(evaluator.isFraudulent(
            new Transaction("T1", "A1", new BigDecimal("10000"), "UK")));
    }

    @Test void amountAbove10000IsFraudulent() {
        RuleBasedFraudEvaluator evaluator = new RuleBasedFraudEvaluator();
        assertTrue(evaluator.isFraudulent(
            new Transaction("T2", "A1", new BigDecimal("10000.01"), "UK")));
    }

    @Test void mockEvaluatorInteractionIsVerified() {
        FraudEvaluator mockEvaluator = mock(FraudEvaluator.class);
        AuditLog spyAudit = spy(new AuditLog());
        Transaction tx = new Transaction("T3", "A1", new BigDecimal("50"), "UK");
        when(mockEvaluator.isFraudulent(tx)).thenReturn(true);
        assertFalse(new TransactionProcessor(mockEvaluator, spyAudit).process(tx));
        verify(mockEvaluator).isFraudulent(tx);
        verify(spyAudit).rejected(eq(tx), eq("AI_FRAUD_RULE"));
    }

    @Test void evaluatorFailureFailsSafe() {
        FraudEvaluator failing = transaction -> { throw new FraudEvaluationException("AI unavailable", new RuntimeException()); };
        Transaction tx = new Transaction("T4", "A1", new BigDecimal("50"), "UK");
        assertThrows(FraudEvaluationException.class,
            () -> new TransactionProcessor(failing, new AuditLog()).process(tx));
    }

    @Test void processorAndEvaluatorIntegration() {
        TransactionProcessor processor =
            new TransactionProcessor(new RuleBasedFraudEvaluator(), new AuditLog());
        assertTrue(processor.process(new Transaction("T5", "A1", new BigDecimal("499"), "UK")));
        assertFalse(processor.process(new Transaction("T6", "A1", new BigDecimal("50000"), "UK")));
    }
}
