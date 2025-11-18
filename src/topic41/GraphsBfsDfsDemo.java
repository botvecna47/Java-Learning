import java.util.*;

public class GraphsBfsDfsDemo {
    static List<List<Integer>> graph(int n, int[][] edges){
        List<List<Integer>> g = new ArrayList<>();
        for(int i=0;i<n;i++) g.add(new ArrayList<>());
        for(int[] e: edges){ g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }
        return g;
    }
    static List<Integer> bfs(List<List<Integer>> g, int s){
        boolean[] vis = new boolean[g.size()];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>();
        vis[s]=true; q.add(s);
        while(!q.isEmpty()){
            int u=q.poll(); order.add(u);
            for(int v: g.get(u)) if(!vis[v]){ vis[v]=true; q.add(v);} }
        return order;
    }
    static void dfsRec(List<List<Integer>> g, int u, boolean[] vis, List<Integer> order){
        vis[u]=true; order.add(u);
        for(int v: g.get(u)) if(!vis[v]) dfsRec(g,v,vis,order);
    }
    static List<Integer> dfs(List<List<Integer>> g, int s){
        boolean[] vis = new boolean[g.size()];
        List<Integer> order = new ArrayList<>();
        dfsRec(g,s,vis,order); return order;
    }
    public static void main(String[] args){
        int n=6; int[][] edges={{0,1},{0,2},{1,3},{2,4},{4,5}};
        List<List<Integer>> g = graph(n, edges);
        System.out.println("bfs=" + bfs(g,0));
        System.out.println("dfs=" + dfs(g,0));
    }
}
