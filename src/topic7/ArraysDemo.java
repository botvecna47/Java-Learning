import java.util.Arrays;

public class ArraysDemo {
    public static void main(String[] args) {
        int[] a = {3, 1, 2};
        Arrays.sort(a);
        System.out.println("sorted=" + Arrays.toString(a));
        int idx = Arrays.binarySearch(a, 2);
        System.out.println("idx of 2=" + idx);
        int[][] jagged = new int[3][];
        for (int i = 0; i < 3; i++) jagged[i] = new int[i+1];
        System.out.println("rows=" + jagged.length);
    }
}
