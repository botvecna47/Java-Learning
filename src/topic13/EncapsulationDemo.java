final class PersonImmutable {
    private final String name;
    private final int age;
    public PersonImmutable(String name, int age){ this.name=name; this.age=age; }
    public String name(){ return name; }
    public int age(){ return age; }
}
class PersonMutable {
    private String name;
    private int age;
    public String getName(){ return name; }
    public void setName(String name){ if(name==null || name.isBlank()) throw new IllegalArgumentException("name"); this.name=name; }
    public int getAge(){ return age; }
    public void setAge(int age){ if(age<0) throw new IllegalArgumentException("age"); this.age=age; }
}
public class EncapsulationDemo {
    public static void main(String[] args) {
        PersonMutable p = new PersonMutable();
        p.setName("Ada"); p.setAge(25);
        System.out.println(p.getName()+": "+p.getAge());
        PersonImmutable im = new PersonImmutable("Bob", 30);
        System.out.println(im.name()+": "+im.age());
    }
}
