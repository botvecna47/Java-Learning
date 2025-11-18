import java.util.*;

public class PracticeDemo {
    // Two-sum using hash map (easy)
    static int[] twoSum(int[] a, int target){
        Map<Integer,Integer> idx = new HashMap<>();
        for(int i=0;i<a.length;i++){
            int need = target - a[i];
            if(idx.containsKey(need)) return new int[]{idx.get(need), i};
            idx.put(a[i], i);
        }
        return new int[]{-1,-1};
    }

    // Simple BFS traversal (easy)
    static List<Integer> bfs(List<List<Integer>> g, int s){
        boolean[] vis=new boolean[g.size()];
        ArrayDeque<Integer> q=new ArrayDeque<>();
        List<Integer> order=new ArrayList<>();
        vis[s]=true; q.add(s);
        while(!q.isEmpty()){
            int u=q.poll(); order.add(u);
            for(int v: g.get(u)) if(!vis[v]){ vis[v]=true; q.add(v);} }
        return order;
    }

    public static void main(String[] args){
        System.out.println("twoSum=" + Arrays.toString(twoSum(new int[]{2,7,11,15},9)));
        List<List<Integer>> g = new ArrayList<>();
        for(int i=0;i<4;i++) g.add(new ArrayList<>());
        g.get(0).add(1); g.get(0).add(2); g.get(1).add(3); g.get(2).add(3);
        System.out.println("bfs=" + bfs(g,0));
    }
}
