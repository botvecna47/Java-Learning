# 9. Input/Output Basics and Scanner

- **[goal]** Read from console/files, write output, and parse inputs with `Scanner`.

## Console Input (Scanner)
```java
import java.util.*;
public class ReadDemo {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter n: ");
    int n = sc.nextInt();
    System.out.println("n=" + n);
    sc.close();
  }
}
```

## File Read (Basic)
```java
import java.nio.file.*;
import java.io.IOException;
public class FileReadDemo {
  public static void main(String[] args) throws IOException {
    String content = Files.readString(Path.of("sample.txt"));
    System.out.println(content);
  }
}
```

## Mini Quiz
- **[q1]** Why close `Scanner`? Any caveats with closing `System.in`?
- **[q2]** Which package provides `Files.readString`?

## Exercises (6)
1. **SumLines**: read integers from stdin until EOF and print sum.
2. **WordCount**: count words/lines/chars from a file.
3. **Copy**: copy file using `Files.copy`.
4. **FindReplace**: replace a word in a file.
5. **CSV Parse**: read CSV and compute totals.
6. **Prompt Loop**: simple menu read/execute until `exit`.

---
Prev: [8. Strings and StringBuilder](./8. Strings and StringBuilder.md)
Next: [10. Packages, Imports, and Access Modifiers](./10. Packages, Imports, and Access Modifiers.md)
