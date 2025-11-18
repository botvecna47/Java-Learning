public class MethodsDemo {
    static int add(int a, int b) { return a + b; }
    static double add(double a, double b) { return a + b; }
    static int sum(int... nums) { int s=0; for (int n: nums) s+=n; return s; }
    static long fact(int n) { return n<=1?1:n*fact(n-1); }
    public static void main(String[] args) {
        System.out.println(add(2,3));
        System.out.println(add(2.5,3.5));
        System.out.println(sum(1,2,3,4));
        System.out.println(fact(5));
    }
}
