import java.util.*;

public class KosarajusAlgorithm {
    private int V; // Number of vertices
    private List<List<Integer>> adj; // Adjacency list

    // Constructor
    public kosarajus_algorithim(int v) {
        V = v;
        adj = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
    }

    // Add an edge to the graph
    public void addEdge(int u, int v) {
        adj.get(u).add(v);
    }

    // Step 1: Perform DFS and fill the stack with vertices in the order of completion time
    private void fillOrder(int v, boolean[] visited, Stack<Integer> stack) {
        visited[v] = true;

        // Visit all the vertices adjacent to this vertex
        for (int neighbor : adj.get(v)) {
            if (!visited[neighbor]) {
                fillOrder(neighbor, visited, stack);
            }
        }

        // Push the vertex to the stack after finishing the DFS call
        stack.push(v);
    }

    // Step 2: Reverse the graph
    private kosarajus_algorithim getTranspose() {
        kosarajus_algorithim reversedGraph = new kosarajus_algorithim(V);

        for (int v = 0; v < V; v++) {
            for (int neighbor : adj.get(v)) {
                reversedGraph.addEdge(neighbor, v);
            }
        }

        return reversedGraph;
    }

    // Step 3: Perform DFS on the reversed graph
    private void dfs(int v, boolean[] visited) {
        visited[v] = true;
        System.out.print(v + " ");

        for (int neighbor : adj.get(v)) {
            if (!visited[neighbor]) {
                dfs(neighbor, visited);
            }
        }
    }

    // Function to find and print SCCs
    public void findSCCs() {
        Stack<Integer> stack = new Stack<>();
        boolean[] visited = new boolean[V];

        // Step 1: Fill the stack with vertices based on their finish times
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                fillOrder(i, visited, stack);
            }
        }

        // Step 2: Reverse the graph
        kosarajus_algorithim reversedGraph = getTranspose();

        // Step 3: Perform DFS on the reversed graph
        Arrays.fill(visited, false); // Reset visited array

        System.out.println("Strongly Connected Components:");
        while (!stack.isEmpty()) {
            int v = stack.pop();

            // If the vertex is not visited, start a DFS
            if (!visited[v]) {
                reversedGraph.dfs(v, visited);
                System.out.println(); // Newline after each SCC
            }
        }
    }

    public static void main(String[] args) {
        kosarajus_algorithim graph = new kosarajus_algorithim(5);

        // Add edges to the graph
        graph.addEdge(0, 2);
        graph.addEdge(2, 0);
        graph.addEdge(1, 0);
        graph.addEdge(0, 3);
        graph.addEdge(3, 4);

        // Find and print SCCs
        graph.findSCCs();
    }
}