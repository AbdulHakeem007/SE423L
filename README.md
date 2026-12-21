# SE423L — Software Construction & Development Lab

Coursework repository for **SE423** (Software Construction and Development) at GIKI.

## Elevator pitch
Consolidated Java lab solutions demonstrating SOLID principles and classic design patterns in a single runnable console project, plus lab PDFs and exam prep notes.

## Contents
| Path | Description |
|---|---|
| `AllLabTaskSolutions.java` | Runnable solutions for labs 1–6 (creational, structural, behavioral patterns) |
| `SE423_Lab_*.pdf` | Lab handouts |
| `SE423_Exam.txt` | Personal exam prep / prompt templates (study aid) |

## Patterns covered
Factory Method, Abstract Factory, Builder, Prototype, Singleton, Adapter, Decorator, Facade, Composite, Proxy, Strategy, Observer, Command, Template Method, State, Iterator, and decoupling examples.

## Run
```bash
javac AllLabTaskSolutions.java
java AllLabTaskSolutions
```
Toggle individual demos inside `main` if you prefer running one section at a time.

## Note
This is an **academic lab archive**, not a production application.

## Java Assignment Projects

| Project | Main implementation |
|---|---|
| `question1-ai-examination` | AI-based online examination system |
| `question2-fraud-detection` | Fraud detection refactoring and defensive programming |
| `question3-banking-transactions` | Concurrent banking transaction processing |

The consolidated Word report is available as `2023007_LabFinalReport.docx`.

### Build and test

Each project is a Maven project using Java 17:

```bash
cd question1-ai-examination && mvn clean verify
cd ../question2-fraud-detection && mvn clean verify
cd ../question3-banking-transactions && mvn clean verify
```

GitHub Actions runs all three Maven builds automatically through `.github/workflows/ci.yml`.
The [SE423L repository](https://github.com/AbdulHakeem007/SE423L) contains all projects.
The [latest successful Actions run](https://github.com/AbdulHakeem007/SE423L/actions/runs/50735311591)
passed the AI Examination, Fraud Detection, and Banking Transactions jobs.

## GitHub Actions Success Evidence

The successful Actions run screenshot is stored at `GitHub-Actions-success.png`.
