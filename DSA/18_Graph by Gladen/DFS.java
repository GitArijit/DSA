//Depth first traversal or Depth first search

import java.util.ArrayList;

class DFS {

    ArrayList<Integer> ans = new ArrayList<>();

    public void dfs(int src, boolean vis[], ArrayList<ArrayList<Integer>> adj) {
        vis[src] = true;
        ans.add(src);

        //dfs on connections of src
        //connections list of src -> adj.get(src)
        for(int i=0; i < adj.get(src).size(); i++) {
            int x = adj.get(src).get(i);  //connection element

            if(vis[x] == false) {
                dfs(x, vis, adj);  //dfs only if not visited before
            }
        }
    }

    public ArrayList<Integer> dfsOfGraph(int v, ArrayList<ArrayList<Integer>> adj) {
        boolean vis[] = new boolean[v];
        dfs(0, vis, adj);
        return ans;
    }

    public static void main(String[] args) {
        int V = 5; // number of vertices
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // Initializing the adjacency list
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Adding edges to the graph
        adj.get(0).add(1);
        adj.get(0).add(2);
        adj.get(1).add(0);
        adj.get(1).add(3);
        adj.get(2).add(0);
        adj.get(2).add(4);
        adj.get(3).add(1);
        adj.get(4).add(2);

        DFS dfs = new DFS();
        ArrayList<Integer> result = dfs.dfsOfGraph(V, adj);

        // Printing the DFS traversal of the graph
        System.out.println("DFS traversal of the graph: " + result);
    }
}