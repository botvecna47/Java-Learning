public class NestedClassesDemo {
    static class StaticNested { void hello(){ System.out.println("StaticNested.hello"); } }
    class Inner { void hello(){ System.out.println("Inner.hello"); } }
    public static void main(String[] args){
        StaticNested sn = new StaticNested(); sn.hello();
        NestedClassesDemo outer = new NestedClassesDemo();
        Inner in = outer.new Inner(); in.hello();
        Runnable anon = new Runnable(){ public void run(){ System.out.println("Anon.run"); } }; anon.run();
    }
}
