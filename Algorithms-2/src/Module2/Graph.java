package Module2;

import java.util.ArrayList;
import java.util.List;

public class Graph {
    private final int V;
    private List<List<Integer>> adj;

    public int getV() {
        return V;
    }

    public Graph(int V) {
        this.V = V;
        adj = new ArrayList<>(V);
        for(int v = 0; v < V; v++) {
            adj.add(new ArrayList<Integer>());
        }
    }

    public void addEdge(int v, int w) {
        adj.get(v).add(w);
        adj.get(w).add(v);
    }

    public Iterable<Integer> adj(int v) {
        return adj.get(v);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(V).append(" vertices\n");
        for (int v = 0; v < V; v++) {
            sb.append(v).append(": ");
            for (int w : adj(v)) {
                sb.append(w).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
