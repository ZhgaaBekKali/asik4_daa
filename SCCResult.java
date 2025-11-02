import java.util.*;

public class SCCResult {
    public List<List<Integer>> sccList;
    public Graph condensationGraph;
    public Metrics metrics;

    public SCCResult(List<List<Integer>> sccList, Graph condensationGraph, Metrics metrics) {
        this.sccList = sccList;
        this.condensationGraph = condensationGraph;
        this.metrics = metrics;
    }
}