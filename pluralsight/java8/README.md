# Java 8 Learning Examples

A collection of small Java 8 demonstration projects showcasing key language features introduced in Java 8, including:

- Lambda expressions
- Functional interfaces
- Streams API
- Optional class
- Date and Time API
- Method references
- CompletableFuture (in some examples)

## Repository Structure

```
src/
├─ main/
│  ├─ java/
│  │  └─ com/
│  │     ├─ practice/
│  │     │  └─ java8/
│  │     │     ├─ App.java
│  │     │     ├─ FirstLamda.java
│  │     │     ├─ FlatMapExample.java
│  │     │     ├─ ParallelStream.java
│  │     │     ├─ UsingOptionals.java
│  │     │     └─ Java8Date.java
│  │     └─ ...
│  └─ test/
│     └─ java/
│        └─ com/
│           └─ practice/
│              └─ java8/
│                 └─ AppTest.java
└─ test/
   └─ java/
      └─ com/
         └─ flatmap/
            └─ FlatMapExample.java
```

## Feature Highlights

### Lambda Expressions
- `FirstLamda.java` demonstrates both anonymous inner classes and lambda syntax for filtering `.java` files.

### Streams & Parallel Processing
- `ParallelStream.java` and `ParallelStream1.java` explore parallel stream execution for improved performance.

### Optionals
- `UsingOptionals.java` showcases `java.util.Optional` for safe null handling.

### Functional Reductions
- `ReductionExample.java` illustrates various stream reduction techniques.

### New Date/Time API
- `Java8Date.java` experiments with `java.time` package classes.

## Usage

Each example class contains a `main` method that can be executed directly:

```bash
# Compile
javac -d out $(find src -name "*.java")

# Run a specific example
java -cp out com.practice.java8.App
```

## Learning Outcomes

These examples are intended for educational purposes to help developers:

- Understand the syntax and semantics of Java 8 features.
- Experiment with functional programming concepts in Java.
- Compare traditional patterns with modern lambda/stream approaches.
- Explore concurrency improvements offered by parallel streams.

## Contributing

Feel free to open issues or submit pull requests with additional Java 8 explorations or improvements to existing examples.