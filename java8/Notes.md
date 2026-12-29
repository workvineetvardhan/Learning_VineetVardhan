# Java 8 Complete Notes

Java 8 (released in March 2014) was a revolutionary release that introduced functional programming concepts to Java, along with a brand-new Date/Time API, the Stream API, and several core library improvements.

## Key Features Overview

-   **Lambda Expression**

-   **Stream API**

-   **Date and Time API**

-   **Base64 Encode Decode**

-   **Method reference and constructor reference `::` operator**

-   **Default method in interfaces**

-   **Static methods in an interface**

-   **Functional Interface**

-   **Optional Class**

-   **Java IO Improvements**

-   **Collection API Improvements**

* * *

## 1\. Lambda Expression

Lambda expressions allow you to treat functionality as a method argument or pass a block of code around. They provide a clear and concise way to implement **Functional Interfaces** (replacing verbose anonymous inner classes).

### How to Write a Lambda Expression (From a Normal Method)

-   Remove modifier (e.g., `public`, `private`)

-   Remove return type

-   Remove method name

-   Place arrow (`->`) between parameters and body

### Syntax

```
(parameters) -> expression
// or
(parameters) -> { statements; }
```

### Examples

```
// Normal method:
// public void run() { System.out.println("Running..."); }

// Converted to Java 8 Lambda:
Runnable r = () -> System.out.println("Running...");

// With parameters
Comparator<Integer> comp = (a, b) -> a.compareTo(b);
```

* * *

## 2\. Functional Interface

Interface having exactly **single abstract method** but can have any number of `default` and `static` methods. We can invoke a lambda expression by using a functional interface.

-   Annotated with `@FunctionalInterface` (optional, but recommended for compile-time validation).

### Custom Functional Interface

```
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

// Invoking a lambda expression using a functional interface
Calculator add = (a, b) -> a + b;
System.out.println(add.calculate(5, 3)); // Output: 8
```

### Built-in Functional Interfaces (`java.util.function`)

| Interface | Abstract Method | Description | Example |
| --- | --- | --- | --- |
| **`Predicate<T>`** | `boolean test(T t)` | Takes 1 arg, returns boolean | `x -> x > 10` |
| **`Function<T, R>`** | `R apply(T t)` | Takes 1 arg, returns result | `s -> s.length()` |
| **`Consumer<T>`** | `void accept(T t)` | Takes 1 arg, returns nothing | `s -> System.out.println(s)` |
| **`Supplier<T>`** | `T get()` | Takes no args, returns result | `() -> Math.random()` |
| **`BiFunction<T,U,R>`** | `R apply(T t, U u)` | Takes 2 args, returns result | `(a, b) -> a + b` |
| **`UnaryOperator<T>`** | `T apply(T t)` | Sub-interface of `Function` (same input/output type) | `x -> x * x` |

* * *

## 3\. Method Reference and Constructor Reference (`::` Operator)

Method references and constructor references are shorthand notations for lambda expressions that simply call an existing method or constructor. They use the `::` operator.

### Types of References

1.  **Static method reference:** `ClassName::staticMethodName`

    ```
    Function<String, Integer> parse = Integer::parseInt;
    ```

2.  **Instance method reference of a specific object:** `instance::instanceMethodName`

    ```
    Consumer<String> printer = System.out::println;
    ```

3.  **Instance method reference of an arbitrary object of a particular type:** `ClassName::instanceMethodName`

    ```
    Function<String, String> toUpper = String::toUpperCase;
    ```

4.  **Constructor reference:** `ClassName::new`

    ```
    Supplier<ArrayList<String>> listSupplier = ArrayList::new;
    ```

* * *

## 4\. Default Methods and Static Methods in Interfaces

Before Java 8, interfaces could only contain abstract methods. Java 8 introduced `default` and `static` methods to allow evolving interfaces without breaking existing implementations (backward compatibility).

-   **Default method in interfaces:** Declared with the `default` keyword; can be overridden by implementing classes.

-   **Static methods in an interface:** Declared with the `static` keyword; belong only to the interface and cannot be overridden by implementing classes.

```
interface Vehicle {
    void start(); // abstract method

    // Default method
    default void honk() {
        System.out.println("Beep beep!");
    }

    // Static method
    static void service() {
        System.out.println("Servicing vehicle...");
    }
}
```

