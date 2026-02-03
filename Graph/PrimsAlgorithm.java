import java.util.*;

public class PrimsAlgorithm {
    static class Edge {
        int target, weight;

        Edge(int target, int weight) {
            this.target = target;
            this.weight = weight;
        }
    }

    public static void prims(int n, List<List<Edge>> graph) {
        boolean[] visited = new boolean[n]; // Track visited nodes
        int[] minWeight = new int[n]; // Store minimum weights to connect each node
        int[] parent = new int[n]; // Store parent nodes to reconstruct the MST
        Arrays.fill(minWeight, Integer.MAX_VALUE); // Initialize weights to infinity
        minWeight[0] = 0; // Start from node 0
        parent[0] = -1; // Root node has no parent

        // Use a set to represent the unvisited nodes
        Set<Integer> unvisited = new HashSet<>();
        for (int i = 0; i < n; i++) {
            unvisited.add(i);
        }

        while (!unvisited.isEmpty()) {
            // Find the unvisited node with the smallest weight
            int currentNode = -1;
            int smallestWeight = Integer.MAX_VALUE;

            for (int node : unvisited) {
                if (minWeight[node] < smallestWeight) {
                    smallestWeight = minWeight[node];
                    currentNode = node;
                }
            }

            // Remove the current node from the unvisited set
            unvisited.remove(currentNode);
            visited[currentNode] = true;

            // Update weights and parent for neighbors
            for (Edge edge : graph.get(currentNode)) {
                int neighbor = edge.target;
                if (!visited[neighbor] && edge.weight < minWeight[neighbor]) {
                    minWeight[neighbor] = edge.weight;
                    parent[neighbor] = currentNode;
                }
            }
        }

        // Print the MST
        System.out.println("Minimum Spanning Tree (MST):");
        for (int i = 1; i < n; i++) {
            System.out.println("Edge: " + parent[i] + " - " + i + " | Weight: " + minWeight[i]);
        }
    }

    public static void main(String[] args) {
        int n = 5; // Number of nodes
        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        // Add edges (undirected graph)
        graph.get(0).add(new Edge(1, 2));
        graph.get(0).add(new Edge(3, 6));
        graph.get(1).add(new Edge(0, 2));
        graph.get(1).add(new Edge(2, 3));
        graph.get(1).add(new Edge(3, 8));
        graph.get(1).add(new Edge(4, 5));
        graph.get(2).add(new Edge(1, 3));
        graph.get(2).add(new Edge(4, 7));
        graph.get(3).add(new Edge(0, 6));
        graph.get(3).add(new Edge(1, 8));
        graph.get(4).add(new Edge(1, 5));
        graph.get(4).add(new Edge(2, 7));

        prims(n, graph);
    }
}