class Person {
    String name;
    int age;
    void greet() { System.out.println("Hi, I'm " + name + ", " + age); }
}

public class OopBasicsDemo {
    public static void main(String[] args) {
        Person p = new Person();
        p.name = "Ada";
        p.age = 25;
        p.greet();
    }
}
