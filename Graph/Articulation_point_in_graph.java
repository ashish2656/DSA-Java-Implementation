import java.util.*;

public class Articulation_point_in_graph {
    private int V; // Number of vertices
    private List<List<Integer>> adj; // Adjacency list
    private int time; // Time variable for DFS traversal

    // Constructor
    public Articulation_point_in_graph(int v) {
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

    // Recursive DFS to find articulation points
    private void apUtil(int u, boolean[] visited, int[] disc, int[] low, int[] parent, boolean[] ap) {
        // Mark the current node as visited
        visited[u] = true;

        // Initialize discovery time and low value
        disc[u] = low[u] = ++time;

        // Count of children in DFS tree
        int children = 0;

        // Iterate through all adjacent vertices
        for (int v : adj.get(u)) {
            // If v is not visited, make it a child of u in DFS tree
            if (!visited[v]) {
                children++;
                parent[v] = u;

                // Recur for the adjacent vertex
                apUtil(v, visited, disc, low, parent, ap);

                // Check if the subtree rooted at v has a connection back to an ancestor of u
                low[u] = Math.min(low[u], low[v]);

                // u is an articulation point if:
                // 1. u is root and has two or more children.
                if (parent[u] == -1 && children > 1) {
                    ap[u] = true;
                }

                // 2. u is not root and low[v] >= disc[u].
                if (parent[u] != -1 && low[v] >= disc[u]) {
                    ap[u] = true;
                }
            }
            // Update low value of u for parent function calls
            else if (v != parent[u]) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }
    }

    // Function to find and print all articulation points
    public void findArticulationPoints() {
        boolean[] visited = new boolean[V];
        int[] disc = new int[V]; // Discovery times of visited vertices
        int[] low = new int[V]; // Earliest visited vertex reachable
        int[] parent = new int[V]; // Parent vertices in DFS tree
        boolean[] ap = new boolean[V]; // Store articulation points

        Arrays.fill(parent, -1); // Initialize parent array

        // Call the recursive helper function to find articulation points
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                apUtil(i, visited, disc, low, parent, ap);
            }
        }

        // Print articulation points
        System.out.println("Articulation points in the graph:");
        for (int i = 0; i < V; i++) {
            if (ap[i]) {
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {
        // Create a graph
        Articulation_point_in_graph graph = new Articulation_point_in_graph(5);

        // Add edges
        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(2, 0);
        graph.addEdge(1, 3);
        graph.addEdge(3, 4);

        // Find and print articulation points
        graph.findArticulationPoints();
    }
}