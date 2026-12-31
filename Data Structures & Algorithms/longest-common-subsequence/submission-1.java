class Solution {
    int[][] memo;
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] dp = new int[text1.length()+1][text2.length()+1];
        for(int i=text1.length()-1;i>=0;i--){
            for(int j=text2.length()-1;j>=0;j--){
                if(text1.charAt(i)==text2.charAt(j)){
                    dp[i][j] = 1 + dp[i+1][j+1];
                }else{
                    dp[i][j] = Math.max(dp[i+1][j],dp[i][j+1]);
                }
            }
        }
        return dp[0][0];
        // memo = new int[text1.length()][text2.length()];
        // for(int[] m : memo){
        //     Arrays.fill(m,-1);
        // }
        // return dfs(text1,text2,0,0);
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
