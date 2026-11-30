package week16.graph;
import java.util.*;


public class DfsTraversal {
	int vertices ;
	List<List<Integer>> adj;
	
	DfsTraversal(int vertices){
		this.vertices = vertices;
		adj = new ArrayList<>();
		for(int i=0;i<vertices;i++) {
			adj.add(new ArrayList<>());
		}
	}
	
	void addEdge(int u, int v) {
		adj.get(u).add(v);
		adj.get(v).add(u);
	}
	
	void dfs(int start) {
		boolean[] visited = new boolean[vertices];
		dfsUtil(start,visited);
		System.out.println();
	}
	
	void dfsUtil(int u,boolean[] visited) {
		visited[u]=true;
		System.out.print(u + " ");
		for(int next : adj.get(u)) {
			if(!visited[next]) {
				dfsUtil(next,visited);
			}
		}
	}
	
	public static void main(String[] args) {
		DfsTraversal g = new DfsTraversal(6);
		g.addEdge(0, 1);
		g.addEdge(0, 2);
		g.addEdge(1, 3);
		g.addEdge(1,4);
		g.addEdge(2,4);
		g.addEdge(4,5);
		g.dfs(0);
	}

}
