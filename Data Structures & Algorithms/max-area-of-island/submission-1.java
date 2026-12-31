class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int res = 0;
        boolean[][] visited = new boolean[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1 && !visited[i][j]){
                    res=Math.max(res,dfs(grid,i,j,visited));
                }
            }
        }
        return res;
    }

    public int dfs(int[][] grid, int row, int col,boolean[][] visited){
        if(row>=grid.length || col>=grid[0].length || row<0 || col<0 || visited[row][col] || grid[row][col]==0){
            return 0;
        }

        visited[row][col]=true;
        int res=1;
        res+=dfs(grid,row+1,col,visited);
        res+=dfs(grid,row-1,col,visited);
        res+=dfs(grid,row,col+1,visited);
        res+=dfs(grid,row,col-1,visited);
        return res;
    }
}
