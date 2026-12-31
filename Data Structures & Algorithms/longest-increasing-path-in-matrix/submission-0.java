class Solution {
    int[][] dirs = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
    int res = Integer.MIN_VALUE;
    public int longestIncreasingPath(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int t = 0;
        for(int r = 0;r<rows;r++ ){
            for(int c = 0;c<cols;c++){
                t = Math.max(t,dfs(matrix,r,c,Integer.MIN_VALUE));
            }
        }
        return t;
    }

    public int dfs(int[][] matrix, int row, int col, int preval){
        if(row>=matrix.length || col>=matrix[0].length || row<0 || col<0
        || matrix[row][col]<=preval){
            return 0;
        }

        int max = 1;
        for(int[] dir : dirs){
            int nextRow = row + dir[0];
            int nextCol = col + dir[1];
            max = Math.max(max,dfs(matrix,nextRow,nextCol,matrix[row][col])+1);
        }
        return max;
    }
}
