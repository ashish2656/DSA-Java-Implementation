import java.util.*;

public class DijkstrasAlgorithm {
    static class Edge {
        int target, weight;

        Edge(int target, int weight) {
            this.target = target;
            this.weight = weight;
        }
    }

    public static void dijkstra(int source, List<List<Edge>> graph) {
        int n = graph.size(); // Number of nodes
        int[] distances = new int[n];
        Arrays.fill(distances, Integer.MAX_VALUE); // Initialize distances to infinity
        distances[source] = 0;

        Set<Integer> unvisited = new HashSet<>();
        for (int i = 0; i < n; i++) {
            unvisited.add(i); // Add all nodes to the unvisited set
        }

        while (!unvisited.isEmpty()) {
            // Find the node with the smallest distance
            int currentNode = -1;
            int smallestDistance = Integer.MAX_VALUE;

            for (int node : unvisited) {
                if (distances[node] < smallestDistance) {
                    smallestDistance = distances[node];
                    currentNode = node;
                }
            }

            // If no reachable node is found, break
            if (currentNode == -1) {
                break;
            }

            // Remove the current node from the unvisited set
            unvisited.remove(currentNode);

            // Update distances to neighbors
            for (Edge edge : graph.get(currentNode)) {
                int neighbor = edge.target;
                if (unvisited.contains(neighbor)) {
                    int newDist = distances[currentNode] + edge.weight;
                    if (newDist < distances[neighbor]) {
                        distances[neighbor] = newDist;
                    }
                }
            }
        }

        // Print the shortest distances
        System.out.println("Shortest distances from source " + source + ":");
        for (int i = 0; i < n; i++) {
            System.out.println("To node " + i + " : " + (distances[i] == Integer.MAX_VALUE ? "Infinity" : distances[i]));
        }
    }

    public static void main(String[] args) {
        // Example usage
        int n = 5; // Number of nodes
        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        // Add edges (node, weight)
        graph.get(0).add(new Edge(1, 10));
        graph.get(0).add(new Edge(4, 3));
        graph.get(1).add(new Edge(2, 2));
        graph.get(2).add(new Edge(3, 9));
        graph.get(4).add(new Edge(1, 1));
        graph.get(4).add(new Edge(2, 8));

        dijkstra(0, graph);
    }
}