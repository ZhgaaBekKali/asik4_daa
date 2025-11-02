public class ShortestPathResult {
    public int[] distances;
    public int[] predecessors;
    public Metrics metrics;

    public ShortestPathResult(int[] distances, int[] predecessors, Metrics metrics) {
        this.distances = distances;
        this.predecessors = predecessors;
        this.metrics = metrics;
    }
}