import java.util.Iterator;
import java.util.LinkedList;
import java.util.Stack;

public class TopologicalSort {

    private int v;  //taking total no. of vertices here
    private LinkedList<Integer> adj[];

    public TopologicalSort(int v) {
        this.v = v;  //initialize the total no. of vertices
        adj = new LinkedList[v];  //initialize the adjacency list

        for(int i=0; i<v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    //using this addEdge method because we are going to be providing two vertices
    public void addEdge(int v, int u) {
        adj[v].add(u);    //join them together   //so this one is going to betaking care of that creation of the edge between the two vertices
    }

    public void topoSort(int v, boolean[] visited, Stack<Integer> Stack) {
        visited[v] = true;
        Integer i; //using this int variable so that later on when are running the Iterator this integer variable we are going to be storing the value

        Iterator<Integer> itr = adj[v].iterator(); //using iterator whatever the adjacency list you have that one you have to take and on that you have to go ahead and run your iterator

        while(itr.hasNext()) {
            i = itr.next(); //this one is going to be giving you the next element from the node

            if(!visited[i]) {
                topoSort(i, visited, Stack);
            }
        }
        Stack.push(v);
    }

    public void sorting() {
        Stack<Integer> stack = new Stack<>();

        boolean[] visited = new boolean[v];

        for(int i=0; i<v; i++) {
            visited[i] = false;
        }

        for(int i=0; i<v; i++) {
            if(!visited[i]) {
                topoSort(i, visited, stack);
            }
        }

        while(!stack.empty()) {
            System.out.print(stack.pop() + " ");
        }
    }

    public static void main(String[] args) {
        TopologicalSort graph = new TopologicalSort(6);

        graph.addEdge(5, 2); //connect 5 to 2
        graph.addEdge(5, 0); //connect 5 to 0
        graph.addEdge(4, 0); //connect 4 to 0
        graph.addEdge(4, 1); //connect 4 to 1
        graph.addEdge(3, 1); //connect 3 to 1

        System.out.println("Topological sort is : ");
        graph.sorting();
    }
}
