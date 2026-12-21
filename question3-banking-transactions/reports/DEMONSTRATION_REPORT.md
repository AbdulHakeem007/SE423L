# Question 3 - Banking System Demonstration

## Abstraction and modular structure
The `TransactionProcessor` interface separates transaction processing from validation and initiation. Each type has an independent implementation. `BankingService` is coupled only to the abstraction and uses an `EnumMap` for dispatch.

## Concurrency evidence
The demo submits six transactions to a fixed four-thread executor. Maven output displays transactions processed across four `pool-3-thread-*` worker names.

## Test evidence
- JUnit tests: 3
- Failures: 0
- Errors: 0
- Covered: three transaction types, zero amount, processing limit.
