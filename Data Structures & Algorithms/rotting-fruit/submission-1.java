class Solution {
    int[][] dirs = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int res=0;
        int fresh=0;
        Queue<int[]> q = new LinkedList<>();

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1){
                    fresh++;
                }
                if(grid[i][j]==2){
                    q.offer(new int[]{i,j});
                }
            }
        }
        while(fresh>0 && !q.isEmpty()){
            int length = q.size();
            for(int i=0;i<length;i++){
                int[] curr = q.poll();
                int row = curr[0];
                int col = curr[1];
                for(int[] dir : dirs){
                    int r = row + dir[0];
                    int c = col + dir[1];
                    if(r<n && c<m && r>=0 && c>=0 && grid[r][c]==1){
                        grid[r][c]=2;
                        q.offer(new int[]{r,c});
                        fresh--;
                    }
                }
            }
            res++;
        }
        return fresh==0?res:-1;
    }

}
