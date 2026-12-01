# Day-12 — Functional Programming

## Workbook topic
**Functional Programming** (Week 3, Sprint 2; Module 2)

### Sub-topics
- Lambda expressions
- Functional interfaces: Predicate, Function, Consumer, Supplier
- Method references

### Key concepts
Lambda syntax and effectively-final capture; built-in functional interfaces and composition (`and`, `or`, `negate`, `andThen`, `compose`); four kinds of method references; writing your own `@FunctionalInterface`.

## Hands-on task — Product Filter Engine
Filter a product list using composed Predicates (price, category, in-stock), transform values with Function chains, print with Consumer, create defaults with Supplier, and rewrite lambdas that can be method references.

Run:
```bash
cd code
javac FilterEngine.java
java FilterEngine
```

## Project task
Replace anonymous classes / if-ladders in your project with lambdas; express your Strategy implementations as lambdas where suitable.

**Deliverable:** `FilterEngine.java`  
**Git commit:** `day-12: functional-programming`  
**Done when:** No anonymous inner classes remain where a lambda fits.
