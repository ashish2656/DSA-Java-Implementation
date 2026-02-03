import java.util.*;


     class Graph<f> {
         Map<f, List<f>> adj = new HashMap<>();

         public void addEdge(f u, f v, boolean direction) {

             if (!adj.containsKey(u)) {
                 adj.put(u, new ArrayList<>());
             }
             adj.get(u).add(v);


             if (!direction) {
                 if (!adj.containsKey(v)) {
                     adj.put(v, new ArrayList<>());
                 }
                 adj.get(v).add(u);
             }
         }

         public void printGraph() {
             for (f node : adj.keySet()) {
                 System.out.println(node + " -> " + adj.get(node));
             }
         }
         public Map<f, List<f>> getAdjacencyList() {
             return adj;
         }
     }

        public class Graphs extends Graph {

            public static void main(String[] args) {

                Graph<Integer> G = new Graph<>();
                G.addEdge(0, 1, false);
                G.addEdge(0, 2, false);
                G.addEdge(1, 3, false);
                G.addEdge(2, 3, false);
                G.printGraph();
            }
        }
