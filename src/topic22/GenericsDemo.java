import java.util.*;

public class GenericsDemo {
    static <T> T first(List<T> list) { return list.isEmpty() ? null : list.get(0); }
    static <T extends Number> double sum(Collection<T> nums){ double s=0; for(T n: nums) s+=n.doubleValue(); return s; }
    public static void main(String[] args){
        List<Integer> li = List.of(1,2,3);
        System.out.println("first=" + first(li));
        System.out.println("sum=" + sum(li));
    }
}
