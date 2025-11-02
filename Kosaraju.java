import java.util.*;

public class Kosaraju {
    private Metrics metrics;
    private boolean[] visited;
    private Stack<Integer> stack;
    private List<List<Integer>> sccList;

    public Kosaraju() {
        this.metrics = new Metrics();
    }

    public SCCResult findSCC(Graph graph) {
        metrics.startTimer();
        metrics.reset();

        int n = graph.getN();
        visited = new boolean[n];
        stack = new Stack<>();
        sccList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfsFirstPass(graph, i);
            }
        }

        Arrays.fill(visited, false);

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (!visited[node]) {
                List<Integer> component = new ArrayList<>();
                dfsSecondPass(graph, node, component);
                sccList.add(component);
            }
        }

        Graph condensationGraph = buildCondensationGraph(graph, sccList);

        return new SCCResult(sccList, condensationGraph, metrics);
    }

    private void dfsFirstPass(Graph graph, int node) {
        metrics.incrementDfsVisits();
        visited[node] = true;

        for (Edge edge : graph.getEdges(node)) {
            int neighbor = edge.v;
            if (!visited[neighbor]) {
                dfsFirstPass(graph, neighbor);
            }
        }

        stack.push(node);
    }

    private void dfsSecondPass(Graph graph, int node, List<Integer> component) {
        metrics.incrementDfsVisits();
        visited[node] = true;
        component.add(node);

        for (Edge edge : graph.getReverseEdges(node)) {
            int neighbor = edge.v;
            if (!visited[neighbor]) {
                dfsSecondPass(graph, neighbor, component);
            }
        }
    }

    private Graph buildCondensationGraph(Graph original, List<List<Integer>> sccList) {
        int componentCount = sccList.size();
        Graph condensation = new Graph(componentCount, true);

        Map<Integer, Integer> nodeToComponent = new HashMap<>();
        for (int i = 0; i < sccList.size(); i++) {
            for (int node : sccList.get(i)) {
                nodeToComponent.put(node, i);
            }
        }

        for (int u = 0; u < original.getN(); u++) {
            for (Edge edge : original.getEdges(u)) {
                int v = edge.v;
                int compU = nodeToComponent.get(u);
                int compV = nodeToComponent.get(v);

                if (compU != compV) {
                    condensation.addEdge(compU, compV, edge.w);
                }
            }
        }

        return condensation;
    }
}