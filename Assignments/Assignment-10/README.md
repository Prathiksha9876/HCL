# Assignment 10 – SOLID Principles and Design Patterns

## Objectives
1. Identify and refactor a class that validates input, accesses the database, and sends email.
2. Implement a Strategy interface with interchangeable algorithms.
3. Use constructor injection so a service depends on an abstraction.
4. Identify suitable use cases for Factory, Adapter, Repository, and Builder patterns.
5. Explain why patterns should be introduced only when they solve a real design problem.

## 1. Single Responsibility Principle (SRP)

### Violation
A class that validates an order, saves it to a database, and sends a confirmation email has multiple responsibilities. It has multiple reasons to change:
- Validation rules may change.
- Database technology or persistence rules may change.
- Email provider or message format may change.

### Refactoring
The example separates these responsibilities:
- `OrderValidator` validates the order.
- `OrderRepository` represents the persistence abstraction.
- `InMemoryOrderRepository` provides a simple demonstration implementation.
- `EmailService` handles confirmation notifications.
- `OrderService` coordinates the process.

The repository is in-memory for this standalone assignment. In a real application, it could be implemented using Spring Data JPA and a database.

## 2. Strategy Design Pattern

The Strategy Pattern defines a common interface for a family of algorithms. Each algorithm is implemented separately and can be selected without changing the service that uses it.

This assignment provides:
- `NoDiscountStrategy`
- `PercentageDiscountStrategy`

Both implement `DiscountStrategy`. `CheckoutService` receives the interface through its constructor, not a concrete strategy class.

## 3. Constructor Injection and Abstraction

`CheckoutService` receives `DiscountStrategy` and `OrderRepository` through its constructor. It therefore depends on abstractions rather than creating concrete implementations internally.

This makes the service easier to test and allows implementations to be replaced.

## 4. Appropriate Use Cases for Other Patterns

| Pattern | Appropriate use case |
| --- | --- |
| Factory | Creating the correct payment processor based on a payment type such as card or UPI. |
| Adapter | Integrating a third-party shipping API whose method names or data format differ from the application's interface. |
| Repository | Hiding database queries behind methods such as `findById` and `save`, keeping persistence logic out of business services. |
| Builder | Constructing a complex hotel reservation request with optional details such as special requests, coupon code, and guest preferences. |

These are use cases, not a requirement to implement every pattern in this small example.

## 5. Why Not to Use Patterns Without a Need?

A design pattern is a reusable solution to a recurring design problem, not a rule that every class must follow.

Introducing a pattern when a simple method or class is enough can:
- Add unnecessary interfaces and classes.
- Make the flow harder to understand.
- Increase the number of files and maintenance work.
- Make debugging and onboarding more difficult.

Use a pattern when it reduces coupling, clarifies responsibilities, or makes likely changes easier. Prefer the simplest design that meets the actual requirement.

## How to Run

Requirements: Java 17 or later.

Open a terminal in the `code` folder and run:

```bash
javac *.java
java Main
```

## Summary
- SRP means a class should have one main responsibility and one primary reason to change.
- Strategy makes algorithms interchangeable through a shared interface.
- Constructor injection supplies dependencies from outside the class.
- Factory, Adapter, Repository, and Builder solve different design problems.
- Patterns should improve clarity and flexibility, not add complexity without benefit.
