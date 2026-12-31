class Solution {
    int[][] dirs = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;
        boolean[][] pac = new boolean[n][m];
        boolean[][] alt = new boolean[n][m];

        for(int i=0;i<m;i++){
            dfs(0,i,pac,heights);
            dfs(n-1,i,alt,heights);
        }

        for(int i=0;i<n;i++){
            dfs(i,0,pac,heights);
            dfs(i,m-1,alt,heights);
        }

        List<List<Integer>> res = new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(pac[i][j] && alt[i][j]){
                    res.add(Arrays.asList(i,j));
                }
            }
        }
        return res;
    }

    public void dfs(int row, int col, boolean[][] ocean, int[][]heights){
        ocean[row][col]=true;
        for(int[] dir : dirs){
            int nr = row + dir[0];
            int nc = col + dir[1];

            if(nr<heights.length && nc<heights[0].length && nr>=0 && nc>=0 && !ocean[nr][nc] && heights[nr][nc]>=heights[row][col]){
                dfs(nr,nc,ocean,heights);
            }
        }
    }
}
