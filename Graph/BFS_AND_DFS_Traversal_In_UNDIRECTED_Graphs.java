import java.util.*;

public class BFS_AND_DFS_Traversal_In_UNDIRECTED_Graphs {
    public static boolean isCyclicDFS(int node, int parent, boolean[] visited, List<List<Integer>> adj) {
        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                if (isCyclicDFS(neighbor, node, visited, adj)) {
                    return true;
                }
            } else if (neighbor != parent) {
                return true; // Cycle detected
            }
        }
        return false;
    }

    public static boolean hasCycleDFS(List<List<Integer>> adj, int n) {
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                if (isCyclicDFS(i, -1, visited, adj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isCyclicBFS(int src, boolean[] visited, List<List<Integer>> adj) {
        Queue<Pair> queue = new LinkedList<>();
        queue.add(new Pair(src, -1));
        visited[src] = true;

        while (!queue.isEmpty()) {
            Pair current = queue.poll();
            int node = current.node;
            int parent = current.parent;

            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(new Pair(neighbor, node));
                } else if (neighbor != parent) {
                    return true; // Cycle detected
                }
            }
        }
        return false;
    }

    public static boolean hasCycleBFS(List<List<Integer>> adj, int n) {
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                if (isCyclicBFS(i, visited, adj)) {
                    return true;
                }
            }
        }
        return false;
    }

    static class Pair {
        int node;
        int parent;

        Pair(int node, int parent) {
            this.node = node;
            this.parent = parent;
        }
    }

    public static void main(String[] args) {
        int n = 5; // Number of nodes
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        adj.get(0).add(1);
        adj.get(1).add(0);
        adj.get(1).add(2);
        adj.get(2).add(1);
        adj.get(2).add(3);
        adj.get(3).add(2);
        adj.get(3).add(4);
        adj.get(4).add(3);
        adj.get(4).add(1); // Adding a back edge to create a cycle

        System.out.println("Cycle Detected (DFS): " + hasCycleDFS(adj, n));
        System.out.println("Cycle Detected (BFS): " + hasCycleBFS(adj, n));
    }
}
