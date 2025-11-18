class AnimalP { void speak(){ System.out.println("?"); } }
class CatP extends AnimalP { @Override void speak(){ System.out.println("Meow"); } }
class DogP extends AnimalP { @Override void speak(){ System.out.println("Woof"); } }
public class PolymorphismDemo {
    static void makeSpeak(AnimalP a){ a.speak(); }
    public static void main(String[] args) { makeSpeak(new CatP()); makeSpeak(new DogP()); }
}
