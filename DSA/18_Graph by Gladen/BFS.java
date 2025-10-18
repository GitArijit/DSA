//Breadth first traversal or Breadth first search

import java.util.*;

public class BFS {

    public ArrayList<Integer> bfsOfGraph(int v, ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> ans = new ArrayList<>();
        boolean[] vis = new boolean[v];
        Queue<Integer> q = new LinkedList<>();

        q.add(0); // start BFS from vertex 0
        while(!q.isEmpty()) {
            int x = q.remove();

            if(!vis[x]) { // check if the node is already visited
                ans.add(x); // add the current node to the answer list
                vis[x] = true; // mark the node as visited

                // Add all unvisited connections of x to the queue
                for(int i = 0; i < adj.get(x).size(); i++) {
                    int nextNode = adj.get(x).get(i);
                    if(!vis[nextNode]) {
                        q.add(nextNode);
                    }
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        BFS bfs = new BFS();
        int v = 5; // number of vertices
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // initialize adjacency list
        for(int i=0; i<v; i++) {
            adj.add(new ArrayList<>());
        }

        // add edges to the graph
        adj.get(0).add(1);
        adj.get(0).add(2);
        adj.get(1).add(3);
        adj.get(2).add(4);

        ArrayList<Integer> result = bfs.bfsOfGraph(v, adj);
        System.out.println("BFS Traversal: " + result);
    }
}
