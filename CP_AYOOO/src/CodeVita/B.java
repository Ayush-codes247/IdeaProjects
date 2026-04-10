package CodeVita;

import java.util.*;

class Point {
    int x, y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Point point = (Point) o;
        return x == point.x && y == point.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}

class UnionFind {
    private Map<Point, Point> parent;
    private Map<Point, Integer> rank;

    UnionFind() {
        parent = new HashMap<>();
        rank = new HashMap<>();
    }

    Point find(Point x) {
        if (!parent.containsKey(x)) {
            parent.put(x, x);
            rank.put(x, 0);
            return x;
        }

        if (!parent.get(x).equals(x)) {
            parent.put(x, find(parent.get(x)));
        }
        return parent.get(x);
    }

    boolean union(Point x, Point y) {
        Point px = find(x);
        Point py = find(y);

        if (px.equals(py)) {
            return false;
        }

        int rankX = rank.get(px);
        int rankY = rank.get(py);

        if (rankX < rankY) {
            parent.put(px, py);
        } else if (rankX > rankY) {
            parent.put(py, px);
        } else {
            parent.put(py, px);
            rank.put(px, rankX + 1);
        }
        return true;
    }

    int countComponents() {
        Set<Point> roots = new HashSet<>();
        for (Point x : parent.keySet()) {
            roots.add(find(x));
        }
        return roots.size();
    }
}

class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Set<Point> vertices = new HashSet<>();
        List<Point[]> edges = new ArrayList<>();

        // Read all line segments
        for (int i = 0; i < n; i++) {
            int x1 = sc.nextInt();
            int y1 = sc.nextInt();
            int x2 = sc.nextInt();
            int y2 = sc.nextInt();

            Point p1 = new Point(x1, y1);
            Point p2 = new Point(x2, y2);

            vertices.add(p1);
            vertices.add(p2);
            edges.add(new Point[]{p1, p2});
        }

        // Use Union-Find to count connected components
        UnionFind uf = new UnionFind();

        // Initialize all vertices
        for (Point v : vertices) {
            uf.find(v);
        }

        // Connect vertices via edges
        for (Point[] edge : edges) {
            uf.union(edge[0], edge[1]);
        }

        int numVertices = vertices.size();
        int numEdges = edges.size();
        int numComponents = uf.countComponents();

        // Formula: cycles = edges - vertices + components
        int cycles = numEdges - numVertices + numComponents;

        System.out.println(cycles);

        sc.close();
    }
}
