

import java.util.*;

public class Cycle_Detection_in_undirected_Graphs {
    static class Graph {
        Map<Integer, List<Integer>> edge;
        Map<Integer, Boolean> Visited;

        Graph(int num) {
            edge = new HashMap<>();
            Visited = new HashMap<>();
            for (int i = 0; i < num; i++) {
                edge.put(i, new Vector<>());
                Visited.put(i, false); // Initialize Visited map
            }
        }

        // Handle bidirectional edges
        public void connectVertices(int u, int v) {
            edge.get(u).add(v);
            edge.get(v).add(u);
        }

        Boolean isCyclic() {
            Visited.clear(); // Reset Visited map
            for (int i = 0; i < edge.size(); i++) {
                Visited.put(i, false);
            }
            return IsCyclicBFS(0);
        }

        boolean IsCyclicBFS(int src) {
            Map<Integer, Integer> parent = new HashMap<>();
            Queue<Integer> Q = new LinkedList<>();
            Visited.put(src, true);
            Q.add(src);
            parent.put(src, -1);

            while (!Q.isEmpty()) {
                int front = Q.poll();
                for (int neighbour : edge.get(front)) {
                    if (Visited.containsKey(neighbour) && Visited.get(neighbour) && neighbour != parent.get(front)) {
                        return true;
                    } else if (!Visited.containsKey(neighbour) || !Visited.get(neighbour)) {
                        Q.add(neighbour);
                        Visited.put(neighbour, true);
                        parent.put(neighbour, front);
                    }
                }
            }
            return false;
        }
    }

    public static void main(String[] args) {
        Graph G = new Graph(5);
        G.connectVertices(0, 1);
        G.connectVertices(1, 2);
        G.connectVertices(1, 3);
        G.connectVertices(3, 4);
        G.connectVertices(2, 4);
        System.out.println(G.isCyclic());
    }
}


