import java.util.*;

public class Graph {
    private int n;
    private List<List<Edge>> adj;
    private List<List<Edge>> reverseAdj;
    private boolean directed;

    public Graph(int n, boolean directed) {
        this.n = n;
        this.directed = directed;
        this.adj = new ArrayList<>();
        this.reverseAdj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
            reverseAdj.add(new ArrayList<>());
        }
    }

    public void addEdge(int u, int v, int w) {
        Edge edge = new Edge(u, v, w);
        adj.get(u).add(edge);
        reverseAdj.get(v).add(new Edge(v, u, w));

        if (!directed) {
            adj.get(v).add(new Edge(v, u, w));
            reverseAdj.get(u).add(new Edge(u, v, w));
        }
    }

    public List<Edge> getEdges(int u) {
        return adj.get(u);
    }

    public List<Edge> getReverseEdges(int u) {
        return reverseAdj.get(u);
    }

    public int getN() { return n; }
    public List<List<Edge>> getAdj() { return adj; }
    public List<List<Edge>> getReverseAdj() { return reverseAdj; }
}

class Edge {
    public int u, v, w;

    public Edge(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.w = w;
    }

    @Override
    public String toString() {
        return u + "->" + v + "(" + w + ")";
    }
}