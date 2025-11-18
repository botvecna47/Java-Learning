public class OperatorsDemo {
    public static void main(String[] args) {
        int x = 7, y = 3;
        System.out.println(x + y);
        System.out.println(x / y);
        System.out.println((double) x / y);
        int m = 0b1010, n = 0b1100;
        System.out.println(m & n);
        System.out.println(m | n);
        System.out.println(m ^ n);
        System.out.println(~m);
        int a = 5, b = 10;
        int max = (a > b) ? a : b;
        System.out.println("max=" + max);
    }
}
