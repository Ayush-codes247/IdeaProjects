package Module2;

public class Main {
    public static void main(String[] args) {
        // Create a sample graph
        // Graph structure:
        //     0 --- 1 --- 2
        //     |     |
        //     3 --- 4     5 --- 6
        //           |
        //           7

        Graph g = new Graph(8);

        // Add edges
        g.addEdge(0, 1);
        g.addEdge(0, 3);
        g.addEdge(1, 2);
        g.addEdge(1, 4);
        g.addEdge(3, 4);
        g.addEdge(4, 7);
        g.addEdge(5, 6);

        System.out.println("Graph created with " + g.getV() + " vertices");
        System.out.println("\nAdjacency lists:");
        System.out.println(g);

        // Test DFS from vertex 0
        System.out.println("\n=== DFS from vertex 0 ===");
        DFS dfs0 = new DFS(g, 0);

        // Check which vertices are reachable from 0
        System.out.println("\nReachable vertices from 0:");
        for (int v = 0; v < g.getV(); v++) {
            if (dfs0.hasPathTo(v)) {
                System.out.print(v + " ");
            }
        }
        System.out.println();

        // Print paths from 0 to various vertices
        System.out.println("\nPaths from 0:");
        int[] testVertices = {2, 4, 7, 5, 6};
        for (int v : testVertices) {
            System.out.print("Path to " + v + ": ");
            if (dfs0.hasPathTo(v)) {
                for (int x : dfs0.pathTo(v)) {
                    System.out.print(x + " ");
                }
                System.out.println();
            } else {
                System.out.println("No path exists");
            }
        }

        // Test DFS from vertex 5
        System.out.println("\n=== DFS from vertex 5 ===");
        DFS dfs5 = new DFS(g, 5);

        System.out.println("Reachable vertices from 5:");
        for (int v = 0; v < g.getV(); v++) {
            if (dfs5.hasPathTo(v)) {
                System.out.print(v + " ");
            }
        }
        System.out.println();

        // Test on a more complex graph
        System.out.println("\n=== Testing on a linear graph ===");
        Graph linear = new Graph(5);
        linear.addEdge(0, 1);
        linear.addEdge(1, 2);
        linear.addEdge(2, 3);
        linear.addEdge(3, 4);

        DFS dfsLinear = new DFS(linear, 0);
        System.out.print("Path from 0 to 4: ");
        for (int x : dfsLinear.pathTo(4)) {
            System.out.print(x + " ");
        }
        System.out.println();

        // Test on a cyclic graph
        System.out.println("\n=== Testing on a triangle graph ===");
        Graph triangle = new Graph(3);
        triangle.addEdge(0, 1);
        triangle.addEdge(1, 2);
        triangle.addEdge(2, 0);

        DFS dfsTriangle = new DFS(triangle, 0);
        System.out.print("Path from 0 to 2: ");
        for (int x : dfsTriangle.pathTo(2)) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}
