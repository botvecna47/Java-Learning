import java.util.*;

public class BacktrackingDemo {
    static void subsets(int[] a, int i, List<Integer> cur, List<List<Integer>> out){
        if(i==a.length){ out.add(new ArrayList<>(cur)); return; }
        subsets(a, i+1, cur, out); // skip
        cur.add(a[i]);
        subsets(a, i+1, cur, out); // take
        cur.remove(cur.size()-1);
    }
    public static void main(String[] args){
        int[] a = {1,2,3};
        List<List<Integer>> out = new ArrayList<>();
        subsets(a,0,new ArrayList<>(),out);
        System.out.println(out);
    }
}
