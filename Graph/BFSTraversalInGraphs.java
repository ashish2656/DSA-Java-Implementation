

import java.util.*;


class BFSTraversalInGraphs{
    class graph{
        private final Map<Integer, List<Integer>> adjacencyList;
        private boolean[] visited;

        public graph(int numVertices) {
            adjacencyList = new HashMap<>();
            visited = new boolean[numVertices];
            for (int i = 0; i < numVertices; i++) {
                adjacencyList.put(i, new ArrayList<>());
            }
        }

        public void addEdge(int source, int destination) {
            adjacencyList.get(source).add(destination);
        }

        public void bfsTraversal(int startVertex) {
            Queue<Integer> queue = new LinkedList<>();
            Arrays.fill(visited, false); // Move this here
            queue.offer(startVertex);
            visited[startVertex] = true;

            while (!queue.isEmpty()) {
                int currentVertex = queue.poll();
                System.out.print(currentVertex + " ");

                for (int neighbor : adjacencyList.get(currentVertex)) {
                    if (!visited[neighbor]) {
                        queue.offer(neighbor);
                        visited[neighbor] = true;
                    }
                }
            }
        }
    }


    public  void main(String[] args) {
        graph g = new graph(6);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);
        g.addEdge(3, 5);

        System.out.println("BFS Traversal:");
        g.bfsTraversal(0);
    }
}
