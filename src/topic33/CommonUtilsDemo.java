import java.util.*;

public class CommonUtilsDemo {
    public static void main(String[] args) {
        // Objects
        String s = null;
        String t = Objects.requireNonNullElse(s, "default");
        System.out.println("t=" + t);
        System.out.println("eq=" + Objects.equals("a", s));
        System.out.println("hash=" + Objects.hash("a", 1, true));

        // Math
        System.out.println("abs=" + Math.abs(-5));
        System.out.println("max=" + Math.max(2.3, 5.1));
        System.out.println("pow=" + Math.pow(2, 10));

        // Random and UUID
        Random rnd = new Random(42);
        System.out.println("rnd0..9=" + rnd.nextInt(10));
        System.out.println("uuid=" + UUID.randomUUID());
    }
}
