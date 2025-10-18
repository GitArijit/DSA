import java.util.*;

public class Dijkstra {

    static int[] dijkstra(int v, ArrayList<ArrayList<ArrayList<Integer>>> adj, int s) {
        boolean[] vis = new boolean[v];
        int ans[] = new int[v];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[1]-b[1]);
        Arrays.fill(ans, Integer.MAX_VALUE);
        ans[s] = 0;

        pq.add(new int[]{s, 0});

        while(!pq.isEmpty()) {
            int[] x = pq.remove();

            //x[0] -> vertex  //x[1] -> distance
            int vertex = x[0];
            if(vis[vertex] == true) {
                continue;
            }

            vis[vertex] = true;

            for(ArrayList<Integer> i : adj.get(vertex)) {
                int vi = i.get(0);
                int wt = i.get(1);

                if(ans[vertex] + wt < ans[vi]) {
                    ans[vi] = ans[vertex] + wt;
                }
                pq.add(new int[] {vi, ans[vi]});  //vertex, distance
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        // Example usage:
        int v = 5;
        ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(new ArrayList<>(Arrays.asList(1, 2)));
        adj.get(0).add(new ArrayList<>(Arrays.asList(2, 4)));
        adj.get(1).add(new ArrayList<>(Arrays.asList(2, 1)));
        adj.get(1).add(new ArrayList<>(Arrays.asList(3, 7)));
        adj.get(2).add(new ArrayList<>(Arrays.asList(3, 3)));
        adj.get(3).add(new ArrayList<>(Arrays.asList(4, 2)));
        adj.get(4).add(new ArrayList<>(Arrays.asList(3, 5)));

        int s = 0;
        int[] result = dijkstra(v, adj, s);
        System.out.println("Vertex \t\t Distance from Source");
        for (int i = 0; i < v; i++) {
            System.out.println(i + "\t\t" + result[i]);
        }
    }
}