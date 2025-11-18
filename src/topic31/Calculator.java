public class Calculator {
    public int add(int a, int b) { return a + b; }
    public int div(int a, int b) { if (b==0) throw new IllegalArgumentException("/0"); return a/b; }
    public static void main(String[] args){
        Calculator c = new Calculator();
        System.out.println("add=" + c.add(2,3));
        try{ System.out.println(c.div(1,0)); }catch(IllegalArgumentException e){ System.out.println("caught:"+e.getMessage()); }
    }
}
