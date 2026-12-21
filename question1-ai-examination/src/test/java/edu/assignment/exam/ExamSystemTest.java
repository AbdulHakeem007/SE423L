package edu.assignment.exam;

import org.junit.jupiter.api.Test;
import java.time.Instant;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class ExamSystemTest {
    private Exam exam() {
        return new Exam("EX1", Instant.now().plusSeconds(60),
            Map.of("Q1", 1, "Q2", 2));
    }

    @Test void validSubmissionIsAccepted() throws Exception {
        Submission s = new SubmissionService(exam()).submit("S1", Map.of("Q1", 1));
        assertEquals("S1", s.studentId());
    }

    @Test void duplicateSubmissionIsRejected() throws Exception {
        SubmissionService service = new SubmissionService(exam());
        service.submit("S1", Map.of("Q1", 1));
        assertThrows(SubmissionException.class, () -> service.submit("S1", Map.of("Q1", 1)));
    }

    @Test void deadlineIsEnforced() throws Exception {
        Exam expired = new Exam("EX2", Instant.now().minusSeconds(1), Map.of("Q1", 1));
        SubmissionService service = new SubmissionService(expired);
        assertThrows(SubmissionException.class, () -> service.submit("S1", Map.of("Q1", 1)));
    }

    @Test void resultCalculationIsCorrect() throws Exception {
        Exam exam = exam();
        Submission submission = new Submission("S1", "EX1", Map.of("Q1", 1, "Q2", 9), Instant.now());
        Result result = new ResultGenerator().generateAsync(exam, submission).join();
        assertEquals(1, result.score());
        assertEquals(50, result.percentage());
    }

    @Test void missingAnswerCountsWrong() {
        Submission submission = new Submission("S2", "EX1", Map.of(), Instant.now());
        Result result = new ResultGenerator().generateAsync(exam(), submission).join();
        assertEquals(0, result.score());
    }
}
