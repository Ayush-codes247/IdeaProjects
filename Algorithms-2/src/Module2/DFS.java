package Module2;

import java.util.Stack;

public class DFS {
    private boolean[] visited;
    private int[] edgeTo;
    private int s;

    public DFS(Graph G, int s) {
        this.s = s;
        visited = new boolean[G.getV()];
        edgeTo = new int[G.getV()];
        dfs(G, s);
    }
    private void dfs(Graph G, int v) {
        visited[v] = true;
        for(int w : G.adj(v)){
            if(!visited[w]){
                dfs(G, w);
                edgeTo[w] = v;
            }
        }
    }

    public boolean hasPathTo(int v) {
        return visited[v];
    }
    public Iterable<Integer> pathTo(int v) {
        if (!hasPathTo(v)) return null;
        Stack<Integer> path = new Stack<Integer>();
        for (int x = v; x != s; x = edgeTo[x]) {
            path.push(x);
        }
        path.push(s);
        return path;
    }
}
