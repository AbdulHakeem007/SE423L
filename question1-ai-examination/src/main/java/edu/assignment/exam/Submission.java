package edu.assignment.exam;

import java.time.Instant;
import java.util.Map;

public record Submission(String studentId, String examId, Map<String, Integer> answers, Instant submittedAt) {
    public Submission {
        if (studentId == null || studentId.isBlank()) throw new IllegalArgumentException("Student id is required");
        if (examId == null || examId.isBlank()) throw new IllegalArgumentException("Exam id is required");
        if (answers == null) throw new IllegalArgumentException("Answers are required");
        answers = Map.copyOf(answers);
    }
}
