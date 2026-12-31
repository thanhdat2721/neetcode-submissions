class Solution {
    Set<Integer> cols = new HashSet<>();
    Set<Integer> posDiag = new HashSet<>();
    Set<Integer> negDiag = new HashSet<>();
    List<List<String>> res = new ArrayList<>();
    public List<List<String>> solveNQueens(int n) {
        char[][] boards = new char[n][n];
        for(int r=0;r<n;r++){
            for(int c=0;c<n;c++){
                boards[r][c] = '.';
            }
        }
        backtracking(0,boards,n);
        return res;
    }

    public void backtracking(int row, char[][]board, int n){
        if(row == n){
            List<String> copy = new ArrayList<>();
            for(char[] r:board){
                copy.add(new String(r));

            }
            res.add(copy);
            return;
        }

        for(int col=0;col<n;col++){
            if(cols.contains(col) || posDiag.contains(row+col) || negDiag.contains(row-col))continue;
            cols.add(col);
            posDiag.add(row+col);
            negDiag.add(row-col);
            board[row][col]='Q';

            backtracking(row+1,board,n);

            cols.remove(col);
            posDiag.remove(row+col);
            negDiag.remove(row-col);
            board[row][col]='.';
        }
    }
}
