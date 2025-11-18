import java.nio.file.*;
import java.io.IOException;
import java.util.stream.Stream;

public class NioFilesDemo {
    public static void main(String[] args) throws IOException {
        Path p = Path.of(".");
        System.out.println("cwd=" + p.toAbsolutePath());
        try (Stream<Path> s = Files.list(p)) {
            s.limit(5).forEach(System.out::println);
        }
        Path tmp = Files.createTempFile("demo", ".txt");
        Files.writeString(tmp, "hello nio2\n");
        System.out.println("tmp=" + tmp + " content=" + Files.readString(tmp).trim());
        Files.deleteIfExists(tmp);
    }
}
