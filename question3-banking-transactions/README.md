# Banking Transaction Processing System

Java 17 / Maven application demonstrating abstraction, encapsulation, and concurrent processing.

## Run
```powershell
mvn clean verify
mvn exec:java "-Dexec.mainClass=edu.assignment.bank.BankingDemo"
```

## Structure
- `Transaction`: immutable, encapsulated transaction data.
- `TransactionValidator`: initiation validation.
- `TransactionProcessor`: abstraction implemented by transfer, bill, and withdrawal processors.
- `BankingService`: thread-pool integration, validation, and processor dispatch.
- `BankingDemo`: demonstrates six transactions and multiple worker threads.
