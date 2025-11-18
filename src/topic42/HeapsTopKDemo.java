import java.util.*;

public class HeapsTopKDemo {
    static List<Integer> topK(int[] a, int k){
        PriorityQueue<Integer> min = new PriorityQueue<>(k);
        for(int v: a){
            if(min.size()<k) min.offer(v);
            else if(v>min.peek()) { min.poll(); min.offer(v); }
        }
        ArrayList<Integer> out = new ArrayList<>(min);
        out.sort(Comparator.reverseOrder());
        return out;
    }
    public static void main(String[] args){
        int[] a = {5,1,9,2,7,3,8};
        System.out.println("top3=" + topK(a,3));
    }
}
