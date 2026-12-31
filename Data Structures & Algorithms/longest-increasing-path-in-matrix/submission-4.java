class Solution {
    int[][] dirs = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
    int[][] dp;

    public int longestIncreasingPath(int[][] matrix){
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] indegree = new int[rows][cols];
        for(int r = 0;r<rows;r++ ){
            for(int c = 0;c<cols;c++){
                for(int[] dir : dirs){
                    int nr = r + dir[0];
                    int nc = c + dir[1];
                    if(nr<rows && nc<cols && nr>=0 && nc>=0 && matrix[nr][nc]<matrix[r][c]){
                        indegree[r][c]++;
                    }
                }
            }
        }
        Queue<int[]> qNode = new LinkedList<>();
        for(int r = 0;r<rows;r++ ){
            for(int c = 0;c<cols;c++){
                if(indegree[r][c]==0){
                    qNode.offer(new int[]{r,c});
                }
            }
        }
        int res = 0;
        while(!qNode.isEmpty()){
            int size = qNode.size();
            for(int i=0;i<size;i++){
                int[] currNode = qNode.poll();
                for(int[] dir:dirs){
                    int nr = currNode[0] + dir[0];
                    int nc = currNode[1] + dir[1];
                    if(nr<rows && nc<cols && nr>=0 && nc>=0 && matrix[nr][nc]>matrix[currNode[0]][currNode[1]]){
                        if(--indegree[nr][nc]==0){
                            qNode.offer(new int[]{nr,nc});
                        }
                    }
                }
            }
            res++;
        }
        return res;
    }
    public int longestIncreasingPath1(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        dp = new int[rows][cols];
        for(int[] d : dp){
            Arrays.fill(d,-1);
        }
        int t = 0;
        for(int r = 0;r<rows;r++ ){
            for(int c = 0;c<cols;c++){
                t = Math.max(t,dfs(matrix,r,c));
            }
        }
        return t;
    }

    public int dfs(int[][] matrix, int row, int col){
        if(row>=matrix.length || col>=matrix[0].length || row<0 || col<0){
            return 0;
        }
        if(dp[row][col]!=-1){
            return dp[row][col];
        }

        int max = 1;
        for(int[] dir : dirs){
            int nextRow = row + dir[0];
            int nextCol = col + dir[1];
            if(nextRow<matrix.length && nextCol<matrix[0].length && nextRow>=0 && nextCol>=0
            && matrix[row][col]<matrix[nextRow][nextCol]){
                max = Math.max(max,dfs(matrix,nextRow,nextCol)+1);
            }
        }
        dp[row][col] = max;
        return max;
    }
}
