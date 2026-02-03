import java.util.*;

public class Shortest_Path_in_Graphs {

    public void shortestPath(int start, int end, Graph<Integer> graph, int vertices) {
        boolean[] visited = new boolean[vertices];
        int[] distance = new int[vertices];
        int[] parent = new int[vertices];
        Arrays.fill(parent, -1); // Initialize parent array to -1

        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.add(start);

        // Perform BFS
        while (!queue.isEmpty()) {
            int current = queue.poll();

            // Traverse all adjacent vertices
            for (int neighbor : graph.getAdjacencyList().getOrDefault(current, new ArrayList<>())) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    distance[neighbor] = distance[current] + 1;
                    parent[neighbor] = current;
                    queue.add(neighbor);

                    // Stop BFS if we reach the target
                    if (neighbor == end) {
                        break;
                    }
                }
            }
        }

        // Print the shortest path
        printPath(start, end, parent);
        System.out.println("Shortest distance: " + distance[end]);
    }

    // Method to reconstruct and print the shortest path
    private void printPath(int start, int end, int[] parent) {
        List<Integer> path = new ArrayList<>();
        for (int at = end; at != -1; at = parent[at]) {
            path.add(at);
        }
        Collections.reverse(path);

        if (path.get(0) == start) {
            System.out.println("Shortest path: " + path);
        } else {
            System.out.println("No path exists from " + start + " to " + end);
        }
    }





    public static void main(String[] args)
    {
        Graph<Integer> G = new Graph<>();
        G.addEdge(0, 1, false);
        G.addEdge(0, 5, false);
        G.addEdge(1, 3, false);
        G.addEdge(1, 6, false);
        G.addEdge(3, 4, false);
        G.addEdge(3, 7, false);
        G.addEdge(4, 8, false);
        G.addEdge(5, 6, false);
        G.addEdge(6, 7, false);
        G.addEdge(7, 8, false);
        int vertices = 9;


        Shortest_Path_in_Graphs solver = new Shortest_Path_in_Graphs();

        int start = 0, end = 7; // Find shortest path from 0 to 4
        System.out.println("Finding shortest path from " + start + " to " + end + ":");
        solver.shortestPath(start, end, G, vertices);
    }
  }
