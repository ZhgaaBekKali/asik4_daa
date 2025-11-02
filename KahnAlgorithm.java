import java.util.*;

public class KahnAlgorithm {
    private Metrics metrics;

    public KahnAlgorithm() {
        this.metrics = new Metrics();
    }

    public TopoResult topologicalSort(Graph dag) {
        metrics.startTimer();
        metrics.reset();

        int n = dag.getN();
        int[] inDegree = new int[n];

        for (int u = 0; u < n; u++) {
            for (Edge edge : dag.getEdges(u)) {
                inDegree[edge.v]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
                metrics.incrementQueueOperations();
            }
        }

        List<Integer> topoOrder = new ArrayList<>();
        while (!queue.isEmpty()) {
            int u = queue.poll();
            metrics.incrementQueueOperations();
            topoOrder.add(u);

            for (Edge edge : dag.getEdges(u)) {
                int v = edge.v;
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    queue.add(v);
                    metrics.incrementQueueOperations();
                }
            }
        }

        if (topoOrder.size() != n) {
            throw new IllegalArgumentException("Graph has cycles, cannot perform topological sort");
        }

        return new TopoResult(topoOrder, metrics);
    }
}