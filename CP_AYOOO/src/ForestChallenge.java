import java.util.*;

public class ForestChallenge {
    static final int MAX_LOG = 17;  // log2(10^5) ≈ 17

    static class TreeNode {
        int power;
        List<Integer> neighbors;
        TreeNode(int power) {
            this.power = power;
            this.neighbors = new ArrayList<>();
        }
    }

    static int[] parent, depth;
    static boolean[][] hasPower;
    static int[][] up;
    static TreeNode[] tree;
    static boolean[] visited;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        tree = new TreeNode[n + 1];
        parent = new int[n + 1];
        depth = new int[n + 1];
        visited = new boolean[n + 1];

        // Reading tree powers
        for (int i = 1; i <= n; i++) {
            tree[i] = new TreeNode(sc.nextInt());
        }

        // Reading edges
        for (int i = 1; i < n; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            tree[u].neighbors.add(v);
            tree[v].neighbors.add(u);
        }

        // Preprocessing for LCA and powers
        up = new int[n + 1][MAX_LOG];
        hasPower = new boolean[n + 1][n + 1];  // to check power existence on paths

        dfs(1, -1);

        // Process queries
        for (int i = 0; i < m; i++) {
            int A = sc.nextInt();
            int B = sc.nextInt();
            int C = sc.nextInt();
            if (checkPower(A, B, C)) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
        sc.close();
    }

    // DFS to calculate LCA and power information
    static void dfs(int node, int par) {
        parent[node] = par;
        depth[node] = (par == -1) ? 0 : depth[par] + 1;
        up[node][0] = par;

        // Prepare binary lifting
        for (int i = 1; i < MAX_LOG; i++) {
            if (up[node][i - 1] != -1) {
                up[node][i] = up[up[node][i - 1]][i - 1];
            }
        }

        // Mark the current node's power level
        for (int i = 1; i <= tree.length; i++) {
            if (tree[node].power == i) {
                hasPower[node][i] = true;
            }
        }

        // Visit neighbors
        for (int neighbor : tree[node].neighbors) {
            if (neighbor != par) {
                dfs(neighbor, node);
            }
        }
    }

    // Function to get LCA of two nodes
    static int getLCA(int u, int v) {
        if (depth[u] < depth[v]) {
            int temp = u;
            u = v;
            v = temp;
        }

        // Bring u and v to the same depth
        for (int i = MAX_LOG - 1; i >= 0; i--) {
            if (depth[u] - (1 << i) >= depth[v]) {
                u = up[u][i];
            }
        }

        if (u == v) return u;

        for (int i = MAX_LOG - 1; i >= 0; i--) {
            if (up[u][i] != up[v][i]) {
                u = up[u][i];
                v = up[v][i];
            }
        }

        return parent[u];
    }

    // Function to check if a power exists between A and B
    static boolean checkPower(int A, int B, int C) {
        int lca = getLCA(A, B);
        return hasPower[A][C] || hasPower[B][C] || hasPower[lca][C];
    }
}

