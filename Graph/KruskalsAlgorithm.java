import java.util.*;

class Edge implements Comparable<Edge> {
    int src, dest, weight;

    // Constructor
    public Edge(int src, int dest, int weight) {
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }

    // Comparator function for sorting edges by weight
    public int compareTo(Edge compareEdge) {
        return this.weight - compareEdge.weight;
    }
}

class Subset {
    int parent, rank;
}

public class KruskalsAlgorithm {
    int V, E; // Number of vertices and edges
    Edge[] edges; // Array to store all edges

    // Constructor
    public kruskal_algorithim(int v, int e) {
        V = v;
        E = e;
        edges = new Edge[e];
    }

    // Function to find the parent of a node (with path compression)
    int find(Subset[] subsets, int i) {
        if (subsets[i].parent != i)
            subsets[i].parent = find(subsets, subsets[i].parent);
        return subsets[i].parent;
    }

    // Union of two subsets by rank
    void union(Subset[] subsets, int x, int y) {
        int xroot = find(subsets, x);
        int yroot = find(subsets, y);

        if (subsets[xroot].rank < subsets[yroot].rank) {
            subsets[xroot].parent = yroot;
        } else if (subsets[xroot].rank > subsets[yroot].rank) {
            subsets[yroot].parent = xroot;
        } else {
            subsets[yroot].parent = xroot;
            subsets[xroot].rank++;
        }
    }

    // Kruskal's Algorithm to find MST
    void kruskalMST() {
        Edge[] result = new Edge[V - 1]; // Result array to store the MST
        int e = 0; // Index for result array
        int i = 0; // Index for sorted edges

        // Step 1: Sort edges by weight
        Arrays.sort(edges);

        // Allocate memory for creating subsets
        Subset[] subsets = new Subset[V];
        for (int v = 0; v < V; v++) {
            subsets[v] = new Subset();
            subsets[v].parent = v;
            subsets[v].rank = 0;
        }

        // Number of edges in MST is V-1
        while (e < V - 1) {
            // Step 2: Pick the smallest edge
            Edge nextEdge = edges[i++];
            int x = find(subsets, nextEdge.src);
            int y = find(subsets, nextEdge.dest);

            // If including this edge doesn't cause a cycle
            if (x != y) {
                result[e++] = nextEdge;
                union(subsets, x, y);
            }
        }

        // Print the result
        System.out.println("Edges in the MST:");
        for (i = 0; i < e; i++) {
            System.out.println(result[i].src + " -- " + result[i].dest + " == " + result[i].weight);
        }
    }

    public static void main(String[] args) {
        int V = 4; // Number of vertices
        int E = 5; // Number of edges
        kruskal_algorithim graph = new kruskal_algorithim(V, E);

        // Add edges
        graph.edges[0] = new Edge(0, 1, 10);
        graph.edges[1] = new Edge(0, 2, 6);
        graph.edges[2] = new Edge(0, 3, 5);
        graph.edges[3] = new Edge(1, 3, 15);
        graph.edges[4] = new Edge(2, 3, 4);

        // Run Kruskal's algorithm
        graph.kruskalMST();
    }
}

