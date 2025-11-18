import java.util.*;

public class SlidingWindowPrefixDemo {
    static int maxSumFixedWindow(int[] a, int k){
        int n=a.length; if(k>n) return 0; int sum=0, best=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){ sum+=a[i]; if(i>=k) sum-=a[i-k]; if(i>=k-1) best=Math.max(best,sum); }
        return best;
    }
    static int countSubarraysSumK(int[] a, int k){ // can handle negatives
        Map<Integer,Integer> map = new HashMap<>(); map.put(0,1);
        int pref=0, cnt=0; for(int v: a){ pref+=v; cnt+=map.getOrDefault(pref-k,0); map.put(pref, map.getOrDefault(pref,0)+1); }
        return cnt;
    }
    public static void main(String[] args){
        int[] a = {1,4,2,10,2,3,1,0,20};
        System.out.println("maxSum(k=4)=" + maxSumFixedWindow(a,4));
        int[] b = {1,2,3,0,3};
        System.out.println("count sum=3=" + countSubarraysSumK(b,3));
    }
}
