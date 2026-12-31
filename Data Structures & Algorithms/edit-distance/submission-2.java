class Solution {
    //int min=Integer.MAX_VALUE;
    int[][] dp;
    public int minDistance(String word1, String word2) {
        dp = new int[word1.length()+1][word2.length()+1];
        for(int[] d : dp){
            Arrays.fill(d,-1);
        }
        return dfs(word1,word2,0,0);
    }

    public int dfs(String word1, String word2, int i, int j){
        if(j==word2.length()){
            return word1.length()-i;
        }
        if(i==word1.length()){
            return word2.length()-j;
        }

        if(dp[i][j]!=-1){
            return dp[i][j];
        }
    
        if(word1.charAt(i)==word2.charAt(j)){
           return dp[i][j]=dfs(word1,word2,i+1,j+1);
        }
        int res = Math.min(dfs(word1,word2,i+1,j),dfs(word1,word2,i,j+1));
        res = Math.min(res,dfs(word1,word2,i+1,j+1));
        return dp[i][j]=res+1;
    }
}
