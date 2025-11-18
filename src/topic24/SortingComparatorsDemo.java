import java.util.*;

public class SortingComparatorsDemo {
    static class Person { String name; int age; Person(String n,int a){name=n;age=a;} public String toString(){return name+":"+age;} }
    public static void main(String[] args){
        List<Person> people = new ArrayList<>(List.of(new Person("Bob",30), new Person("Ada",25), new Person("Eve",30)));
        // Comparable-like: sort by name
        people.sort(Comparator.comparing(p -> p.name));
        System.out.println("by name=" + people);
        // Comparator chain: age asc, then name asc
        people.sort(Comparator.comparingInt((Person p)->p.age).thenComparing(p->p.name));
        System.out.println("age,name=" + people);
        // Nulls last example
        List<String> s = new ArrayList<>(Arrays.asList("b", null, "a"));
        s.sort(Comparator.nullsLast(Comparator.naturalOrder()));
        System.out.println("nullsLast=" + s);
    }
}
