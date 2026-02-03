import java.util.*;
import java.util.Stack;

// Class representing a directed graph
class Graphss {
    private int vertices; // Number of vertices
    private LinkedList<Integer>[] adjacencyList; // Adjacency list

    // Constructor
    public Graphss(int vertices) {
        this.vertices = vertices;
        adjacencyList = new LinkedList[vertices];
        for (int i = 0; i < vertices; i++) {
            adjacencyList[i] = new LinkedList<>();
        }
    }

    // Add an edge to the graph
    public void addEdge(int source, int destination) {
        adjacencyList[source].add(destination);
    }

    // Topological Sort using DFS
    public void topologicalSortDFS() {
        boolean[] visited = new boolean[vertices];
        Stack<Integer> stack = new Stack<>();

        // Perform DFS for each unvisited node
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                dfsHelper(i, visited, stack);
            }
        }

        // Print the stack (sorted order)
        System.out.println("Topological Sort (DFS):");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
        System.out.println();
    }

    // Helper function for DFS-based topological sort
    private void dfsHelper(int vertex, boolean[] visited, Stack<Integer> stack) {
        visited[vertex] = true;

        // Visit all adjacent nodes
        for (int neighbor : adjacencyList[vertex]) {
            if (!visited[neighbor]) {
                dfsHelper(neighbor, visited, stack);
            }
        }

        // Push the current node onto the stack after visiting neighbors
        stack.push(vertex);
    }

    // Topological Sort using BFS (Kahn's Algorithm)
    public void topologicalSortBFS() {
        int[] inDegree = new int[vertices];
        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        // Calculate in-degree for all nodes
        for (int i = 0; i < vertices; i++) {
            for (int neighbor : adjacencyList[i]) {
                inDegree[neighbor]++;
            }
        }

        // Enqueue nodes with in-degree 0
        for (int i = 0; i < vertices; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
            }
        }

        // Perform BFS
        while (!queue.isEmpty()) {
            int current = queue.poll();
            result.add(current);

            // Decrease in-degree of neighbors and enqueue if in-degree becomes 0
            for (int neighbor : adjacencyList[current]) {
                inDegree[neighbor]--;
                if (inDegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        // Check for a cycle
        if (result.size() != vertices) {
            System.out.println("The graph has a cycle. Topological sort is not possible.");
        } else {
            System.out.println("Topological Sort (BFS):");
            for (int node : result) {
                System.out.print(node + " ");
            }
            System.out.println();
        }
    }
}

public class Topological_Sort {
    public static void main(String[] args) {
        // Create a graph
        Graphss graphss = new Graphss(6);

        // Add edges
        graphss.addEdge(5, 2);
        graphss.addEdge(5, 0);
        graphss.addEdge(4, 0);
        graphss.addEdge(4, 1);
        graphss.addEdge(2, 3);
        graphss.addEdge(3, 1);

        // Perform both topological sorts
        graphss.topologicalSortDFS(); // Using DFS
        graphss.topologicalSortBFS(); // Using BFS
    }
}