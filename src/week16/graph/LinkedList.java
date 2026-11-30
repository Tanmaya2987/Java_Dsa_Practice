package week16.graph;

public class LinkedList {

	static class Node {
		int vertex;
		Node next;

		Node(int vertex) {
			this.vertex = vertex;
			this.next = null;
		}
	}

	static Node[] adj = new Node[5];

	static void addEdge(int u, int v) {
		Node newnode = new Node(v);
		newnode.next = adj[u];
		adj[u] = newnode;

		newnode = new Node(u);
		newnode.next = adj[v];
		adj[v] = newnode;
	}

	static void display() {
		for (int i = 0; i < adj.length; i++) {
			System.out.print(1 + "->");
			Node temp = adj[i];
			while (temp != null) {
				System.out.print(temp.vertex + " ");
				temp = temp.next;
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		addEdge(0, 1);
		addEdge(1, 2);
		addEdge(2, 3);
		addEdge(3, 4);
		addEdge(4, 0);
		addEdge(0, 3);

		display();

	}

}
