class User {
    private final String name;
    private final int age;
    public User(String name, int age) { this.name = name; this.age = age; }
    public User(String name) { this(name, 0); }
    public String toString(){ return name+" ("+age+")"; }
}
public class ConstructorsDemo {
    public static void main(String[] args) {
        System.out.println(new User("Alice", 30));
        System.out.println(new User("Bob"));
    }
}
