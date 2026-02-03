import java.util.*;

public class Bridges_in_graph {
    private int V; // Number of vertices
    private List<List<Integer>> adj; // Adjacency list
    private int time; // Time variable for DFS traversal

    // Constructor
    public Bridges_in_graph(int v) {
        V = v;
        adj = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
        time = 0;
    }

    // Add edge to the graph
    public void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    // Recursive DFS to find bridges
    private void bridgeUtil(int u, boolean[] visited, int[] disc, int[] low, int[] parent) {
        // Mark the current node as visited
        visited[u] = true;

        // Initialize discovery time and low value
        disc[u] = low[u] = ++time;

        // Go through all vertices adjacent to this
        for (int v : adj.get(u)) {
            // If v is not visited, make it a child of u in DFS tree
            if (!visited[v]) {
                parent[v] = u;

                // Recur for the adjacent vertex
                bridgeUtil(v, visited, disc, low, parent);

                // Check if the subtree rooted at v has a connection back to an ancestor of u
                low[u] = Math.min(low[u], low[v]);

                // If the lowest vertex reachable from subtree under v is below u in DFS tree, then u-v is a bridge
                if (low[v] > disc[u]) {
                    System.out.println(u + " -- " + v + " is a bridge");
                }
            }
            // Update low value of u for parent function calls
            else if (v != parent[u]) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }
    }

    // Function to find and print all bridges
    public void findBridges() {
        boolean[] visited = new boolean[V];
        int[] disc = new int[V]; // Discovery times of visited vertices
        int[] low = new int[V]; // Earliest visited vertex reachable
        int[] parent = new int[V]; // Parent vertices in DFS tree

        Arrays.fill(parent, -1); // Initialize parent array

        // Call the recursive helper function to find bridges in DFS tree
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                bridgeUtil(i, visited, disc, low, parent);
            }
        }
    }

    public static void main(String[] args) {
        // Create a graph
        Bridges_in_graph graph = new Bridges_in_graph(5);

        // Add edges
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(3, 4);

        System.out.println("Bridges in the graph:");
        graph.findBridges();
    }
}