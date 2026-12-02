# Day-10 – Memory Management

## Topic
Heap vs stack; garbage collection basics; common memory pitfalls.

## Daily hands-on task: Memory Lab
This task follows the `Daily Plan` in `PROJECT LIST & RUBRICS (3).xlsx`.

Complete and explain all five experiments:

1. **StackOverflowError:** run the recursion experiment with different `-Xss` sizes and compare the observed recursion depth/behaviour.
2. **OutOfMemoryError:** run the heap experiment with `-Xmx64m` and explain why retained objects exhaust the Java heap.
3. **String concatenation:** compare repeated `String +=` with `StringBuilder`; timings are machine/JVM dependent.
4. **Garbage collection:** enable `-Xlog:gc` and identify collection events in the log.
5. **Integer cache:** compare `Integer` references with `==` at 127 and 128, then compare values with `equals()`.

## Key concepts to explain
- Stack frames and local variables versus heap-allocated objects.
- Reachability and why unreachable objects become eligible for garbage collection.
- Young and old generations; minor and major/full GC at a conceptual level.
- Memory pitfalls: growing static collections, unclosed resources, string concatenation in loops, and wrapper comparison with `==`.

## Project task
Review the hotel booking project for memory pitfalls and draw a stack/heap diagram for one business method. A suggested method is `ReservationService.createReservation(...)`.

The diagram in `PROJECT-REVIEW.md` is an illustrative model. Confirm actual objects and call flow against the project source before treating it as an implementation diagram.

## Files
- `code/MemoryManagementLab.java` – runnable experiments.
- `output/experiment-results.txt` – local run observations and notes.
- `PROJECT-REVIEW.md` – memory review checklist and stack/heap diagram.

## Compile
Requires JDK 21 (the source uses switch expressions).

```bash
javac -Xlint:all -Werror -d out code/MemoryManagementLab.java
```

## Run each experiment
Run these commands from the Day-10 folder:

```bash
java -Xss256k -cp out MemoryManagementLab stack
java -Xss1m -cp out MemoryManagementLab stack
java -Xmx64m -cp out MemoryManagementLab heap
java -cp out MemoryManagementLab strings
java -Xlog:gc -cp out MemoryManagementLab gc
java -cp out MemoryManagementLab integer-cache
```

The stack depth, timing values, and GC log details depend on the JVM and machine. Record your own observed values when running locally.

## Sample observations from this workspace

| Experiment | Observed result |
|---|---|
| `-Xss256k` | StackOverflowError; deepest entered frame: 1,213 |
| `-Xss1m` | StackOverflowError; deepest entered frame: 12,948 |
| `-Xmx64m` | OutOfMemoryError caught after retaining about 30 MiB of byte arrays |
| `String +=` vs `StringBuilder` | StringBuilder was substantially faster in this run |
| `-Xlog:gc` | GC log showed young-generation evacuation pauses |
| Integer cache | 127 references compared true with `==`; 128 compared false; `equals()` true |

These are sample results from one OpenJDK 21 run, not universal expected values. Your own timings, stack depths, GC events, and retained heap amount may differ.
