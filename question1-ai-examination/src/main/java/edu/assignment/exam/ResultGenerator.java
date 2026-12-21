package edu.assignment.exam;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ResultGenerator implements AutoCloseable {
    private final AnswerEvaluator evaluator = new AnswerEvaluator();
    private final ExecutorService workers = Executors.newFixedThreadPool(4);

    public CompletableFuture<Result> generateAsync(Exam exam, Submission submission) {
        return evaluator.evaluateAsync(submission, exam).thenApplyAsync(score ->
            new Result(submission.studentId(), submission.examId(), score,
                exam.answerKey().size(), score * 100 / exam.answerKey().size()), workers);
    }

    public List<CompletableFuture<Result>> generateMany(Exam exam, List<Submission> submissions) {
        List<CompletableFuture<Result>> futures = new ArrayList<>();
        for (Submission submission : submissions) futures.add(generateAsync(exam, submission));
        return futures;
    }

    @Override public void close() { workers.shutdownNow(); }
}
