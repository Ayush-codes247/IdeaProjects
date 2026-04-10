package LeetCode.Queues;

import java.util.PriorityQueue;

public class Q407 {
    static class Cell{
        int row;
        int col;
        int height;
        Cell(int row, int col, int height) {
            this.row = row;
            this.col = col;
            this.height = height;
        }
    }
    public static int trappedWater(int[][] heightMap){
        int m = heightMap.length;
        int n = heightMap[0].length;
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        PriorityQueue<Cell> pq = new PriorityQueue<>((a,b) -> a.height - b.height);
        boolean[][] visited = new boolean[heightMap.length][heightMap[0].length];
        //Row 1
        for(int i = 0; i < m; i++){
            pq.offer(new Cell(i, 0, heightMap[i][0]));
            visited[i][0] = true;
        }
        //Row Last
        for(int i = 0; i < m; i++){
            pq.offer(new Cell(i, n - 1, heightMap[i][n - 1]));
            visited[i][n - 1] = true;
        }
        //Col 1
        for(int j = 1; j < n - 1; j++){
            pq.offer(new Cell(0, j, heightMap[0][j]));
            visited[0][j] = true;
        }
        //Col last
        for(int j = 1; j < n - 1; j++){
            pq.offer(new Cell(m - 1, j, heightMap[m - 1][j]));
            visited[m - 1][j] = true;
        }
        int waterTrapped = 0;
        int maxHeight = 0;
        while(!pq.isEmpty()){
            Cell c = pq.poll();
            maxHeight = Math.max(c.height, maxHeight);


            for (int[] dir : directions) {
                int newRow = c.row + dir[0];
                int newCol = c.col + dir[1];


                if (newRow >= 0 && newRow < m && newCol >= 0 && newCol < n
                        && !visited[newRow][newCol]) {
                    Cell neighbor = new Cell(newRow, newCol, heightMap[newRow][newCol]);
                    visited[newRow][newCol] = true;
                    if(neighbor.height < maxHeight){
                        waterTrapped += maxHeight - neighbor.height;
                    }
                    neighbor.height = Math.max(neighbor.height, maxHeight);
                    pq.offer(neighbor);
                }
            }
        }
        return waterTrapped;
    }

    public static void main(String[] args) {
        int[][] heightMap = {{1,4,3,1,3,2},
                            {3,2,1,3,2,4},
                            {2,3,3,2,3,1}};
        int ans = trappedWater(heightMap);
        System.out.println(ans);
    }
}
