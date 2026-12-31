class Solution {
    public int numIslands(char[][] grid) {
        int res = 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]=='1' && !visited[i][j]){
                     res+=dfs(grid,i,j,visited);
                }
            }
        }
        return res;
    }

    public int dfs(char[][] grid, int row, int col, boolean[][] visited){
        if(row>=grid.length || col>=grid[0].length || col<0 || row<0 || visited[row][col] || grid[row][col]=='0'){
            return 0;
        }
        visited[row][col]=true;
        dfs(grid,row+1,col,visited);
        dfs(grid,row-1,col,visited);
        dfs(grid,row,col+1,visited);
        dfs(grid,row,col-1,visited);
        return 1;
    }
}
