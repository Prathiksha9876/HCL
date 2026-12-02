# Assignment 3 – Immutable Collections, Modern APIs & AI-Assisted Coding

This assignment contains Java practice programs, their sample outputs, and notes on validating AI-assisted code.

## Folder structure

- `code/` – Java source files
- `output/` – corresponding sample console outputs

## Requirements

- JDK 17 or later
- A terminal or Java IDE

## Questions and concepts

### Question 1: Immutable Collections

**File:** `code/Question1ImmutableCollections.java`

Practices:
- Creating unmodifiable lists with `List.of()`
- Creating unmodifiable maps with `Map.of()`
- Reading values from collections
- Handling `UnsupportedOperationException` when attempting modifications

Run:
```bash
cd "Assignments/Assignment 3/code"
javac Question1ImmutableCollections.java
java Question1ImmutableCollections
```

### Question 2: Modern String APIs

**File:** `code/Question2ModernStringMethods.java`

Practices:
- `strip()` – removes leading and trailing Unicode whitespace
- `isBlank()` – checks whether a string is empty or contains only whitespace
- `repeat()` – repeats a string
- `lines()` – processes a string as a stream of lines
- `formatted()` – formats a string using placeholders

These methods were introduced in Java 11.

Run:
```bash
javac Question2ModernStringMethods.java
java Question2ModernStringMethods
```

### Question 3: AI Integration – Stream Pipelines and Code Validation

**File:** `code/Question3StreamPipelineAndValidation.java`

This runnable example demonstrates a stream pipeline using:
1. `filter()` to select names beginning with A
2. `map()` to convert names to uppercase
3. `sorted()` to order the results
4. `toList()` to collect the results into an unmodifiable list

It also performs simple checks to validate that the results are uppercase and sorted.

**Copilot practice activity:** Ask GitHub Copilot to create a stream pipeline that filters names beginning with A, converts them to uppercase, sorts them, and collects the result. Compare its suggestion with this example. This repository contains a practice example; it does not claim that Copilot generated or executed this code.

#### AI-generated code validation checklist

- Does the code meet the exact requirement?
- Are null values and empty inputs handled appropriately?
- Are the stream operations in the correct order?
- Is the result type appropriate?
- Is the code readable, maintainable, and free of unnecessary operations?
- Does it compile and produce the expected output?
- Have normal, empty, and boundary cases been tested?

Run:
```bash
javac Question3StreamPipelineAndValidation.java
java Question3StreamPipelineAndValidation
```

## Output files

- `output/Question1Output.txt`
- `output/Question2Output.txt`
- `output/Question3Output.txt`

The output files show the expected console output for the supplied examples.
