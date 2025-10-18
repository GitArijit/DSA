import java.util.LinkedList;

import java.util.Iterator;

public class CycleDetection {

    private int v;
    private LinkedList<Integer> adj[];

    public CycleDetection(int v) {
        this.v = v;
        adj = new LinkedList[v];

        for(int i=0; i<v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    public void addEdge(int v, int u) {
        adj[v].add(u);    //join them together
        adj[u].add(v);
    }

    public boolean isCyclicUtil(int v, boolean[] visited, int parent) {
        visited[v] = true;
        Integer i;

        Iterator<Integer> itr = adj[v].iterator(); //whatever the adjacency matrix convert it into iterator

        while(itr.hasNext()) {
            i = itr.next();

            if(!visited[i]) {
                if(isCyclicUtil(i, visited, v)) {
                    return true;
                }
            }
            else if(i != parent) {
                return true;
            }
        }

        return false;
    }

    public boolean isCyclic(int v) {
        boolean[] visited = new boolean[v];

        for(int i=0; i<v; i++) {
            visited[i] = false;
        }

        for(int i=0; i<v; i++) {
            if(!visited[i]) {
                if(isCyclicUtil(i, visited, -1)) {    //-1 is the parent
                    return true; //if it is cyclic
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int v = 5;
        CycleDetection obj = new CycleDetection(v);

        obj.addEdge(1, 0);
        obj.addEdge(0, 2);
        obj.addEdge(2, 1);
        obj.addEdge(0, 3);
        obj.addEdge(3, 4);

        if(obj.isCyclic(v)) {
            System.out.println("Graph contains cycle");
        }
        else {
            System.out.println("Graph doesn't contain cycle");
        }
    }
}
