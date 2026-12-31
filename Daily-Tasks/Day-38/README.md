# Day 38 – SOLID Principle and Strategy Design Pattern

## Topics Covered
1. Identify a Single Responsibility Principle (SRP) violation.
2. Apply the Strategy Design Pattern for interchangeable discount algorithms.

## 1. Single Responsibility Principle (SRP)

The Single Responsibility Principle says that a class should have one main responsibility, or one reason to change.

### Problem
An `OrderProcessor` that validates input, saves an order, and sends an email has three responsibilities. Changes to validation rules, database operations, or email requirements all affect the same class.

### Solution
Separate the responsibilities:
- `OrderValidator` – validates the order.
- `OrderRepository` – saves the order.
- `EmailService` – sends confirmation.
- `OrderService` – coordinates the workflow.

This example uses an in-memory repository and console email service, so it runs without a database or email server.

## 2. Strategy Design Pattern

The Strategy Pattern defines a family of algorithms, puts each algorithm in a separate class, and makes them interchangeable.

An online store may offer no discount, 10% discount, or 20% discount. Each rule is a separate strategy, and the calculator uses the selected strategy without changing its calculation workflow.

### Classes
- `DiscountStrategy` – common interface.
- `NoDiscount`, `TenPercentDiscount`, `TwentyPercentDiscount` – discount algorithms.
- `DiscountCalculator` – uses the selected strategy.

## How to Run

Requirements: Java 17 or later.

Open a terminal inside the `code` folder:

```bash
javac *.java
java Main
```

## Key Takeaways
- SRP keeps each class focused on one responsibility.
- Separating validation, persistence, and notification makes changes safer.
- Strategy Pattern supports interchangeable algorithms.
- New discount rules can be added by implementing `DiscountStrategy`, without rewriting `DiscountCalculator`.
