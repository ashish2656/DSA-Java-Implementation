
import java.util.*;



    class VertexGraph {


        private final Map<Integer, List<Integer>> edgeMap;
        private boolean[] isVisited;

        public VertexGraph(int numVertices) {
            edgeMap = new HashMap<>();
            isVisited = new boolean[numVertices];
            for (int i = 0; i < numVertices; i++) {
                edgeMap.put(i, new ArrayList<>());
            }
        }

        public void connectVertices(int sourceVertex, int destinationVertex) {
            edgeMap.get(sourceVertex).add(destinationVertex);
        }

        public void traverseDepthFirst(int startVertex) {
            Arrays.fill(isVisited, false);
            depthFirstHelper(startVertex, isVisited);
        }

        private void depthFirstHelper(int currentVertex, boolean[] isVisited) {
            isVisited[currentVertex] = true;
            System.out.print(currentVertex + " ");

            for (int neighboringVertex : edgeMap.get(currentVertex)) {
                if (!isVisited[neighboringVertex]) {
                    depthFirstHelper(neighboringVertex, isVisited);
                }
            }
        }
    }
        public class DFS_Traversal__in_Graphs {
        public static  void main(String[] args) {
            VertexGraph graph = new VertexGraph(6);
            graph.connectVertices(0, 1);
            graph.connectVertices(0, 2);
            graph.connectVertices(1, 3);
            graph.connectVertices(2, 4);
            graph.connectVertices(3, 5);

            System.out.println("DFS Traversal:");
            graph.traverseDepthFirst(0);
        }
    }



