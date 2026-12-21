# AI-Based Fraud Detection System

Java 17 / Maven refactoring and defensive programming example.

## Run
```powershell
mvn clean verify
mvn exec:java "-Dexec.mainClass=edu.assignment.fraud.FraudDemo"
```

## Refactoring and code smells
1. **Feature Envy / rule spread** - rules were consolidated in `RuleBasedFraudEvaluator`.
2. **Duplicated validation/rejection logic** - moved to record constructors and `TransactionProcessor`.
3. **Long processor with mixed concerns** - split audit logging, validation, and evaluation responsibilities.

## Defensive behavior
`Transaction` validates missing account information and non-positive amounts. `TransactionProcessor` fails fast for null transactions and fails safe when AI evaluation throws, rejecting and auditing the transaction.
