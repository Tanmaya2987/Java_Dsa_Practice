package week16.graph;

import java.util.*;

public class AdjacencyList {

	static ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

	static int V = 4;

	// Initialize graph
	static void initialize() {
		for (int i = 0; i < V; i++) {
			adj.add(new ArrayList<>());
		}
	}

	// Add edge
	static void addEdge(int u, int v) {
		adj.get(u).add(v);
		adj.get(v).add(u);
	}

	// Remove edge
	static void removeEdge(int u, int v) {
		adj.get(u).remove(Integer.valueOf(v));
		adj.get(v).remove(Integer.valueOf(u));
	}

	// Check edge
	static boolean hasEdge(int u, int v) {
		return adj.get(u).contains(v);
	}

	// Display graph
	static void display() {
		for (int i = 0; i < V; i++) {
			System.out.println(i + " -> " + adj.get(i));
		}
	}

	public static void main(String[] args) {

		initialize();

		addEdge(0, 1);
		addEdge(1, 2);
		addEdge(0, 3);
		addEdge(1, 3);

		display();

		System.out.println(hasEdge(0, 1));

		removeEdge(0, 1);

		System.out.println("After removal:");
		display();
	}
}
