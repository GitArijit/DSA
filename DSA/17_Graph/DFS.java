import java.util.Iterator;
import java.util.LinkedList;

class DFS {

    private int v;
    private LinkedList<Integer> adj[];

    public DFS(int v) {
        this.v = v;
        adj = new LinkedList[v];

        for (int i = 0; i < v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    public void addEdge(int v, int u) {
        adj[v].add(u);  //vertex u is adjacent to vertex v
    }

    //dfsUtil is a recursive function that performs the actual DFS traversal
    public void dfsUtil(int v, boolean visited[]) {
        visited[v] = true;
        System.out.print(v + " ");

        Iterator<Integer> itr = adj[v].listIterator();

        while (itr.hasNext()) {
            int n = itr.next();
            if (!visited[n]) {
                dfsUtil(n, visited);
            }
        }
    }

    public void dfsTraversal(int start) {
        boolean[] visited = new boolean[this.v];
        dfsUtil(start, visited);
    }

    public static void main(String[] args) {
        DFS g = new DFS(4); // 4 vertices

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 2);
        g.addEdge(2, 0);
        g.addEdge(2, 3);
        g.addEdge(3, 3);

        System.out.println("DFS from vertex 1: ");
        g.dfsTraversal(1);

        System.out.println();

        System.out.println("DFS from vertex 2: ");
        g.dfsTraversal(2);
    }
}
