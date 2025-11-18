# Java Curriculum

- **[path]** `C:\Users\Darshdeep\Desktop\Code\Java\Java-Curriculum\`
- **[jdk target]** JDK 21 (LTS). Latest feature release is JDK 23; you may use it too. Verify with `java -version` and update if needed.
- **[how to run]** Each topic has code snippets you can copy into a `.java` file and run via CLI or IDE.

## Navigation
- [1. Introduction to Java and Tooling](./1. Introduction to Java and Tooling.md)
- [2. Java Program Structure and main method](./2. Java Program Structure and main method.md)
- [3. Variables, Types, and Literals](./3. Variables, Types, and Literals.md)
- [4. Operators and Expressions](./4. Operators and Expressions.md)
- [5. Control Flow - if, switch, loops](./5. Control Flow - if, switch, loops.md)
- [6. Methods - Declarations, Overloading, Varargs](./6. Methods - Declarations, Overloading, Varargs.md)
- [7. Arrays and Multidimensional Arrays](./7. Arrays and Multidimensional Arrays.md)
- [8. Strings and StringBuilder](./8. Strings and StringBuilder.md)
- [9. Input-Output Basics and Scanner](./9. Input-Output Basics and Scanner.md)
- [10. Packages, Imports, and Access Modifiers](./10. Packages, Imports, and Access Modifiers.md)
- [11. Object-Oriented Basics](./11. Object-Oriented Basics.md)
- [12. Constructors, this, and static](./12. Constructors, this, and static.md)
- [13. Encapsulation - Getters, Setters, and Immutability](./13. Encapsulation - Getters, Setters, and Immutability.md)
- [14. Inheritance and super](./14. Inheritance and super.md)
- [15. Polymorphism and Method Overriding](./15. Polymorphism and Method Overriding.md)
- [16. Abstraction](./16. Abstraction.md)
- [17. Nested, Inner, and Anonymous Classes](./17. Nested, Inner, and Anonymous Classes.md)
- [18. Enums and Records (if using Java 16+)](./18. Enums and Records (if using Java 16+).md)
- [19. Exception Handling](./19. Exception Handling.md)
- [20. Creating and Throwing Custom Exceptions](./20. Creating and Throwing Custom Exceptions.md)
- [21. Java Collections Framework - List, Set, Map](./21. Java Collections Framework - List, Set, Map.md)
- [22. Generics - Type Parameters and Bounds](./22. Generics - Type Parameters and Bounds.md)
- [23. Iteration - for-each, Iterator, Iterable, Streams Intro](./23. Iteration - for-each, Iterator, Iterable, Streams Intro.md)
- [24. Comparable, Comparator, and Sorting](./24. Comparable, Comparator, and Sorting.md)
- [25. Functional Interfaces and Lambdas](./25. Functional Interfaces and Lambdas.md)
- [26. Optional and Null-Safety Patterns](./26. Optional and Null-Safety Patterns.md)
- [27. Date and Time API (java.time)](./27. Date and Time API (java.time).md)
- [28. File I-O (NIO.2) - Paths, Files, Walk](./28. File I-O (NIO.2) - Paths, Files, Walk.md)
- [29. Concurrency Basics - Thread, Runnable, Executors](./29. Concurrency Basics - Thread, Runnable, Executors.md)
- [30. Synchronization, Locks, and Concurrent Collections](./30. Synchronization, Locks, and Concurrent Collections.md)
- [31. Unit Testing with JUnit](./31. Unit Testing with JUnit.md)
- [32. Debugging and Logging (Logger)](./32. Debugging and Logging (Logger).md)
- [33. Common Utility Classes (Objects, Math, Random, UUID)](./33. Common Utility Classes (Objects, Math, Random, UUID).md)
- [34. BigInteger and BigDecimal](./34. BigInteger and BigDecimal.md)
- [35. DSA Primer - Complexity and Problem-Solving Patterns](./35. DSA Primer - Complexity and Problem-Solving Patterns.md)
- [36. Arrays and Two-Pointers DSA](./36. Arrays and Two-Pointers DSA.md)
- [37. Hashing and Frequency Maps](./37. Hashing and Frequency Maps.md)
- [38. Stacks, Queues, Deques](./38. Stacks, Queues, Deques.md)
- [39. Linked Lists - Singly and Doubly](./39. Linked Lists - Singly and Doubly.md)
- [40. Trees and Binary Search Trees](./40. Trees and Binary Search Trees.md)
- [41. Graphs - Representation and Traversals (BFS, DFS)](./41. Graphs - Representation and Traversals (BFS, DFS).md)
- [42. Heaps and Top-K Patterns](./42. Heaps and Top-K Patterns.md)
- [43. Sorting Algorithms and Custom Comparators](./43. Sorting Algorithms and Custom Comparators.md)
- [44. Binary Search and Search Patterns](./44. Binary Search and Search Patterns.md)
- [45. Recursion and Backtracking](./45. Recursion and Backtracking.md)
- [46. Dynamic Programming - Tabulation and Memoization](./46. Dynamic Programming - Tabulation and Memoization.md)
- [47. Sliding Window and Prefix Sum](./47. Sliding Window and Prefix Sum.md)
- [48. Greedy Algorithms](./48. Greedy Algorithms.md)
- [49. String Algorithms - KMP and Rabin-Karp Basics](./49. String Algorithms - KMP and Rabin-Karp Basics.md)
- [50. Practice - Putting It All Together + Tips](./50. Practice - Putting It All Together + Tips.md)

## Tooling Setup (Quick)
- **[JDK]** Install JDK 21 (LTS) from Oracle, Eclipse Temurin, or Microsoft Build of OpenJDK.
- **[verify]** In PowerShell: `java -version` and `javac -version`.
- **[env]** Ensure `JAVA_HOME` points to your JDK and `%JAVA_HOME%\bin` is on `PATH`.

## IDE Setup (Quick)
- **[IntelliJ IDEA]** New Project → Java SDK (21) → Create. Right-click file → Run.
- **[Eclipse]** File → New → Java Project → Configure JRE 21 → New Class → Run As → Java Application.

## CLI Run (Quick)
```powershell
# compile
javac Hello.java
# run
java Hello
```

## Running src Examples
- **[non-packaged]** Classes under `src/topicN` without a `package` declaration (classpath is that folder):
```powershell
# Example: topic6 (no package)
javac src/topic6/MethodsDemo.java
java -cp src/topic6 MethodsDemo
```
- **[packaged]** Classes with `package` (e.g., `com.example.app`) must be compiled with output dir and run via that dir on classpath:
```powershell
# Example: topic10 packaged class
javac -d out src/topic10/com/example/app/App.java
java -cp out com.example.app.App
```

## Next Steps
Open `1. Introduction to Java and Tooling.md` to begin. Each topic ends with 5–10 exercises and brief quizzes. Prev/Next links let you navigate linearly.
