# Day 9 – Generics

## Topic
Generics basics; bounded types; wildcards; try-with-resources.

## Daily hands-on task: Generic Toolkit
This follows the Daily Plan in PROJECT LIST & RUBRICS (3). It demonstrates:
- Pair<K,V>, a generic key/value pair.
- Box<T extends Number>, a bounded generic class.
- <T extends Comparable<T>> max(), a bounded generic method.
- Wildcard methods using PECS (? extends to produce/read, ? super to consume/write).
- Reading products.csv with try-with-resources.
- A custom AutoCloseable resource that demonstrates reverse close order.

## Project task: generic repository
- CrudRepository<T,ID> defines reusable CRUD operations.
- InMemoryRepository<T,ID> implements the contract using an ID extractor.
This is a reusable standalone template; it has not yet been integrated into the hotel-booking source code.

## Run (JDK 21)
From this folder:
```bash
javac -Xlint:all -Werror -d out code/*.java
java -cp out GenericToolkit data/products.csv
```

## Deliverables
- code/GenericToolkit.java
- code/CrudRepository.java
- code/InMemoryRepository.java
- data/products.csv
- output/output.txt

## Done When
No raw types or unchecked warnings. The compile command treats warnings as errors.
