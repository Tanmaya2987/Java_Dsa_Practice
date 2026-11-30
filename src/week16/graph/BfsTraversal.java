package week16.graph;
import java.util.*;
import java.util.LinkedList;

public class BfsTraversal {
	int V;
	List<List<Integer>> adj ;
	
	BfsTraversal(int V){
		this.V=V;
		adj = new ArrayList<>();
		
		for(int i=0;i<V;i++) {
			adj.add(new ArrayList<>());
		}
	}
	
	public void addEdge(int u, int v) {
		adj.get(u).add(v);
		adj.get(v).add(u);
	}
	
	public boolean hasEdge(int u, int v) {
		return adj.get(u).contains(v);
	}
	
	public void bfs(int start) {
		boolean [] visited =new boolean[V];
		Queue<Integer> q = new LinkedList<>();
		visited[start]=true;
		q.add(start);
		while(!q.isEmpty()) {
			int curr = q.poll();
			System.out.print(curr + " ");
			for(int next : adj.get(curr)) {
				if(!visited[next]) {
					visited[next]=true;
					q.add(next);
				}
			}
		}
		System.out.println();
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BfsTraversal g = new BfsTraversal(6);
		g.addEdge(0, 1);
		g.addEdge(0, 2);
		g.addEdge(1, 3);
		g.addEdge(1,4);
		g.addEdge(2,4);
		g.addEdge(4,5);
		g.bfs(0);
		

	}

}
