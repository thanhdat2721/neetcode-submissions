class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int time = 0;
        int fresh = 0;
        int rows = grid.length,cols = grid[0].length;
        for(int r = 0;r<rows;r++){
            for(int c = 0;c<cols;c++){
                if(grid[r][c]==1){
                    fresh++;
                } 
                if(grid[r][c]==2){
                    q.offer(new int[]{r,c});
                }
            }
        }
        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        while(fresh > 0 && !q.isEmpty()){
            int size = q.size();
            for(int i=0;i<size;i++){
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];
                for(int[] dir : dirs){
                    int nr = r + dir[0];
                    int nc = c + dir[1];
                    if(nr>=0 && nc >=0 && nr<rows && nc<cols && grid[nr][nc]==1){
                        grid[nr][nc]=2;
                        q.offer(new int[]{nr,nc});
                        fresh--;
                    }
                }
            }
            time++;
        }
        return fresh == 0 ? time :-1;
    }
}
