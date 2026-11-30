package week16.graph;
import java.util.*;


public class CycleDetection {
	
	static boolean hasCycle(List<List<Integer>> adj , int v) {
		boolean[] visited = new boolean[v];
		for(int i=0;i<v;i++) {
			if(!visited[i] && dfs(i,-1,adj,visited)) {
				return true;
			}
		}
		return false;
	}
	
	static boolean dfs(int u, int parent , List<List<Integer>> adj, boolean[] visited) {
		visited[u]=true;
		for(int next : adj.get(u)) {
			if(visited[next] && next != parent) {
				return true;
			}
			if(!visited[next] && dfs(next,u,adj,visited)) {
				return true;
			}
		}
		return false;
	}
    static void addEdge(List<List<Integer>> adj, int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<List<Integer>> triangle = new ArrayList<>();
        List<List<Integer>> path = new ArrayList<>();
        for (int i = 0; i < 3; i++) triangle.add(new ArrayList<>());
        for (int i = 0; i < 4; i++) path.add(new ArrayList<>());
        addEdge(triangle, 0, 1); addEdge(triangle, 1, 2); addEdge(triangle, 2, 0);
        addEdge(path, 0, 1); addEdge(path, 1, 2); addEdge(path, 2, 3);
        System.out.println("Triangle has cycle: " + hasCycle(triangle, 3));
        System.out.println("Path has cycle: " + hasCycle(path, 4));
    }


	}


