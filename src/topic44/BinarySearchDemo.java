import java.util.Arrays;

public class BinarySearchDemo {
    static int lowerBound(int[] a, int target){
        int lo=0, hi=a.length; // [lo,hi)
        while(lo<hi){
            int mid=(lo+hi)>>>1;
            if(a[mid] < target) lo=mid+1; else hi=mid;
        }
        return lo; // first idx >= target
    }
    public static void main(String[] args){
        int[] a = {1,2,4,4,5,7};
        System.out.println("lb(4)=" + lowerBound(a,4));
        System.out.println("lb(3)=" + lowerBound(a,3));
        System.out.println("Arrays.binarySearch(5)=" + Arrays.binarySearch(a,5));
    }
}
