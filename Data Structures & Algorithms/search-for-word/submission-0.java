class Solution {
    public boolean exist(char[][] board, String word) {
        int ROWS = board.length;
        int COLS = board[0].length;

        boolean[][] visited = new boolean[ROWS][COLS];

        for(int row=0;row<ROWS;row++){
            for(int col=0;col<COLS;col++){
                if(dfs(0,row,col,visited,board,word)){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean dfs(int index, int row, int col, boolean[][] visited, char[][] board, String word){
        if(index==word.length()){
            return true;
        }

        if(row<0 || row>= board.length || col<0 || col>=board[0].length || visited[row][col] || board[row][col]!=word.charAt(index)){
            return false;
        }

        visited[row][col] = true;
        boolean res = dfs(index+1,row+1,col,visited,board,word) ||
        dfs(index+1,row-1,col,visited,board,word) ||
        dfs(index+1,row,col+1,visited,board,word) ||
        dfs(index+1,row,col-1,visited,board,word);
        visited[row][col]=false;
        return res;
    }
}
