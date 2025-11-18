import java.util.*;
import java.util.function.*;

public class LambdasDemo {
    public static void main(String[] args) {
        Predicate<String> nonEmpty = s -> s != null && !s.isBlank();
        Function<String, Integer> length = String::length;
        List<String> data = Arrays.asList("", "hi", "java");
        data.stream().filter(nonEmpty).map(length).forEach(System.out::println);
    }
}