> **Diamond Problem Note:** If a class implements two interfaces with the same default method signature, the class **must** override the method to resolve the ambiguity (and can call a specific interface's version using `InterfaceName.super.methodName()`).

* * *

## 5\. Stream API (`java.util.stream`)

Streams provide a declarative, functional-style way to process sequences of elements (like Collections or Arrays).

-   **Not a data structure:** Streams do not store data; they process data from a source.

-   **Lazy evaluation:** Intermediate operations are not executed until a terminal operation is invoked.

-   **Single-use:** Once a terminal operation is executed, the stream is consumed and cannot be reused.

### Intermediate Operations (Return a Stream)

-   `filter(Predicate)` – Filters elements based on a condition.

-   `map(Function)` – Transforms each element.

-   `flatMap(Function)` – Flattens nested structures (e.g., `List<List<T>>` to `Stream<T>`).

-   `distinct()` – Removes duplicates.

-   `sorted()` / `sorted(Comparator)` – Sorts elements.

-   `limit(n)` / `skip(n)` – Truncates or skips elements.

### Terminal Operations (Trigger execution & return a result)

-   `collect(Collector)` – Converts stream to List, Set, Map, etc.

-   `forEach(Consumer)` – Iterates over elements.

-   `reduce(...)` – Combines elements into a single result.

-   `count()`, `min()`, `max()`

-   `anyMatch()`, `allMatch()`, `noneMatch()`

-   `findFirst()`, `findAny()`

### Stream Example

```
List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Anna", "David");

List<String> result = names.stream()
    .filter(name -> name.startsWith("A"))
    .map(String::toUpperCase)
    .sorted()
    .collect(Collectors.toList());
// Result: [ALICE, ANNA]
```

### Parallel Streams

Easily parallelize processing across multiple CPU cores:

```
long count = names.parallelStream()
    .filter(n -> n.length() > 3)
    .count();
```

* * *

## 6\. Optional Class (`java.util.Optional`)

`Optional<T>` is a container object used to represent the presence or absence of a value, helping to avoid `NullPointerException` (NPE).

### Creating Optionals

-   `Optional.empty()` – Empty optional.

-   `Optional.of(value)` – Throws NPE if `value` is null.

-   `Optional.ofNullable(value)` – Returns empty Optional if `value` is null.

### Common Methods

```
Optional<String> opt = Optional.ofNullable(getName());

// Check and get
if (opt.isPresent()) {
    System.out.println(opt.get());
}

// Functional style
opt.ifPresent(System.out::println);

// Default values
String name1 = opt.orElse("Default Name"); // Always evaluates argument
String name2 = opt.orElseGet(() -> "Computed Default"); // Lazy evaluation
String name3 = opt.orElseThrow(() -> new IllegalArgumentException("Missing!"));
```

* * *

## 7\. Date and Time API (`java.time`)

Java 8 replaced the legacy, mutable, and non-thread-safe `java.util.Date` and `Calendar` classes with an immutable, thread-safe API inspired by Joda-Time.

### Key Classes

-   **`LocalDate`**: Date without time or timezone (`2026-12-29`).

-   **`LocalTime`**: Time without date or timezone (`17:55:00`).

-   **`LocalDateTime`**: Date and time without timezone.

-   **`ZonedDateTime`**: Date and time with timezone (`Asia/Kolkata`).

-   **`Instant`**: Machine-readable timestamp (UTC epoch).

-   **`Period`** (date-based: years/months/days) & **`Duration`** (time-based: hours/minutes/seconds).

### Examples

```
LocalDate today = LocalDate.now();
LocalDate nextWeek = today.plusWeeks(1);

LocalDateTime now = LocalDateTime.now();
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
String formatted = now.format(formatter);

ZonedDateTime indiaTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
```

* * *

## 8\. Base64 Encode Decode (`java.util.Base64`)

Java 8 introduced built-in support for Base64 encoding and decoding, eliminating the need for third-party libraries. It supports three types: **Basic**, **URL**, and **MIME**.

```
import java.util.Base64;

String original = "Java 8 Base64";

// Basic Encoding
String encoded = Base64.getEncoder().encodeToString(original.getBytes());

// Basic Decoding
byte[] decodedBytes = Base64.getDecoder().decode(encoded);
String decoded = new String(decodedBytes);

// URL-safe Encoding
String urlEncoded = Base64.getUrlEncoder().encodeToString("https://example.com?a=1".getBytes());
```

* * *

## 9\. Java IO Improvements

Java 8 enhanced `java.nio.file.Files` and `java.io.BufferedReader` to work seamlessly with the Stream API, making file and directory processing much cleaner and memory-efficient (lazy loading).

-   **`Files.lines(Path)`**: Reads all lines from a file as a `Stream<String>`.

-   **`Files.list(Path)`**: Returns a lazily populated `Stream<Path>` of entries in a directory.

-   **`Files.walk(Path)`**: Recursively traverses a directory tree as a `Stream<Path>`.

-   **`Files.find(...)`**: Searches for files in a file tree using a `BiPredicate`.

-   **`BufferedReader.lines()`**: Returns a `Stream<String>` of lines from a `BufferedReader`.

```
try (Stream<String> lines = Files.lines(Paths.get("data.txt"))) {
    lines.filter(line -> line.contains("ERROR"))
         .forEach(System.out::println);
}
```

* * *

## 10\. Collection API Improvements

Java 8 added several default methods to `Iterable`, `Collection`, `List`, `Map`, and `Iterator` to support lambda expressions and reduce boilerplate code.

### Iterable & Collection

-   **`forEach(Consumer)`**: Iterates over elements using a lambda.

-   **`removeIf(Predicate)`**: Removes all elements matching a given condition.

-   **`spliterator()`**: Supports parallel traversal of elements.

-   **`Iterator.forEachRemaining(Consumer)`**: Performs an action for each remaining element.

### Map Improvements

-   **`getOrDefault(key, defaultValue)`**: Returns the value if present, otherwise returns `defaultValue`.

-   **`putIfAbsent(key, value)`**: Inserts the entry only if the key is not already present (or mapped to `null`).

-   **`computeIfAbsent(key, mappingFunction)`**: Computes and inserts a value if the key is absent.

-   **`merge(key, value, remappingFunction)`**: Merges a new value with an existing value.

-   **`replaceAll(BiFunction)`**: Replaces each entry's value with the result of invoking the function.

```
Map<String, Integer> counts = new HashMap<>();
counts.putIfAbsent("Java", 1);
counts.merge("Java", 1, Integer::sum); // Updates "Java" to 2
int val = counts.getOrDefault("Python", 0); // Returns 0
```

* * *

## 11\. Other Notable Features

-   **`CompletableFuture`**: Enhanced support for asynchronous, non-blocking programming (`supplyAsync`, `thenApply`, `thenCombine`).

-   **`StringJoiner` & `String.join()`**: Easily join strings with a delimiter, prefix, and suffix.

    ```
    String joined = String.join(", ", "Java", "Python", "Go"); // "Java, Python, Go"
    ```

-   **Metaspace**: Replaced `PermGen` (Permanent Generation) in the JVM, reducing `OutOfMemoryError: PermGen space` issues by using native memory.