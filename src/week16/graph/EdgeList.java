package week16.graph;

public class EdgeList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] edges = {
				{0,1},
				{1,2},
				{2,3},
				{3,4},
				{4,0},
				{0,3}
		};
		for(int i=0;i<edges.length;i++) {
			System.out.println(edges[i][0] + "-" + edges[i][1]);
		}

	}

}
