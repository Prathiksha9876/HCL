# Day-13 — Streams API

## Workbook topic
**Streams API** (Week 3, Sprint 2; Module 2)

### Sub-topics
- Stream creation
- Intermediate and terminal operations
- Collectors API
- Parallel streams awareness

### Key concepts
Creating streams; `filter`, `map`, `flatMap`, `sorted`, `distinct`, `limit`; `reduce`, `collect`, `count`, `anyMatch`; Collectors `groupingBy`, `partitioningBy`, `toMap`, `joining`, `summarizing`; laziness; when parallel streams help or hurt.

## Hands-on task — Sales Analytics
Analyse 1,000 sample orders to calculate revenue by category, top 3 customers, orders partitioned by status, average basket size, and a comma-joined distinct product list. The Java implementation uses Streams and Collectors, retaining exact decimal arithmetic for monetary totals.

Run:
```bash
cd code
javac SalesAnalytics.java
java SalesAnalytics
```

## Project task
Rewrite all project reports with Streams (see the “Streams” item in your Concept Hooks).

**Deliverables:** `SalesAnalytics.java`; refactored reports  
**Git commit:** `day-13: streams-api`  
**Done when:** Every report uses Collectors; no external mutation inside streams.
