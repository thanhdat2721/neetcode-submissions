class Solution {
    int ROWS,COLS;
    private int[][] dirs = new int[][]{
        {1, 0}, {-1, 0}, {0, 1}, {0, -1}
    };

    public void solve(char[][] board) {
        ROWS = board.length;
        COLS = board[0].length;
        capture(board);
        for(int r = 0;r<ROWS;r++){
            for(int c = 0;c<COLS;c++){
                if(board[r][c]=='O'){
                    board[r][c]='X';
                }else if(board[r][c]=='T'){
                    board[r][c]='O';
                }
            }
        }
    }

    public void capture(char[][] board){
        Queue<int[]>q = new LinkedList<>();
        for(int r = 0;r<ROWS;r++){
            for(int c = 0;c<COLS;c++){
                if(r==0 || c==0 || r==ROWS-1 || c==COLS-1 && board[r][c]=='O'){
                    q.offer(new int[]{r,c});
                }
            }
        }
        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0;i<size;i++){
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];
                if(board[r][c]=='O'){
                    board[r][c]='T';
                    for(int[] dir : dirs){
                        int nr = r + dir[0];
                        int nc = c + dir[1];
                        if(nr>=0 && nc>=0 && nr<ROWS && nc<COLS){
                            q.offer(new int[]{nr,nc});
                        }
                    }
                }
            }
        }
    }
}
