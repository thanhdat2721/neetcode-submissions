class Solution {
    private int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int ROWS = heights.length, COLS = heights[0].length;
        boolean[][] pac = new boolean[ROWS][COLS];
        boolean[][] atl = new boolean[ROWS][COLS];

        Queue<int[]> pacQueue = new LinkedList<>();
        Queue<int[]> altQueue = new LinkedList<>();

        for(int c=0;c<COLS;c++){
            pacQueue.offer(new int[]{0,c});
            altQueue.offer(new int[]{ROWS-1,c});
        }
        for(int r=0;r<ROWS;r++){
            pacQueue.offer(new int[]{r,0});
            altQueue.offer(new int[]{r,COLS-1});
        }
        bfs(pacQueue,pac,heights);
        bfs(altQueue,atl,heights);
        List<List<Integer>> res = new ArrayList<>();

        for(int r = 0; r< ROWS; r++){
            for(int c = 0; c<COLS; c++){
                if(pac[r][c] && atl[r][c]){
                    res.add(Arrays.asList(r,c));
                }
            }
        }
        return res;
    }

    public void bfs(Queue<int[]> q, boolean[][] ocean, int[][] heights){
        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0;i<size;i++){
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];
                ocean[r][c] = true;
                for(int[] dir : dirs){
                    int nr = r + dir[0];
                    int nc = c + dir[1];
                    if(nr>=0 && nc>=0 && nr<heights.length 
                    && nc<heights[0].length && !ocean[nr][nc] &&
                    heights[nr][nc]>= heights[r][c]){
                        q.offer(new int[]{nr,nc});
                    }
                }
            }
        }
    }
}
