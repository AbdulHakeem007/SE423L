package edu.assignment.exam;

import java.time.Instant;
import java.util.Map;

public record Exam(String id, Instant deadline, Map<String, Integer> answerKey) {
    public Exam {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Exam id is required");
        if (deadline == null) throw new IllegalArgumentException("Deadline is required");
        if (answerKey == null) throw new IllegalArgumentException("Answer key is required");
        answerKey = Map.copyOf(answerKey);
    }
}
