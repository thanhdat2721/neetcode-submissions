class Solution {
    Set<String>res = new HashSet<>();
    boolean[][] visited;

    public List<String> findWords(char[][] board, String[] words) {
        int ROWS = board.length;
        int COLS = board[0].length;
        visited = new boolean[ROWS][COLS];
        TrieNode curr = new TrieNode();
        for(String word: words){
            curr.addWord(word);
        }

        for(int r=0;r<ROWS;r++){
            for(int c = 0;c<=COLS;c++){
                dfs(r,c,curr,"",board);
            }
        }
        return new ArrayList<>(res);
    }

    public void dfs(int row, int col, TrieNode node, String word,char[][]board){
        int ROWS = board.length;
        int COLS = board[0].length;
        if(row<0||col<0 || row>=ROWS || col>=COLS || visited[row][col] 
        || !node.children.containsKey(board[row][col])){
            return;
        }
        visited[row][col]=true;
        node = node.children.get(board[row][col]);
        word+=board[row][col];
        if(node.isEndOfWord){
            res.add(word);
        }
        dfs(row+1,col,node,word,board);
        dfs(row-1,col,node,word,board);
        dfs(row,col+1,node,word,board);
        dfs(row,col-1,node,word,board);
        visited[row][col]=false;
    }
}

class TrieNode{
    Map<Character,TrieNode> children;
    boolean isEndOfWord;
    public TrieNode(){
        this.children = new HashMap<>();
        this.isEndOfWord = false;
    }

    public void addWord(String word){
        TrieNode curr = this;
        for(char c:word.toCharArray()){
            curr.children.computeIfAbsent(c,t->new TrieNode());
            curr = curr.children.get(c);
        }
        curr.isEndOfWord = true;
    }
}
