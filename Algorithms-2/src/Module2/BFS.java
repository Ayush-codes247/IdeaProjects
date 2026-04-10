package Module2;

import java.util.LinkedList;
import java.util.Queue;

public class BFS {
    private boolean[] visited;
    private int[] edgeTo;

    public BFS(Graph g, int s) {
        visited = new boolean[g.getV()];
        edgeTo = new int[g.getV()];
        bfs(g, s);
    }
    private void bfs(Graph g, int s) {
        Queue<Integer> q = new LinkedList<>();
        q.add(s);
        visited[s] = true;
        while (!q.isEmpty()) {
            int v = q.poll();
            for(int w : g.adj(v)){
                if (!visited[w]){
                    q.add(w);
                    edgeTo[w] = v;
                    visited[w] = true;
                }
            }
        }
    }
}
