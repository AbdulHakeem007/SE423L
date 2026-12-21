package edu.assignment.exam;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class AnswerEvaluator {
    public CompletableFuture<Integer> evaluateAsync(Submission submission, Exam exam) {
        return CompletableFuture.supplyAsync(() -> {
            int score = 0;
            for (Map.Entry<String, Integer> expected : exam.answerKey().entrySet()) {
                Integer actual = submission.answers().get(expected.getKey());
                if (actual != null && actual.equals(expected.getValue())) score++;
            }
            return score;
        });
    }
}
