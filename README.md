# <span style="color:hsl(224,80%,58%)">Learning Java — Java 8 to Java 26</span>

<img src="image/openjdk-logo.png" alt="OpenJDK" width="240"/>

This repository explains Java by running it. Each class shows one idea, and it comes in one of two forms:

- An **example** has a `main` method. Run it and read what it prints.
- A **test** states a rule in its name and proves it with an assertion. If the rule were wrong, the build would fail.

<img src="images/tables/README/learning-java-java-8-to-java-26.webp" width="700" alt="Table: Learning Java — Java 8 to Java 26 (learn lambdas, streams, Optional, dates from the start, understand threads, locks and virtual threads, see what a newer release added, look up the cost of a data structure or …)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Learning Java — Java 8 to Java 26 -->
| You want to…                                              | Go to                                                              |
|-----------------------------------------------------------|--------------------------------------------------------------------|
| learn lambdas, streams, `Optional`, dates from the start  | [3. Java 8 topics](#java-8-topics)                                 |
| understand threads, locks and virtual threads             | [4. Concurrency](#concurrency)                                     |
| see what a newer release added                            | [5. Java 9 to 26](#feature-coverage)                               |
| look up the cost of a data structure or algorithm         | [6. Algorithms and complexity](#algorithms-and-complexity)         |
| practise interview questions                              | [7. Interview questions](#interview-questions)                     |
| see a modular application                                 | [the JPMS example](jpms/README.md)                                 |

</details>

<a id="table-of-contents"></a>
## <span style="color:hsl(2,80%,58%)"><a name="h-00-table-of-contents"><img src="images/icons/heading/README/00-table-of-contents.svg" height="36" align="middle" alt="Table of contents"></a></span>

1. 🏗️ [Project Structure](#project-structure)
2. 🔨 [Build & Run](#build--run)
3. 🌱 [Java 8 topics](#java-8-topics)
4. 🧵 [Concurrency](#concurrency)
5. 🧪 [Java 9 to 26, release by release](#feature-coverage)
6. 📐 [Algorithms and complexity](#algorithms-and-complexity)
7. 💼 [Interview questions](#interview-questions)
8. 📚 [Java Version Quick Reference](#java-version-quick-reference)
9. 🧭 [Design Decisions](#design-decisions)

<a id="project-structure"></a>
## <span style="color:hsl(139,80%,58%)">1. 🏗️ <a name="h-01-project-structure"><img src="images/icons/heading/README/01-project-structure.svg" height="36" align="middle" alt="Project Structure"></a></span>

```
learning-java/
├── pom.xml                          ← parent of core and jpms: JDK 27, --enable-preview, JUnit 6 (as of 2026)
├── core/
│   ├── src/main/java/com/org/java/  ← Java 8 examples, one package per topic, each with a main method
│   │   └── data/                    ← Student and StudentDataBase: the sample data most examples use
│   └── src/test/java/com/org/
│       ├── java/                    ← Java 8 tests by topic, plus concurrency and algorithms
│       └── java9/ … java26/         ← one package per release
├── cracking-coding-interview/       ← 47 solutions, Q1 to Q47, each with a main method, and one test class
└── jpms/                            ← a small application made of three modules
```

<a id="build--run"></a>
## <span style="color:hsl(277,80%,58%)">2. 🔨 <a name="h-02-build-run"><img src="images/icons/heading/README/02-build-run.svg" height="36" align="middle" alt="Build &amp; Run"></a></span>

You need **JDK 27** and Maven 3.9 or newer (as of 2026). The JDK must be exactly 27: the project uses preview features, and the compiler only accepts them for its own release.

```bash
# Build everything and run all tests
mvn verify

# Run one test class, or all tests of one Java release
mvn test -pl core -Dtest=LockTest
mvn test -pl core -Dtest='com/org/java21/*'

# Compile, then run one example
mvn compile
java -cp core/target/classes com.org.java.streams.StreamsMapExample
java -cp cracking-coding-interview/target/classes com.org.interview.Q28_Insertion
```

A **preview feature** is finished enough to try but can still change or disappear, so Java makes you switch it on with `--enable-preview`. The build does this for the tests. The examples don't use preview features and run without it. Section 5 marks every preview feature in this repository.

<a id="java-8-topics"></a>
## <span style="color:hsl(54,80%,50%)">3. 🌱 <a name="h-03-java-8-topics"><img src="images/icons/heading/README/03-java-8-topics.svg" height="36" align="middle" alt="Java 8 topics"></a></span>

Java 8 made it possible to pass behaviour around as a value. The topics below build on each other, so read them in this order.

<img src="images/tables/README/java-8-topics.webp" width="671" alt="Table: Java 8 topics (From loops to streams, Lambda, Lambda scope, Exceptions in lambdas, Predicate, Consumer, Function, Operator, Supplier, Method reference, Constructor reference, Streams: first look, Streams: …)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Java 8 topics -->
| Topic | The idea | Run | Test |
|-------|----------|-----|------|
| **From loops to streams** | Say what you want instead of how to loop | [ImperativeVsDeclarativeExample1](core/src/main/java/com/org/java/imperativevsdeclarative/ImperativeVsDeclarativeExample1.java), [ImperativeVsDeclarativeExample2](core/src/main/java/com/org/java/imperativevsdeclarative/ImperativeVsDeclarativeExample2.java) | |
| **Lambda** | A function without a name, used where an interface with one abstract method is expected | [RunnableLambdaExample](core/src/main/java/com/org/java/lambda/RunnableLambdaExample.java), [ComparatorLambda](core/src/main/java/com/org/java/lambda/ComparatorLambda.java) | |
| **Lambda scope** | A lambda can read a local variable only if it never changes | [LambdaVariable1](core/src/main/java/com/org/java/lambda/LambdaVariable1.java), [LambdaVariable2](core/src/main/java/com/org/java/lambda/LambdaVariable2.java) | [LambdaRestrictionTest](core/src/test/java/com/org/java/lambda/LambdaRestrictionTest.java) |
| **Exceptions in lambdas** | The standard interfaces don't allow checked exceptions, so wrap them | [LambdaExceptionHandlingExample](core/src/main/java/com/org/java/lambda/LambdaExceptionHandlingExample.java) | [CheckedFunctionsTest](core/src/test/java/com/org/java/misc/CheckedFunctionsTest.java) |
| **Predicate** | Takes a value, answers yes or no | [PredicateExample](core/src/main/java/com/org/java/functionalInterfaces/PredicateExample.java), [PredicateStudentExample](core/src/main/java/com/org/java/functionalInterfaces/PredicateStudentExample.java), [BiPredicateExample](core/src/main/java/com/org/java/functionalInterfaces/BiPredicateExample.java), [PrimitivePredicateExample](core/src/main/java/com/org/java/functionalInterfaces/PrimitivePredicateExample.java) | [PredicatesTest](core/src/test/java/com/org/java/functionalInterface/PredicatesTest.java), [PredicatesBiTest](core/src/test/java/com/org/java/functionalInterface/PredicatesBiTest.java) |
| **Consumer** | Takes a value, returns nothing | [ConsumerExample](core/src/main/java/com/org/java/functionalInterfaces/ConsumerExample.java), [BiConsumerExample](core/src/main/java/com/org/java/functionalInterfaces/BiConsumerExample.java), [PredicateAndConsumerExample](core/src/main/java/com/org/java/functionalInterfaces/PredicateAndConsumerExample.java), [PrimitiveConsumerExample](core/src/main/java/com/org/java/functionalInterfaces/PrimitiveConsumerExample.java) | [ConsumerBiTest](core/src/test/java/com/org/java/functionalInterface/ConsumerBiTest.java) |
| **Function** | Takes a value, returns another | [FunctionExample](core/src/main/java/com/org/java/functionalInterfaces/FunctionExample.java), [FunctionExample1](core/src/main/java/com/org/java/functionalInterfaces/FunctionExample1.java), [FunctionStudentExample](core/src/main/java/com/org/java/functionalInterfaces/FunctionStudentExample.java), [BiFunctionExample](core/src/main/java/com/org/java/functionalInterfaces/BiFunctionExample.java) | [FunctionsTest](core/src/test/java/com/org/java/functionalInterface/FunctionsTest.java), [FunctionBiTest](core/src/test/java/com/org/java/functionalInterface/FunctionBiTest.java) |
| **Operator** | A function whose input and output have the same type | [UnaryOperatorExample](core/src/main/java/com/org/java/functionalInterfaces/UnaryOperatorExample.java), [BinaryOperatorExample](core/src/main/java/com/org/java/functionalInterfaces/BinaryOperatorExample.java) | [FunctionUnaryOperatorTest](core/src/test/java/com/org/java/functionalInterface/FunctionUnaryOperatorTest.java), [FunctionBinaryOperatorTest](core/src/test/java/com/org/java/functionalInterface/FunctionBinaryOperatorTest.java) |
| **Supplier** | Takes nothing, returns a value | [SupplierExample](core/src/main/java/com/org/java/functionalInterfaces/SupplierExample.java) | [SuppliersTest](core/src/test/java/com/org/java/functionalInterface/SuppliersTest.java) |
| **Method reference** | A shorter lambda that only calls one existing method | [FunctionMethodReferenceExample](core/src/main/java/com/org/java/methodreferences/FunctionMethodReferenceExample.java), [ConsumerMethodReferenceExample](core/src/main/java/com/org/java/methodreferences/ConsumerMethodReferenceExample.java), [RefactorMethodReferenceExample](core/src/main/java/com/org/java/methodreferences/RefactorMethodReferenceExample.java) | [MethodReferenceTest](core/src/test/java/com/org/java/methodReference/MethodReferenceTest.java), [StaticMethodReferenceTest](core/src/test/java/com/org/java/methodReference/StaticMethodReferenceTest.java) |
| **Constructor reference** | `Student::new` as a function | [SupplierMethodReferenceExample](core/src/main/java/com/org/java/methodreferences/SupplierMethodReferenceExample.java), [ConstructorReferenceExample](core/src/main/java/com/org/java/constructorreference/ConstructorReferenceExample.java) | [MethodReferenceTest](core/src/test/java/com/org/java/methodReference/MethodReferenceTest.java) |
| **Streams: first look** | A stream is a one-time pass over elements, a collection stores them | [CollectionsvsStreams](core/src/main/java/com/org/java/streams/CollectionsvsStreams.java), [StreamsExample](core/src/main/java/com/org/java/streams/StreamsExample.java) | [StreamExampleTest](core/src/test/java/com/org/java/stream/StreamExampleTest.java) |
| **Streams: transform** | `filter`, `map`, `flatMap`, `sorted`, `limit`, `skip` | [StreamsFilterExample](core/src/main/java/com/org/java/streams/StreamsFilterExample.java), [StreamsMapExample](core/src/main/java/com/org/java/streams/StreamsMapExample.java), [StreamFlatMapExample](core/src/main/java/com/org/java/streams/StreamFlatMapExample.java), [StreamsComparatorExample](core/src/main/java/com/org/java/streams/StreamsComparatorExample.java), [StreamsLimitSkipExample](core/src/main/java/com/org/java/streams/StreamsLimitSkipExample.java) | [StreamExampleTest](core/src/test/java/com/org/java/stream/StreamExampleTest.java) |
| **Streams: get one result** | `reduce`, `max`, `min`, `anyMatch`, `findFirst` | [StreamReduceExample](core/src/main/java/com/org/java/streams/StreamReduceExample.java), [StreamsFilterMapReduceExample](core/src/main/java/com/org/java/streams/StreamsFilterMapReduceExample.java), [StreamsMaxMinExample](core/src/main/java/com/org/java/streams/StreamsMaxMinExample.java), [StreamsMatchExample](core/src/main/java/com/org/java/streams/StreamsMatchExample.java), [StreamsFindAnyFirstExample](core/src/main/java/com/org/java/streams/StreamsFindAnyFirstExample.java) | [StreamExampleTest](core/src/test/java/com/org/java/stream/StreamExampleTest.java) |
| **Streams: create** | `Stream.of`, `iterate`, `generate` | [StreamsOfGenerateIterateExample](core/src/main/java/com/org/java/streams/StreamsOfGenerateIterateExample.java) | [StreamFactoryTest](core/src/test/java/com/org/java/stream/StreamFactoryTest.java) |
| **Collectors** | Join, count, sum, group or partition the elements | [StreamsJoiningExample](core/src/main/java/com/org/java/streams_terminal/StreamsJoiningExample.java), [StreamsCountingExample](core/src/main/java/com/org/java/streams_terminal/StreamsCountingExample.java), [StreamsMappingExample](core/src/main/java/com/org/java/streams_terminal/StreamsMappingExample.java), [StreamsMinByMaxByExample](core/src/main/java/com/org/java/streams_terminal/StreamsMinByMaxByExample.java), [StreamsSumAvgExample](core/src/main/java/com/org/java/streams_terminal/StreamsSumAvgExample.java), [StreamsGroupingByExample](core/src/main/java/com/org/java/streams_terminal/StreamsGroupingByExample.java), [StreamsPartitioningExample](core/src/main/java/com/org/java/streams_terminal/StreamsPartitioningExample.java) | [StreamCollectTest](core/src/test/java/com/org/java/stream/StreamCollectTest.java) |
| **Numeric streams** | `IntStream`, `LongStream` and `DoubleStream` avoid boxing | [NumericStreamsExample](core/src/main/java/com/org/java/numericstreams/NumericStreamsExample.java), [NumericStreamRangesExample](core/src/main/java/com/org/java/numericstreams/NumericStreamRangesExample.java), [NumericStreamAggregateExample](core/src/main/java/com/org/java/numericstreams/NumericStreamAggregateExample.java), [NumericStreamBoxingUnboxingExample](core/src/main/java/com/org/java/numericstreams/NumericStreamBoxingUnboxingExample.java), [NumericStreamMapExample](core/src/main/java/com/org/java/numericstreams/NumericStreamMapExample.java), [NumericStreamAsExample](core/src/main/java/com/org/java/numericstreams/NumericStreamAsExample.java) | [StreamNumericTest](core/src/test/java/com/org/java/stream/StreamNumericTest.java) |
| **Parallel streams** | Split the work over threads; safe only without shared mutable state | [SumClient](core/src/main/java/com/org/java/parallelstreams/SumClient.java), [ParallelStreamExample](core/src/main/java/com/org/java/parallelstreams/ParallelStreamExample.java), [ParallelStreamExample1](core/src/main/java/com/org/java/parallelstreams/ParallelStreamExample1.java), [ParallelStreamsBoxedExample](core/src/main/java/com/org/java/parallelstreams/ParallelStreamsBoxedExample.java) | [ParallelStreamsTest](core/src/test/java/com/org/java/dateTime/ParallelStreamsTest.java) |
| **Stream practice** | Exercises and small questions | [StreamsExercises](core/src/main/java/com/org/java/streams/StreamsExercises.java), [StudentsQuestion1](core/src/main/java/com/org/java/qAnda/StudentsQuestion1.java), [StudentsQuestion2](core/src/main/java/com/org/java/qAnda/StudentsQuestion2.java) | |
| **Optional** | A return type that says "there may be no value" | [OptionalExample](core/src/main/java/com/org/java/optional/OptionalExample.java), [OptionalOfEmptyNullableExample](core/src/main/java/com/org/java/optional/OptionalOfEmptyNullableExample.java), [OptionalPresentExample](core/src/main/java/com/org/java/optional/OptionalPresentExample.java), [OptionalOrElseExample](core/src/main/java/com/org/java/optional/OptionalOrElseExample.java), [OptionalMapFlatMapExample](core/src/main/java/com/org/java/optional/OptionalMapFlatMapExample.java) | [OptionalExampleTest](core/src/test/java/com/org/java/optional/OptionalExampleTest.java) |
| **Default methods** | An interface can add a method without breaking the classes that implement it | [DefaultMethodsExample1](core/src/main/java/com/org/java/defaults/DefaultMethodsExample1.java), [DefaultMethodExample2](core/src/main/java/com/org/java/defaults/DefaultMethodExample2.java), [MultiplierClient](core/src/main/java/com/org/java/defaults/MultiplierClient.java) | [DefaultInterfaceTest](core/src/test/java/com/org/java/defaultInterface/DefaultInterfaceTest.java) |
| **Default method conflicts** | The class wins, then the most specific interface, otherwise you must choose | [Client123](core/src/main/java/com/org/java/defaults/Client123.java), [Client14](core/src/main/java/com/org/java/defaults/Client14.java) | [DefaultInterfaceTest](core/src/test/java/com/org/java/defaultInterface/DefaultInterfaceTest.java) |
| **Dates without a zone** | `LocalDate`, `LocalTime` and `LocalDateTime` never change; `plus` and `with` return a new one | [NewDateTimeExample](core/src/main/java/com/org/java/dates/NewDateTimeExample.java), [LocalDateExample](core/src/main/java/com/org/java/dates/LocalDateExample.java), [LocalTimeExample](core/src/main/java/com/org/java/dates/LocalTimeExample.java), [LocalDateTimeExample](core/src/main/java/com/org/java/dates/LocalDateTimeExample.java) | [LocalDateTest](core/src/test/java/com/org/java/dateTime/LocalDateTest.java), [LocalTimeTest](core/src/test/java/com/org/java/dateTime/LocalTimeTest.java), [LocalDateTimeTest](core/src/test/java/com/org/java/dateTime/LocalDateTimeTest.java) |
| **Differences** | `Period` counts calendar days, months and years; `Duration` counts seconds | [ComparingDatesPeriodExample](core/src/main/java/com/org/java/dates/ComparingDatesPeriodExample.java), [ComparingTimesDurationExample](core/src/main/java/com/org/java/dates/ComparingTimesDurationExample.java) | |
| **Time zones** | An `Instant` is a moment, and a zone turns it into a local date and time | [InstantExample](core/src/main/java/com/org/java/dates/InstantExample.java), [ZonedDateTimeExample](core/src/main/java/com/org/java/dates/ZonedDateTimeExample.java) | |
| **Formatting and the old `Date`** | Patterns, and converting to and from `java.util.Date` | [FormattingLocalDateExample](core/src/main/java/com/org/java/dates/FormattingLocalDateExample.java), [FormattingLocalTimeExample](core/src/main/java/com/org/java/dates/FormattingLocalTimeExample.java), [FormattingLocalDateTimeExample](core/src/main/java/com/org/java/dates/FormattingLocalDateTimeExample.java), [DatetoLocalDateExample](core/src/main/java/com/org/java/dates/DatetoLocalDateExample.java) | [DateConversionTest](core/src/test/java/com/org/java/dateTime/DateConversionTest.java) |
| **Smaller additions** | New methods on `List`, `Map`, `String`, `Math` and `Files`; repeatable annotations | [ArrayListEnhancements](core/src/main/java/com/org/java/collections/ArrayListEnhancements.java) | [MapsTest](core/src/test/java/com/org/java/misc/MapsTest.java), [StringTest](core/src/test/java/com/org/java/misc/StringTest.java), [MathTest](core/src/test/java/com/org/java/misc/MathTest.java), [FilesTest](core/src/test/java/com/org/java/misc/FilesTest.java), [AnnotationsTest](core/src/test/java/com/org/java/misc/AnnotationsTest.java) |

</details>

<a id="concurrency"></a>
## <span style="color:hsl(192,80%,58%)">4. 🧵 <a name="h-04-concurrency"><img src="images/icons/heading/README/04-concurrency.svg" height="36" align="middle" alt="Concurrency"></a></span>

The question behind all of these is the same: what happens when two threads touch the same data? Read them from top to bottom, from plain threads to structured concurrency.

<img src="images/tables/README/concurrency.webp" width="860" alt="Table: Concurrency (Threads, synchronized, Atomics, Locks, Semaphore, Concurrent map, Executors and futures, CompletableFuture, Virtual threads (Java 21), Virtual threads and synchronized (Java 24), Scoped values …)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Concurrency -->
| Topic | The idea | Test |
|-------|----------|------|
| **Threads** | Start a thread and wait for it | [ThreadsTest](core/src/test/java/com/org/java/concurrent/ThreadsTest.java) |
| **`synchronized`** | Only one thread at a time runs the block, so `count++` loses no update | [SynchronizedTest](core/src/test/java/com/org/java/concurrent/SynchronizedTest.java) |
| **Atomics** | One variable updated safely without a lock | [AtomicTest](core/src/test/java/com/org/java/concurrent/AtomicTest.java), [LongAdderTest](core/src/test/java/com/org/java/concurrent/LongAdderTest.java), [LongAccumulatorTest](core/src/test/java/com/org/java/concurrent/LongAccumulatorTest.java) |
| **Locks** | `tryLock` gives up instead of waiting, a read-write lock lets readers share, and `StampedLock` can read without locking | [LockTest](core/src/test/java/com/org/java/concurrent/LockTest.java) |
| **Semaphore** | Lets a fixed number of threads in at the same time | [SemaphoreTest](core/src/test/java/com/org/java/concurrent/SemaphoreTest.java) |
| **Concurrent map** | A map that several threads can change at once | [ConcurrentHashMapTest](core/src/test/java/com/org/java/concurrent/ConcurrentHashMapTest.java), [ConcurrencyTest](core/src/test/java/com/org/java/misc/ConcurrencyTest.java) |
| **Executors and futures** | Hand tasks to a pool and collect the results | [ExecutorsTest](core/src/test/java/com/org/java/concurrent/ExecutorsTest.java) |
| **`CompletableFuture`** | Describe what happens when a result arrives, instead of waiting for it | [CompletableFutureTest](core/src/test/java/com/org/java/concurrent/CompletableFutureTest.java) |
| **Virtual threads** (Java 21) | Threads so cheap that each task gets its own. A blocked one gives its platform thread back | [VirtualThreadsTest](core/src/test/java/com/org/java21/VirtualThreadsTest.java) |
| **Virtual threads and `synchronized`** (Java 24) | Since Java 24 this also works when a thread blocks inside `synchronized` | [SynchronizedVirtualThreadsTest](core/src/test/java/com/org/java24/SynchronizedVirtualThreadsTest.java) |
| **Scoped values** (Java 25) | Share a value with everything called inside a block. It is gone when the block ends | [ScopedValuesTest](core/src/test/java/com/org/java23/ScopedValuesTest.java) |
| **Structured concurrency** (preview) | Subtasks belong to a block: it ends only when all of them have finished or been cancelled | [StructuredConcurrencyTest](core/src/test/java/com/org/java23/StructuredConcurrencyTest.java) |

</details>

[SumClient](core/src/main/java/com/org/java/parallelstreams/SumClient.java) shows the opposite: a deliberate lost update, next to the correct version.

<a id="feature-coverage"></a>
## <span style="color:hsl(329,80%,58%)">5. 🧪 <a name="h-05-java-9-to-26-release-by-release"><img src="images/icons/heading/README/05-java-9-to-26-release-by-release.svg" height="36" align="middle" alt="Java 9 to 26, release by release"></a></span>

One package per release. A feature usually sits in the package of the release that made it final, and the table says so where it doesn't. **Preview** marks features that are still in preview in JDK 27.

### <span style="color:hsl(80,80%,50%)">Java 9 (September 2017)</span>

<img src="images/tables/README/java-9-september-2017.webp" width="700" alt="Table: Java 9 (September 2017) (Java9CollectionsTest, Java9StreamTest, Java9OptionalAndInterfaceTest, JPMS example)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Java 9 (September 2017) -->
| Test | Shows |
|------|-------|
| [Java9CollectionsTest](core/src/test/java/com/org/java9/Java9CollectionsTest.java) | [`List.of`][List], [`Set.of`][Set], [`Map.of`][Map], `Map.ofEntries`, `Map.entry` |
| [Java9StreamTest](core/src/test/java/com/org/java9/Java9StreamTest.java) | [`takeWhile`][Stream], `dropWhile`, `iterate` with an end condition, `ofNullable` |
| [Java9OptionalAndInterfaceTest](core/src/test/java/com/org/java9/Java9OptionalAndInterfaceTest.java) | [`Optional.ifPresentOrElse`][Optional], `or`, `stream`; private methods in interfaces |
| [JPMS example](jpms/README.md) | Modules: `requires`, `exports`, and services with `uses` and `provides` |

</details>

The factory methods return unmodifiable collections and reject `null`; `Set.of` and `Map.of` also reject duplicates. `takeWhile` stops at the first element that doesn't match, while `dropWhile` skips up to that element and then passes everything on.

### <span style="color:hsl(300,70%,60%)">Java 10 (March 2018)</span>

<img src="images/tables/README/java-10-march-2018.webp" width="700" alt="Table: Java 10 (March 2018) (Java10VarTest, Java10CollectionsTest)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Java 10 (March 2018) -->
| Test | Shows |
|------|-------|
| [Java10VarTest](core/src/test/java/com/org/java10/Java10VarTest.java) | `var` for local variables, in loops and with anonymous classes |
| [Java10CollectionsTest](core/src/test/java/com/org/java10/Java10CollectionsTest.java) | `List.copyOf`, `Set.copyOf`, `Map.copyOf`, [`Collectors.toUnmodifiableList`][Collectors], [`Optional.orElseThrow()`][Optional] |

</details>

`var` is not dynamic typing: the compiler works out the type and checks it as before. It works for local variables only, not for fields, method parameters or return types. `copyOf` takes a snapshot, so later changes to the original don't show up in the copy.

### <span style="color:hsl(165,80%,45%)">Java 11 (September 2018, LTS)</span>

<img src="images/tables/README/java-11-september-2018-lts.webp" width="700" alt="Table: Java 11 (September 2018, LTS) (Java11StringTest, Java11ApiTest)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Java 11 (September 2018, LTS) -->
| Test | Shows |
|------|-------|
| [Java11StringTest](core/src/test/java/com/org/java11/Java11StringTest.java) | [`isBlank`][String], `strip`, `lines`, `repeat` |
| [Java11ApiTest](core/src/test/java/com/org/java11/Java11ApiTest.java) | [`Files.readString`][Files], `writeString`, [`Path.of`][Path], [`Predicate.not`][Predicate], [`Optional.isEmpty`][Optional], [`Collection.toArray`][Collection] with a generator |

</details>

`strip` removes whitespace as [`Character.isWhitespace`][Character] defines it, for example the em space `\u2003`. The older `trim` only removes characters up to U+0020. Neither removes the no-break space `\u00A0`, because Java doesn't count it as whitespace.

### <span style="color:hsl(45,80%,50%)">Java 12 (March 2019)</span>

<img src="images/tables/README/java-12-march-2019.webp" width="700" alt="Table: Java 12 (March 2019) (Java12FeaturesTest)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Java 12 (March 2019) -->
| Test | Shows |
|------|-------|
| [Java12FeaturesTest](core/src/test/java/com/org/java12/Java12FeaturesTest.java) | [`String.indent`][String], `transform`, [`Collectors.teeing`][Collectors], [`Files.mismatch`][Files] |

</details>

`teeing` feeds one stream into two collectors and merges their results, so you get two answers, such as minimum and maximum, from one pass. `indent` always ends a non-empty text with a newline.

### <span style="color:hsl(260,60%,65%)">Java 14 (March 2020)</span>

<img src="images/tables/README/java-14-march-2020.webp" width="700" alt="Table: Java 14 (March 2020) (SwitchExpressionsTest, PatternMatchingInstanceofTest, StringFormattedTest)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Java 14 (March 2020) -->
| Test | Shows |
|------|-------|
| [SwitchExpressionsTest](core/src/test/java/com/org/java14/SwitchExpressionsTest.java) | `switch` that returns a value, `->`, `yield`, several labels per case |
| [PatternMatchingInstanceofTest](core/src/test/java/com/org/java14/PatternMatchingInstanceofTest.java) | `obj instanceof String s`: test and cast in one step (preview in 14, final in 16) |
| [StringFormattedTest](core/src/test/java/com/org/java14/StringFormattedTest.java) | Helpful `NullPointerException` messages; also [`String.formatted`][String], which became final in Java 15 |

</details>

An arrow case never falls through to the next one. A `switch` used as an expression must cover every possible value. The variable in `instanceof String s` is in scope wherever the match is certain, which can be after the `if`.

### <span style="color:hsl(120,60%,45%)">Java 15 (September 2020)</span>

<img src="images/tables/README/java-15-september-2020.webp" width="700" alt="Table: Java 15 (September 2020) (TextBlocksTest)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Java 15 (September 2020) -->
| Test | Shows |
|------|-------|
| [TextBlocksTest](core/src/test/java/com/org/java15/TextBlocksTest.java) | Text blocks `"""…"""`, `\` and `\s`, `stripIndent`, `translateEscapes` |

</details>

The compiler removes the indentation that all lines share. The position of the closing `"""` counts too, so you can use it to keep some indentation. `\` at the end of a line joins it with the next one, and `\s` keeps a trailing space.

### <span style="color:hsl(30,80%,55%)">Java 16 (March 2021)</span>

<img src="images/tables/README/java-16-march-2021.webp" width="700" alt="Table: Java 16 (March 2021) (RecordsTest, StreamEnhancementsTest)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Java 16 (March 2021) -->
| Test | Shows |
|------|-------|
| [RecordsTest](core/src/test/java/com/org/java16/RecordsTest.java) | Records: generated accessors, `equals`, `hashCode` and `toString`; checks in the compact constructor |
| [StreamEnhancementsTest](core/src/test/java/com/org/java16/StreamEnhancementsTest.java) | [`Stream.toList`][Stream], `mapMulti` |

</details>

A record is a class that only carries data. Its fields are final and it can't extend another class, but it can implement interfaces. `Stream.toList()` always returns an unmodifiable list, while `Collectors.toList()` promises nothing about that.

### <span style="color:hsl(340,70%,60%)">Java 17 (September 2021, LTS)</span>

<img src="images/tables/README/java-17-september-2021-lts.webp" width="700" alt="Table: Java 17 (September 2021, LTS) (SealedClassesTest, RandomGeneratorTest)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Java 17 (September 2021, LTS) -->
| Test | Shows |
|------|-------|
| [SealedClassesTest](core/src/test/java/com/org/java17/SealedClassesTest.java) | `sealed` and `permits`, `final` and `non-sealed` subtypes, a `switch` that needs no `default` |
| [RandomGeneratorTest](core/src/test/java/com/org/java17/RandomGeneratorTest.java) | [`RandomGenerator`][RandomGenerator], choosing an algorithm with [`RandomGeneratorFactory`][RandomGeneratorFactory], seeds, jumping ahead |

</details>

A sealed type lists the classes that may extend it. Because the compiler knows them all, it can check that a `switch` handles each one. The `switch` over types itself only became final in Java 21.

### <span style="color:hsl(0,70%,60%)">Java 21 (September 2023, LTS)</span>

<img src="images/tables/README/java-21-september-2023-lts.webp" width="700" alt="Table: Java 21 (September 2023, LTS) (VirtualThreadsTest, PatternMatchingSwitchTest, RecordPatternsTest, SequencedCollectionsTest, MathClampTest)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Java 21 (September 2023, LTS) -->
| Test | Shows |
|------|-------|
| [VirtualThreadsTest](core/src/test/java/com/org/java21/VirtualThreadsTest.java) | [`Thread.ofVirtual`][Thread], [`Executors.newVirtualThreadPerTaskExecutor`][Executors], many blocked threads on few platform threads |
| [PatternMatchingSwitchTest](core/src/test/java/com/org/java21/PatternMatchingSwitchTest.java) | `switch` over types, guards with `when`, `case null` |
| [RecordPatternsTest](core/src/test/java/com/org/java21/RecordPatternsTest.java) | Taking a record apart: `obj instanceof Point(int x, int y)` |
| [SequencedCollectionsTest](core/src/test/java/com/org/java21/SequencedCollectionsTest.java) | [`getFirst`][SequencedCollection], `getLast`, `reversed` on lists, deques and [linked maps][SequencedMap] |
| [MathClampTest](core/src/test/java/com/org/java21/MathClampTest.java) | [`Math.clamp`][Math] keeps a value inside a range |

</details>

### <span style="color:hsl(20,80%,58%)">Java 22 (March 2024)</span>

<img src="images/tables/README/java-22-march-2024.webp" width="700" alt="Table: Java 22 (March 2024) (UnnamedVariablesTest)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Java 22 (March 2024) -->
| Test | Shows |
|------|-------|
| [UnnamedVariablesTest](core/src/test/java/com/org/java22/UnnamedVariablesTest.java) | `_` for a variable you must declare but don't need, in `catch`, loops, lambdas and patterns |

</details>

### <span style="color:hsl(80,80%,50%)">Java 23 (September 2024)</span>

<img src="images/tables/README/java-23-september-2024.webp" width="700" alt="Table: Java 23 (September 2024) (PrimitivePatternsTest, StructuredConcurrencyTest, ScopedValuesTest)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Java 23 (September 2024) -->
| Test | Shows |
|------|-------|
| [PrimitivePatternsTest](core/src/test/java/com/org/java23/PrimitivePatternsTest.java) | **Preview.** Primitive types in patterns: `case int i`, and `x instanceof byte b` as a check that nothing is lost |
| [StructuredConcurrencyTest](core/src/test/java/com/org/java23/StructuredConcurrencyTest.java) | **Preview**, first in Java 21. [`StructuredTaskScope.open`][StructuredTaskScope] with its joiners, in the JDK 27 form |
| [ScopedValuesTest](core/src/test/java/com/org/java23/ScopedValuesTest.java) | First a preview in Java 21, final since Java 25. [`ScopedValue.where(…).run(…)`][ScopedValue], nesting, inheritance by subtasks |

</details>

A scoped value replaces many uses of [`ThreadLocal`][ThreadLocal]. It can't be changed and it can't be forgotten, because the binding ends with the block. Subtasks forked in a `StructuredTaskScope` inherit it. Threads you start yourself don't.

### <span style="color:hsl(300,70%,60%)">Java 24 (March 2025)</span>

<img src="images/tables/README/java-24-march-2025.webp" width="700" alt="Table: Java 24 (March 2025) (StreamGatherersTest, SynchronizedVirtualThreadsTest)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Java 24 (March 2025) -->
| Test | Shows |
|------|-------|
| [StreamGatherersTest](core/src/test/java/com/org/java24/StreamGatherersTest.java) | [`Stream.gather`][Stream] with the built-in [`Gatherers`][Gatherers] `windowFixed`, `windowSliding`, `scan`, `fold`, `mapConcurrent`, and a [`Gatherer`][Gatherer] of your own |
| [SynchronizedVirtualThreadsTest](core/src/test/java/com/org/java24/SynchronizedVirtualThreadsTest.java) | Virtual threads that block inside `synchronized` no longer hold on to their platform thread |

</details>

A gatherer is to the middle of a stream what a collector is to its end: you can add your own step. It has up to four parts: create the state, handle one element, combine states when running in parallel, and finish.

### <span style="color:hsl(165,80%,45%)">Java 25 (September 2025, LTS)</span>

<img src="images/tables/README/java-25-september-2025-lts.webp" width="700" alt="Table: Java 25 (September 2025, LTS) (Java25FeaturesTest)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Java 25 (September 2025, LTS) -->
| Test | Shows |
|------|-------|
| [Java25FeaturesTest](core/src/test/java/com/org/java25/Java25FeaturesTest.java) | Statements before `super(…)`, and `import module java.base` |

</details>

Code before `super(…)` can check arguments or set fields, but it can't use the object yet. One module import replaces the imports of every package that the module exports.

### <span style="color:hsl(45,80%,50%)">Java 26 (March 2026)</span>

<img src="images/tables/README/java-26-march-2026.webp" width="700" alt="Table: Java 26 (March 2026) (Java26FeaturesTest)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Java 26 (March 2026) -->
| Test | Shows |
|------|-------|
| [Java26FeaturesTest](core/src/test/java/com/org/java26/Java26FeaturesTest.java) | **Preview:** `LazyConstant` and `List.ofLazy`. Final: `UUID.ofEpochMillis`, `Comparator.max` and `min`, HTTP/3 in `HttpClient` |

</details>

A lazy constant is computed on first use, at most once, even when several threads ask at the same time. HTTP/3 is used only if you ask for it; the default stays HTTP/2.

Java 27 has no test package yet. The build runs on it, and [section 8](#java-version-quick-reference) lists what it added.

<a id="algorithms-and-complexity"></a>
## <span style="color:hsl(20,80%,58%)">6. 📐 <a name="h-06-algorithms-and-complexity"><img src="images/icons/heading/README/06-algorithms-and-complexity.svg" height="36" align="middle" alt="Algorithms and complexity"></a></span>

Each test names its cost in big-O notation, and most classes group their tests by that cost. Read a class from top to bottom and you have a cheat sheet.

<img src="images/tables/README/algorithms-and-complexity.webp" width="700" alt="Table: Algorithms and complexity (Data structures, Scanning a sequence, Trying possibilities, Bits)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Algorithms and complexity -->
| Kind | Tests |
|------|-------|
| **Data structures** | [ArrayComplexityTest](core/src/test/java/com/org/java/collections/ArrayComplexityTest.java), [StringComplexityTest](core/src/test/java/com/org/java/collections/StringComplexityTest.java), [LinkedListComplexityTest](core/src/test/java/com/org/java/collections/LinkedListComplexityTest.java), [StackComplexityTest](core/src/test/java/com/org/java/collections/StackComplexityTest.java), [QueueComplexityTest](core/src/test/java/com/org/java/collections/QueueComplexityTest.java), [HashingComplexityTest](core/src/test/java/com/org/java/collections/HashingComplexityTest.java), [HeapPriorityQueueTest](core/src/test/java/com/org/java/collections/HeapPriorityQueueTest.java), [TreeComplexityTest](core/src/test/java/com/org/java/collections/TreeComplexityTest.java), [TrieTest](core/src/test/java/com/org/java/collections/TrieTest.java), [GraphTest](core/src/test/java/com/org/java/collections/GraphTest.java) |
| **Scanning a sequence** | [TwoPointerTest](core/src/test/java/com/org/java/collections/TwoPointerTest.java), [SlidingWindowTest](core/src/test/java/com/org/java/collections/SlidingWindowTest.java), [BinarySearchTest](core/src/test/java/com/org/java/collections/BinarySearchTest.java), [IntervalsTest](core/src/test/java/com/org/java/collections/IntervalsTest.java) |
| **Trying possibilities** | [RecursionTest](core/src/test/java/com/org/java/collections/RecursionTest.java), [BacktrackingTest](core/src/test/java/com/org/java/collections/BacktrackingTest.java), [GreedyTest](core/src/test/java/com/org/java/collections/GreedyTest.java), [DynamicProgramming1DTest](core/src/test/java/com/org/java/collections/DynamicProgramming1DTest.java), [DynamicProgramming2DTest](core/src/test/java/com/org/java/collections/DynamicProgramming2DTest.java) |
| **Bits** | [BitManipulationTest](core/src/test/java/com/org/java/collections/BitManipulationTest.java) |

</details>

<a id="interview-questions"></a>
## <span style="color:hsl(165,80%,58%)">7. 💼 <a name="h-07-interview-questions"><img src="images/icons/heading/README/07-interview-questions.svg" height="36" align="middle" alt="Interview questions"></a></span>

47 solutions to questions from *Cracking the Coding Interview*, written mostly without library classes so that the algorithm stays visible. The question is the comment at the top of each class. ✅ means that [InterviewSolutionsTest](cracking-coding-interview/src/test/java/com/org/interview/InterviewSolutionsTest.java) checks the result; the others only have a `main` method.

<img src="images/tables/README/interview-questions.webp" width="700" alt="Table: Interview questions (Strings and arrays, Linked lists, Stacks and queues, Trees and graphs, Bits, Recursion and dynamic programming, Sorting and searching)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Interview questions -->
| Topic | Solutions |
|-------|-----------|
| **Strings and arrays** | [Q1 Unique characters](cracking-coding-interview/src/main/java/com/org/interview/Q1_UniqueCharacters.java) ✅, [Q2 Reverse string](cracking-coding-interview/src/main/java/com/org/interview/Q2_ReverseString.java), [Q3 Remove duplicates](cracking-coding-interview/src/main/java/com/org/interview/Q3_RemoveDuplicates.java), [Q4 Anagram](cracking-coding-interview/src/main/java/com/org/interview/Q4_Anagram.java) ✅, [Q5 Replace spaces](cracking-coding-interview/src/main/java/com/org/interview/Q5_ReplaceSpaces.java), [Q6 Rotate matrix](cracking-coding-interview/src/main/java/com/org/interview/Q6_RotateMatrix.java) ✅, [Q7 Zero matrix](cracking-coding-interview/src/main/java/com/org/interview/Q7_ZeroMatrix.java), [Q8 String rotation](cracking-coding-interview/src/main/java/com/org/interview/Q8_StringRotation.java) ✅ |
| **Linked lists** | [Q9 Remove duplicates](cracking-coding-interview/src/main/java/com/org/interview/Q9_RemoveDuplicates.java) ✅, [Q10 Nth to last](cracking-coding-interview/src/main/java/com/org/interview/Q10_NthToLast.java) ✅, [Q11 Delete middle node](cracking-coding-interview/src/main/java/com/org/interview/Q11_DeleteMiddleNode.java), [Q12 Add numbers](cracking-coding-interview/src/main/java/com/org/interview/Q12_AddNumbers.java), [Q13 Circular linked list](cracking-coding-interview/src/main/java/com/org/interview/Q13_CircularLinkedList.java) |
| **Stacks and queues** | [Q14 Three stacks](cracking-coding-interview/src/main/java/com/org/interview/Q14_ThreeStacks.java) ✅, [Q15 Stack with min](cracking-coding-interview/src/main/java/com/org/interview/Q15_StackWithMin.java), [Q16 Set of stacks](cracking-coding-interview/src/main/java/com/org/interview/Q16_SetOfStacks.java) ✅, [Q17 Towers of Hanoi](cracking-coding-interview/src/main/java/com/org/interview/Q17_TowersOfHanoi.java) ✅, [Q18 Queue with stacks](cracking-coding-interview/src/main/java/com/org/interview/Q18_QueueWithStacks.java) ✅, [Q19 Sort stack](cracking-coding-interview/src/main/java/com/org/interview/Q19_SortStack.java) ✅ |
| **Trees and graphs** | [Q20 Check balanced](cracking-coding-interview/src/main/java/com/org/interview/Q20_CheckBalanced.java), [Q21 Route between nodes](cracking-coding-interview/src/main/java/com/org/interview/Q21_RouteBetweenNodes.java), [Q22 Minimal tree](cracking-coding-interview/src/main/java/com/org/interview/Q22_MinimalTree.java), [Q23 List of depths](cracking-coding-interview/src/main/java/com/org/interview/Q23_ListOfDepths.java) ✅, [Q24 Inorder successor](cracking-coding-interview/src/main/java/com/org/interview/Q24_InorderSuccessor.java) ✅, [Q25 First common ancestor](cracking-coding-interview/src/main/java/com/org/interview/Q25_FirstCommonAncestor.java), [Q26 Check subtree](cracking-coding-interview/src/main/java/com/org/interview/Q26_CheckSubtree.java), [Q27 Paths with sum](cracking-coding-interview/src/main/java/com/org/interview/Q27_PathsWithSum.java) |
| **Bits** | [Q28 Insertion](cracking-coding-interview/src/main/java/com/org/interview/Q28_Insertion.java) ✅, [Q29 Binary to string](cracking-coding-interview/src/main/java/com/org/interview/Q29_BinaryToString.java) ✅, [Q30 Next number](cracking-coding-interview/src/main/java/com/org/interview/Q30_NextNumber.java) ✅, [Q31 Bits to convert](cracking-coding-interview/src/main/java/com/org/interview/Q31_BitsToConvert.java) ✅, [Q32 Pairwise swap](cracking-coding-interview/src/main/java/com/org/interview/Q32_PairwiseSwap.java), [Q33 Missing number](cracking-coding-interview/src/main/java/com/org/interview/Q33_MissingNumber.java) |
| **Recursion and dynamic programming** | [Q34 Fibonacci](cracking-coding-interview/src/main/java/com/org/interview/Q34_Fibonacci.java) ✅, [Q35 Robot paths](cracking-coding-interview/src/main/java/com/org/interview/Q35_RobotPaths.java) ✅, [Q36 Subsets](cracking-coding-interview/src/main/java/com/org/interview/Q36_Subsets.java), [Q37 Permutations](cracking-coding-interview/src/main/java/com/org/interview/Q37_Permutations.java), [Q38 Parentheses](cracking-coding-interview/src/main/java/com/org/interview/Q38_Parentheses.java), [Q39 Paint fill](cracking-coding-interview/src/main/java/com/org/interview/Q39_PaintFill.java), [Q40 Coin change](cracking-coding-interview/src/main/java/com/org/interview/Q40_CoinChange.java) ✅, [Q41 Eight queens](cracking-coding-interview/src/main/java/com/org/interview/Q41_EightQueens.java) |
| **Sorting and searching** | [Q42 Merge sorted](cracking-coding-interview/src/main/java/com/org/interview/Q42_MergeSorted.java), [Q43 Anagram sort](cracking-coding-interview/src/main/java/com/org/interview/Q43_AnagramSort.java), [Q44 Rotated array search](cracking-coding-interview/src/main/java/com/org/interview/Q44_RotatedArraySearch.java), [Q45 Sparse search](cracking-coding-interview/src/main/java/com/org/interview/Q45_SparseSearch.java), [Q46 Sorted matrix search](cracking-coding-interview/src/main/java/com/org/interview/Q46_SortedMatrixSearch.java), [Q47 Circus tower](cracking-coding-interview/src/main/java/com/org/interview/Q47_CircusTower.java) |

</details>

<a id="java-version-quick-reference"></a>
## <span style="color:hsl(192,80%,58%)">8. 📚 <a name="h-08-java-version-quick-reference"><img src="images/icons/heading/README/08-java-version-quick-reference.svg" height="36" align="middle" alt="Java Version Quick Reference"></a></span>

As of 2026. *Incubator* and *preview* features need a flag to use; everything else is final.

<img src="images/tables/README/java-version-quick-reference.webp" width="671" alt="Table: Java Version Quick Reference (Java 8 (LTS), Java 9, Java 10, Java 11 (LTS), Java 12, Java 13, Java 14, Java 15, Java 16, Java 17 (LTS), Java 18, Java 19, Java 20, Java 21 (LTS), Java 22, Java 23, Java 24, Java …)">

<details><summary>Table as text (to search, copy and use the links)</summary>

<!-- title: Java Version Quick Reference -->
| Version | Release | Main features |
|---------|---------|---------------|
| **Java 8** (LTS) | Mar 2014 | Lambdas, streams, `Optional`, default methods, date/time API, `CompletableFuture` |
| **Java 9** | Sep 2017 | Modules (JPMS), collection factory methods, more stream methods, private interface methods |
| **Java 10** | Mar 2018 | `var`, `copyOf`, `toUnmodifiableList/Set/Map` |
| **Java 11** (LTS) | Sep 2018 | `strip`, `isBlank`, `lines`, `repeat`, `Files.readString/writeString`, `Predicate.not`, HTTP client |
| **Java 12** | Mar 2019 | `Collectors.teeing`, `String.indent/transform`, `Files.mismatch`. Preview: switch expressions |
| **Java 13** | Sep 2019 | Preview: text blocks, switch expressions |
| **Java 14** | Mar 2020 | Switch expressions, helpful `NullPointerException` messages. Preview: `instanceof` patterns, records, text blocks |
| **Java 15** | Sep 2020 | Text blocks, `String.formatted/stripIndent/translateEscapes`. Preview: sealed classes |
| **Java 16** | Mar 2021 | Records, `instanceof` patterns, `Stream.toList`, `Stream.mapMulti` |
| **Java 17** (LTS) | Sep 2021 | Sealed classes, new random number generators. Preview: patterns in `switch` |
| **Java 18** | Mar 2022 | UTF-8 by default, simple web server (`jwebserver`), code snippets in Javadoc |
| **Java 19** | Sep 2022 | Preview: virtual threads, record patterns. Incubator: structured concurrency |
| **Java 20** | Mar 2023 | Preview: virtual threads, record patterns. Incubator: scoped values, structured concurrency |
| **Java 21** (LTS) | Sep 2023 | Virtual threads, sequenced collections, record patterns, patterns in `switch`, `Math.clamp`. Preview: scoped values, structured concurrency |
| **Java 22** | Mar 2024 | Unnamed variables `_`, foreign function and memory API. Preview: stream gatherers |
| **Java 23** | Sep 2024 | Markdown in Javadoc. Preview: primitive types in patterns, module imports |
| **Java 24** | Mar 2025 | Stream gatherers, class-file API, no pinning in `synchronized` |
| **Java 25** (LTS) | Sep 2025 | Scoped values, module imports, statements before `super()`. Preview: stable values |
| **Java 26** | Mar 2026 | HTTP/3 in the HTTP client, `UUID.ofEpochMillis`. Preview: lazy constants, the new name for stable values |
| **Java 27** | Sep 2026 | Compact object headers on by default, `String.encodedLength`. Still in preview: structured concurrency, primitive types in patterns, lazy constants |

</details>

<a id="design-decisions"></a>
## <span style="color:hsl(329,80%,58%)">9. 🧭 <a name="h-09-design-decisions"><img src="images/icons/heading/README/09-design-decisions.svg" height="36" align="middle" alt="Design Decisions"></a></span>

- **Tests are the specification.** The name of a test, and in most classes its [`@DisplayName`][DisplayName], states the rule. The assertion proves it.
- **Wrong ways are labelled.** Some examples fail or lose data on purpose. They say so in a comment next to the line, and show the right way too.
- **Helper types live in the test.** Records, sealed types and small interfaces are nested in the class that uses them, so one file tells the whole story.
- **No mocks.** Tests call the real JDK. File tests use JUnit's [`@TempDir`][TempDir].

<!-- Library classes mentioned above, linked to their source at the versions this project builds with. -->

[Character]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/lang/Character.java
[Collection]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/Collection.java
[Collectors]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/stream/Collectors.java
[DisplayName]: https://github.com/junit-team/junit-framework/blob/r6.1.3/junit-jupiter-api/src/main/java/org/junit/jupiter/api/DisplayName.java
[Executors]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/concurrent/Executors.java
[Files]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/nio/file/Files.java
[Gatherer]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/stream/Gatherer.java
[Gatherers]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/stream/Gatherers.java
[List]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/List.java
[Map]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/Map.java
[Math]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/lang/Math.java
[Optional]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/Optional.java
[Path]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/nio/file/Path.java
[Predicate]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/function/Predicate.java
[RandomGenerator]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/random/RandomGenerator.java
[RandomGeneratorFactory]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/random/RandomGeneratorFactory.java
[ScopedValue]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/lang/ScopedValue.java
[SequencedCollection]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/SequencedCollection.java
[SequencedMap]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/SequencedMap.java
[Set]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/Set.java
[Stream]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/stream/Stream.java
[String]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/lang/String.java
[StructuredTaskScope]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/concurrent/StructuredTaskScope.java
[TempDir]: https://github.com/junit-team/junit-framework/blob/r6.1.3/junit-jupiter-api/src/main/java/org/junit/jupiter/api/io/TempDir.java
[Thread]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/lang/Thread.java
[ThreadLocal]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/lang/ThreadLocal.java
