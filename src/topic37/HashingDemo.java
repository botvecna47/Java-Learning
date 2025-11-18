import java.util.*;

public class HashingDemo {
    public static void main(String[] args) {
        String text = "a b a c b a";
        Map<String, Integer> freq = new HashMap<>();
        for (String w : text.split(" ")) freq.merge(w, 1, Integer::sum);
        System.out.println("freq=" + freq);

        // equals/hashCode importance
        record Key(String a, int b) {}
        Map<Key, String> m = new HashMap<>();
        m.put(new Key("x", 1), "v1");
        System.out.println(m.get(new Key("x", 1))); // works due to record's equals/hashCode
    }
}
