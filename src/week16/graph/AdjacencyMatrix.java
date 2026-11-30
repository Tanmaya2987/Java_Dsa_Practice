package week16.graph;

public class AdjacencyMatrix {

	static int V = 4;
	static int[][] adj = new int[V][V];

	// Add edge
	static void addEdge(int u, int v) {
		adj[u][v] = 1;
		adj[v][u] = 1;
	}

	// Remove edge
	static void removeEdge(int u, int v) {
		adj[u][v] = 0;
		adj[v][u] = 0;
	}

	// Check edge
	static boolean hasEdge(int u, int v) {
		return adj[u][v] == 1;
	}

	// Display graph
	static void display() {
		for (int i = 0; i < V; i++) {
			for (int j = 0; j < V; j++) {
				System.out.print(adj[i][j] + " ");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {

		addEdge(0, 1);
		addEdge(1, 2);
		addEdge(0, 3);
		addEdge(1, 3);

		System.out.println("Original Graph:");
		display();

		System.out.println(hasEdge(0, 1));

		removeEdge(0, 1);

		System.out.println("After removing edge 0-1:");
		display();
	}
}
