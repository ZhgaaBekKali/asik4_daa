public class CriticalPathResult {
    public int[] longestDistances;
    public int[] predecessors;
    public Metrics metrics;

    public CriticalPathResult(int[] longestDistances, int[] predecessors, Metrics metrics) {
        this.longestDistances = longestDistances;
        this.predecessors = predecessors;
        this.metrics = metrics;
    }
}