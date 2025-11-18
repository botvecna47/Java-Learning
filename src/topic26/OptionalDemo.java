import java.util.*;

public class OptionalDemo {
    static Optional<String> findName(boolean present){ return present ? Optional.of("Ada") : Optional.empty(); }
    public static void main(String[] args){
        Optional<String> name = findName(args.length > 0);
        System.out.println(name.orElse("<none>"));
        name.map(String::toUpperCase).ifPresent(System.out::println);
        String value = name.orElseGet(() -> "generated" );
        System.out.println(value);
    }
}
