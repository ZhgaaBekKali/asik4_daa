import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("=== Graph Analysis Started ===");

            Graph graph = JsonReader.readGraph("data/tasks.json");

            System.out.println("\n=== Strongly Connected Components ===");
            Kosaraju kosaraju = new Kosaraju();
            SCCResult sccResult = kosaraju.findSCC(graph);
            printSCCResults(sccResult);

            System.out.println("\n=== Topological Sort ===");
            KahnAlgorithm kahn = new KahnAlgorithm();
            TopoResult topoResult = kahn.topologicalSort(sccResult.condensationGraph);
            printTopoResults(topoResult);

            System.out.println("\n=== Shortest Paths in DAG ===");
            DAGShortestPath sp = new DAGShortestPath();
            int source = 0;
            ShortestPathResult shortestResult = sp.shortestPath(sccResult.condensationGraph, source);
            printShortestPathResults(shortestResult, source);

            System.out.println("\n=== Critical Path (Longest Path) ===");
            CriticalPathResult longestResult = sp.longestPath(sccResult.condensationGraph, source);
            printCriticalPathResults(longestResult, source);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void printSCCResults(SCCResult result) {
        System.out.println("SCC Components:");
        for (int i = 0; i < result.sccList.size(); i++) {
            System.out.println("Component " + i + ": " + result.sccList.get(i));
        }
        System.out.println("SCC Count: " + result.sccList.size());
        System.out.println("DFS Visits: " + result.metrics.getDfsVisits());
        System.out.println("Time: " + result.metrics.getElapsedTime() + " ns");
    }

    private static void printTopoResults(TopoResult result) {
        System.out.println("Topological Order: " + result.topoOrder);
        System.out.println("Queue Operations: " + result.metrics.getQueueOperations());
        System.out.println("Time: " + result.metrics.getElapsedTime() + " ns");
    }

    private static void printShortestPathResults(ShortestPathResult result, int source) {
        System.out.println("Shortest distances from source " + source + ":");
        for (int i = 0; i < result.distances.length; i++) {
            System.out.println("Node " + i + ": " +
                    (result.distances[i] == Integer.MAX_VALUE ? "∞" : result.distances[i]));
        }
        System.out.println("Edge Relaxations: " + result.metrics.getEdgeRelaxations());
        System.out.println("Time: " + result.metrics.getElapsedTime() + " ns");
    }

    private static void printCriticalPathResults(CriticalPathResult result, int source) {
        System.out.println("Longest distances from source " + source + ":");
        for (int i = 0; i < result.longestDistances.length; i++) {
            System.out.println("Node " + i + ": " +
                    (result.longestDistances[i] == Integer.MIN_VALUE ? "-∞" : result.longestDistances[i]));
        }

        int maxDist = Integer.MIN_VALUE;
        int criticalNode = -1;
        for (int i = 0; i < result.longestDistances.length; i++) {
            if (result.longestDistances[i] > maxDist) {
                maxDist = result.longestDistances[i];
                criticalNode = i;
            }
        }

        System.out.println("Critical Path Length: " + maxDist);
        System.out.println("Time: " + result.metrics.getElapsedTime() + " ns");
    }
}