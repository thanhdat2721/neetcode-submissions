class Solution {
    int[][] dirs = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] dist = new int[n][m];
        boolean[][] visited = new boolean[n][m];
        for(int[] d : dist){
            Arrays.fill(d,Integer.MAX_VALUE);
        }
        dist[0][0]=grid[0][0];

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[0]-b[0]);
        pq.offer(new int[]{grid[0][0],0,0});

        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int cost = curr[0];
            int row = curr[1];
            int col = curr[2];
            if(row==n-1 && col==m-1){
                return cost;
            }
            if (visited[row][col]) continue;
            visited[row][col] = true;
            for(int[] dir : dirs){
                int nr = row + dir[0];
                int nc = col + dir[1];
                if(nr<n && nc<m && nc>=0 && nr>=0 && !visited[nr][nc]){
                    int newCost = Math.max(grid[nr][nc],cost);
                    if(newCost < dist[nr][nc]){
                        dist[nr][nc]=newCost;
                        pq.offer(new int[]{newCost,nr,nc});
                    }
                }
            }
        }
        
        return -1;
    }
}
