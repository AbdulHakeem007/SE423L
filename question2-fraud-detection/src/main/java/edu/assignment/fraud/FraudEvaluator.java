package edu.assignment.fraud;
public interface FraudEvaluator { boolean isFraudulent(Transaction transaction) throws FraudEvaluationException; }
