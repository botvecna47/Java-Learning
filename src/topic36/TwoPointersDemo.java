import java.util.Arrays;

public class TwoPointersDemo {
    // Squares of a sorted array, result sorted (two pointers from ends)
    static int[] sortedSquares(int[] a){
        int n=a.length, i=0, j=n-1, k=n-1; int[] res=new int[n];
        while(i<=j){
            int li=a[i]*a[i], rj=a[j]*a[j];
            if(li>rj){ res[k--]=li; i++; } else { res[k--]=rj; j--; }
        }
        return res;
    }
    public static void main(String[] args){
        int[] a = {-7,-3,0,2,5};
        System.out.println("in=" + Arrays.toString(a));
        System.out.println("out=" + Arrays.toString(sortedSquares(a)));
    }
}
