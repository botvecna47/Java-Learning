import java.util.*;
import java.util.stream.*;

public class IterationStreamsDemo {
    public static void main(String[] args) {
        List<String> list = List.of("a","bb","ccc");
        // for-each
        for (String s : list) System.out.print(s + " ");
        System.out.println();
        // Iterator
        Iterator<String> it = list.iterator();
        while (it.hasNext()) System.out.print(it.next() + ",");
        System.out.println();
        // Stream intro
        long count = list.stream().filter(s -> s.length() >= 2).count();
        System.out.println("len>=2 count=" + count);
    }
}
