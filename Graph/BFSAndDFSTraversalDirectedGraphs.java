import java.util.*;

public class BFSAndDFSTraversalDirectedGraphs {
    // DFS-based cycle detection
    public static boolean isCyclicDFS(int node, boolean[] visited, boolean[] recStack, List<List<Integer>> adj) {
        visited[node] = true;
        recStack[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor] && isCyclicDFS(neighbor, visited, recStack, adj)) {
                return true;
            } else if (recStack[neighbor]) {
                return true; // Back edge found
            }
        }


        recStack[node] = false; // Remove the node from the recursion stack
        return false;
    }

    public static boolean hasCycleDFS(List<List<Integer>> adj, int n) {
        boolean[] visited = new boolean[n];
        boolean[] recStack = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                if (isCyclicDFS(i, visited, recStack, adj)) {
                    return true;
                }
            }
        }
        return false;
    }
 
    // BFS-based cycle detection (Kahn's Algorithm)
    public static boolean hasCycleBFS(List<List<Integer>> adj, int n) {
        int[] inDegree = new int[n];
        for (int i = 0; i < n; i++) {
            for (int neighbor : adj.get(i)) {
                inDegree[neighbor]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
            }
        }

        int count = 0; // Count of processed nodes
        while (!queue.isEmpty()) {
            int node = queue.poll();
            count++;

            for (int neighbor : adj.get(node)) {
                inDegree[neighbor]--;
                if (inDegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        return count != n; // If count != n, graph has a cycle
    }

    public static void main(String[] args) {
        int n = 6; // Number of nodes
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        // Adding directed edges
        adj.get(0).add(1);
        adj.get(1).add(2);
        adj.get(2).add(3);
        adj.get(3).add(4);
        adj.get(4).add(5);
        // Adding a back edge to create a cycle

        System.out.println("Cycle Detected (DFS): " + hasCycleDFS(adj, n));
        System.out.println("Cycle Detected (BFS): " + hasCycleBFS(adj, n));
    }
}
