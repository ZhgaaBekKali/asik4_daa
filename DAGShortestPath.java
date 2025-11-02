import java.util.*;

public class DAGShortestPath {
    private Metrics metrics;

    public DAGShortestPath() {
        this.metrics = new Metrics();
    }

    public ShortestPathResult shortestPath(Graph dag, int source) {
        metrics.startTimer();
        metrics.reset();

        KahnAlgorithm topo = new KahnAlgorithm();
        TopoResult topoResult = topo.topologicalSort(dag);
        List<Integer> topoOrder = topoResult.topoOrder;

        int n = dag.getN();
        int[] dist = new int[n];
        int[] prev = new int[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);
        dist[source] = 0;

        for (int u : topoOrder) {
            if (dist[u] != Integer.MAX_VALUE) {
                for (Edge edge : dag.getEdges(u)) {
                    metrics.incrementEdgeRelaxations();
                    int v = edge.v;
                    int newDist = dist[u] + edge.w;

                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        prev[v] = u;
                    }
                }
            }
        }

        return new ShortestPathResult(dist, prev, metrics);
    }

    public CriticalPathResult longestPath(Graph dag, int source) {
        Graph invertedGraph = invertWeights(dag);
        ShortestPathResult result = shortestPath(invertedGraph, source);

        int[] longestDist = new int[result.distances.length];
        for (int i = 0; i < result.distances.length; i++) {
            longestDist[i] = -result.distances[i];
        }

        return new CriticalPathResult(longestDist, result.predecessors, metrics);
    }

    private Graph invertWeights(Graph original) {
        Graph inverted = new Graph(original.getN(), true);

        for (int u = 0; u < original.getN(); u++) {
            for (Edge edge : original.getEdges(u)) {
                inverted.addEdge(edge.u, edge.v, -edge.w);
            }
        }

        return inverted;
    }
}