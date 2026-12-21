package edu.assignment.exam;

import java.time.Instant;
import java.util.Set;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

public class SubmissionService {
    private final Exam exam;
    private final Set<String> submittedStudents = ConcurrentHashMap.newKeySet();
    private final ReentrantLock submissionLock = new ReentrantLock();
    private final Semaphore capacity = new Semaphore(100);

    public SubmissionService(Exam exam) { this.exam = exam; }

    public Submission submit(String studentId, Map<String, Integer> answers) throws InterruptedException {
        submissionLock.lock();
        try {
            if (!capacity.tryAcquire()) throw new SubmissionException("Submission capacity is full");
            if (!submittedStudents.add(studentId)) throw new SubmissionException("Duplicate submission for " + studentId);
            Instant now = Instant.now();
            if (now.isAfter(exam.deadline())) throw new SubmissionException("Submission deadline has passed");
            return new Submission(studentId, exam.id(), answers, now);
        } finally {
            submissionLock.unlock();
        }
    }
}
