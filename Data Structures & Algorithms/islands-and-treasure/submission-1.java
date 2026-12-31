class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int[][] dirs = { { -1, 0 }, { 0, -1 }, 
                         { 1, 0 }, { 0, 1 } };
        int ROWS = grid.length;
        int COLS = grid[0].length;
        Queue<int[]>q = new LinkedList<>();
        for(int r=0;r<ROWS;r++){
            for(int c = 0;c<COLS;c++){
                if(grid[r][c]==0){
                    q.offer(new int[]{r,c});
                }
            }
        }
        if(q.size()==0)return;
        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0;i<size;i++){
                int[] node = q.poll();
                int r = node[0];
                int c = node[1];
                for(int[] dir : dirs){
                    int nr = r + dir[0];
                    int nc = c + dir[1];
                    if(nr<0 || nc < 0 || nr>=ROWS || nc>=COLS || grid[nr][nc]!=Integer.MAX_VALUE){
                        continue;
                    }
                    q.offer(new int[]{nr,nc});
                    grid[nr][nc] = grid[r][c] + 1;
                }
            }

        }
    }
}
