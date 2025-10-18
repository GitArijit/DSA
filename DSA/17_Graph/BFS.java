import java.util.Iterator;
import java.util.LinkedList;

public class BFS {

    private int v;
    private LinkedList<Integer> adj[];

    public BFS(int v) {
        this.v = v;
        adj = new LinkedList[v];

        for(int i=0; i<v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    public void addEdge(int v, int u) {
        adj[v].add(u);    //join them together
    }

    public void bfsTraversal(int s) {
        boolean[] visited = new boolean[v];  //it will take the total vertices whatever you have

        LinkedList<Integer> queue = new LinkedList<>();

        visited[s] = true;

        queue.add(s);

        while(queue.size() != 0) {
            s = queue.poll();
            System.out.print(s + " ");

            Iterator<Integer> itr = adj[s].listIterator();

            while(itr.hasNext()) {
                int n = itr.next();

                if(!visited[n]) {
                    visited[n] = true;
                    queue.add(n);
                }
            }
        }
    }

    public static void main(String[] args) {
        BFS g = new BFS(4);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 2);
        g.addEdge(2, 0);
        g.addEdge(2, 3);
        g.addEdge(3, 3);

        System.out.println("BFS from vertex 0: ");
        g.bfsTraversal(0);

        System.out.println();

        System.out.println("BFS from vertex 2: ");
        g.bfsTraversal(2);
    }
}