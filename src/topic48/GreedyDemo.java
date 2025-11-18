import java.util.*;

public class GreedyDemo {
    static double fractionalKnapsack(int[] value, int[] weight, int W){
        int n=value.length;
        Integer[] idx = new Integer[n];
        for(int i=0;i<n;i++) idx[i]=i;
        Arrays.sort(idx, Comparator.comparingDouble(i -> - (double)value[i]/weight[i]));
        double res=0; int cap=W;
        for(int i: idx){
            if(cap==0) break;
            int take = Math.min(weight[i], cap);
            res += ((double)take/weight[i]) * value[i];
            cap -= take;
        }
        return res;
    }
    public static void main(String[] args){
        int[] v={60,100,120}; int[] w={10,20,30};
        System.out.println("fractional knapsack W=50 => " + fractionalKnapsack(v,w,50));
    }
}
