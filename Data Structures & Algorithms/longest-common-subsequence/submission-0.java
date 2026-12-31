class Solution {
    int[][] memo;
    public int longestCommonSubsequence(String text1, String text2) {
        memo = new int[text1.length()][text2.length()];
        for(int[] m : memo){
            Arrays.fill(m,-1);
        }
        return dfs(text1,text2,0,0);
    }

    public int dfs(String t1, String t2, int i, int j){
        if(i==t1.length() || j==t2.length()){
            return 0;
        }
        if(memo[i][j]!=-1){
            return memo[i][j];
        }

        if(t1.charAt(i)==t2.charAt(j)){
            return memo[i][j] = 1+dfs(t1,t2,i+1,j+1);
        }
        memo[i][j] = Math.max(dfs(t1,t2,i+1,j),dfs(t1,t2,i,j+1));
        return memo[i][j];
    }
}
