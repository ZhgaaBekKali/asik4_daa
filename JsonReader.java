import java.io.*;
import java.nio.file.*;
import java.util.*;

public class JsonReader {
    public static Graph readGraph(String filename) throws IOException {
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("JSON file not found, using test data");
            return createTestGraph();
        }

        String content = new String(Files.readAllBytes(Paths.get(filename)));

        return parseJsonManually(content);
    }

    private static Graph parseJsonManually(String json) {
        int nIndex = json.indexOf("\"n\":");
        int n = Integer.parseInt(json.substring(nIndex + 4, json.indexOf(",", nIndex)).trim());

        int directedIndex = json.indexOf("\"directed\":");
        boolean directed = Boolean.parseBoolean(
                json.substring(directedIndex + 11, json.indexOf(",", directedIndex)).trim());

        Graph graph = new Graph(n, directed);

        int edgesStart = json.indexOf("\"edges\":") + 8;
        int edgesEnd = json.indexOf("]", edgesStart) + 1;
        String edgesArray = json.substring(edgesStart, edgesEnd);

        int pos = 0;
        while ((pos = edgesArray.indexOf("{", pos)) != -1) {
            int edgeEnd = edgesArray.indexOf("}", pos);
            String edgeStr = edgesArray.substring(pos, edgeEnd + 1);

            int u = extractInt(edgeStr, "u");
            int v = extractInt(edgeStr, "v");
            int w = extractInt(edgeStr, "w");

            graph.addEdge(u, v, w);
            pos = edgeEnd + 1;
        }

        return graph;
    }

    private static int extractInt(String str, String key) {
        int keyIndex = str.indexOf("\"" + key + "\":");
        if (keyIndex == -1) return 0;

        int valueStart = keyIndex + key.length() + 3;
        int valueEnd = str.indexOf(",", valueStart);
        if (valueEnd == -1) valueEnd = str.indexOf("}", valueStart);

        return Integer.parseInt(str.substring(valueStart, valueEnd).trim());
    }

    private static Graph createTestGraph() {
        Graph graph = new Graph(8, true);

        graph.addEdge(0, 1, 3);
        graph.addEdge(1, 2, 2);
        graph.addEdge(2, 3, 4);
        graph.addEdge(3, 1, 1);
        graph.addEdge(4, 5, 2);
        graph.addEdge(5, 6, 5);
        graph.addEdge(6, 7, 1);

        return graph;
    }
}