class Animal { void speak(){ System.out.println("?"); } }
class Dog extends Animal { @Override void speak(){ System.out.println("Woof"); } }
public class InheritanceDemo {
    public static void main(String[] args) { new Dog().speak(); }
}
