import java.util.*;

public class CollectionsDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("b","a","c"));
        Set<String> set = new HashSet<>(list);
        Map<String,Integer> map = new HashMap<>();
        for (String s : list) map.put(s, s.length());
        Collections.sort(list);
        System.out.println("list=" + list);
        System.out.println("set=" + set);
        System.out.println("map=" + map);
    }
}
