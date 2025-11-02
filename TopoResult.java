import java.util.*;

public class TopoResult {
    public List<Integer> topoOrder;
    public Metrics metrics;

    public TopoResult(List<Integer> topoOrder, Metrics metrics) {
        this.topoOrder = topoOrder;
        this.metrics = metrics;
    }
}