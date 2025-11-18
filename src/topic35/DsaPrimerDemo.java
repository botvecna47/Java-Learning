import java.util.*;

public class DsaPrimerDemo {
    // Two pointers example: hasPairWithSum on sorted array
    static boolean hasPairWithSum(int[] a, int target) {
        int i = 0, j = a.length - 1;
        while (i < j) {
            int s = a[i] + a[j];
            if (s == target) return true;
            if (s < target) i++; else j--;
        }
        return false;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,4,7,11,15};
        System.out.println("pair(15)=" + hasPairWithSum(arr, 15)); // 4+11
        System.out.println("pair(10)=" + hasPairWithSum(arr, 10));
        System.out.println("Big-O: two-pointers on sorted array is O(n)");
    }
}
