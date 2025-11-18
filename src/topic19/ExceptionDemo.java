import java.io.*;
import java.nio.file.*;

public class ExceptionDemo {
    public static void main(String[] args) {
        // try-catch-finally
        try {
            int x = 10 / 0;
            System.out.println(x);
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("Finally runs");
        }

        // try-with-resources
        try (BufferedReader br = Files.newBufferedReader(Path.of("README.md"))) {
            System.out.println("First line: " + br.readLine());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
