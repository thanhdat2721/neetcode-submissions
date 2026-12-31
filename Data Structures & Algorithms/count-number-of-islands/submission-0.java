class Solution {
     private static final int[][] directions = {{1, 0}, {-1, 0}, 
                                               {0, 1}, {0, -1}};
    public int numIslands(char[][] grid) {
        int ROWS = grid.length;
        int COLS = grid[0].length;

        int res = 0;
        for(int i=0;i<ROWS;i++){
            for(int j=0;j<COLS;j++){
                if(grid[i][j]=='1'){
                    bfs(grid,i,j);
                    res++;
                }
            }
        }
        return res;
    }

    public void bfs(char[][] grid, int r, int c){
        Queue<int[]> q = new LinkedList<>();
        grid[r][c] = '0';
        q.offer(new int[]{r,c});
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int currR = curr[0];
            int currC = curr[1];
            for(int[] dir : directions){
                int nr = currR + dir[0];
                int nc = currC + dir[1];
                if(nr>=0 && nc >=0 && nr<grid.length && nc<grid[0].length && grid[nr][nc]=='1'){
                    q.offer(new int[]{nr,nc});
                    grid[nr][nc] = '0';
                }
            }
        }
    }
}
