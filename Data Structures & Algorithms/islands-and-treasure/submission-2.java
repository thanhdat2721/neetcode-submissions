class Solution {
    int[][] dirs = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
    public void islandsAndTreasure(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==0){
                    q.offer(new int[]{i,j});
                }
            }
        }
       
       
        //visited[treasureRow][treasureCol]=true;
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int currRow = curr[0];
            int currCol = curr[1];

            for(int[] dir : dirs){
                int newRow = currRow + dir[0];
                int newCol = currCol + dir[1];
                if(newRow>=n || newCol>=m || newRow<0 || newCol<0 || grid[newRow][newCol]!=Integer.MAX_VALUE){
                    continue;
                }
                //visited[newRow][newCol]=true;
                q.offer(new int[]{newRow,newCol});
                grid[newRow][newCol] = grid[currRow][currCol]+1;
            }
        }
    }
}
