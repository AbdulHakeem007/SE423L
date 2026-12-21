package edu.assignment.exam;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;

public class ExamDemo {
    public static void main(String[] args) throws Exception {
        Exam exam = new Exam("EX-101", Instant.now().plusSeconds(300),
            Map.of("Q1", 1, "Q2", 2, "Q3", 3));
        SubmissionService submissions = new SubmissionService(exam);
        ExecutorService pool = Executors.newFixedThreadPool(8);
        BlockingQueue<Submission> queue = new ArrayBlockingQueue<>(100);

        List<CompletableFuture<Void>> producers = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            final int student = i;
            producers.add(CompletableFuture.runAsync(() -> {
                try {
                    queue.put(submissions.submit("S-" + student, Map.of("Q1", 1, "Q2", 4, "Q3", 3)));
                } catch (Exception e) { System.out.println(e.getMessage()); }
            }, pool));
        }

        Thread consumer = new Thread(() -> {
            try (ResultGenerator generator = new ResultGenerator()) {
                for (int i = 0; i < 20; i++) {
                    Submission s = queue.poll(5, TimeUnit.SECONDS);
                    if (s != null) {
                        Result r = generator.generateAsync(exam, s).get();
                        System.out.printf("Student=%s Score=%d/%d%n", r.studentId(), r.score(), r.total());
                    }
                }
            } catch (Exception e) { throw new RuntimeException(e); }
        });
        consumer.start();
        CompletableFuture.allOf(producers.toArray(new CompletableFuture[0])).join();
        consumer.join();
        pool.shutdown();
        System.out.println("Concurrent submission and asynchronous evaluation completed.");
    }
}
