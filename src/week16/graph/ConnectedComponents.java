package week16.graph;

import java.util.ArrayList;
import java.util.List;

public class ConnectedComponents {
    static void dfs(int u, List<List<Integer>> adj, boolean[] visited) {
        visited[u] = true;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfs(v, adj, visited);
            }
        }
    }

    static int countComponents(List<List<Integer>> adj, int V) {
        boolean[] visited = new boolean[V];
        int count = 0;
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs(i, adj, visited);
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int V = 6;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());
        adj.get(0).add(1);
        adj.get(1).add(0);
        adj.get(1).add(2); 
        adj.get(2).add(1);
        adj.get(3).add(4);
        adj.get(4).add(3);
        System.out.println("Connected components: " + countComponents(adj, V));
    }
}
