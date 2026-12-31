class Solution {
    //int min=Integer.MAX_VALUE;
    int[][] memo;
    public int minDistance(String word1, String word2) {
        memo = new int[word1.length()+1][word2.length()+1];
        // for(int[] d : dp){
        //     Arrays.fill(d,-1);
        // }
        // return dfs(word1,word2,0,0);

        int n=word1.length();
        int m = word2.length();
        if(n<m){
            return minDistance(word2,word1);
        }
        int[] dp = new int[m+1];
        int[] nextDp = new int[m+1];
        for(int j=0;j<=m;j++){
            dp[j] = m-j;
        }
        // int[][] dp = new int[n+1][m+1];
        // for(int i =0;i<=n;i++){
        //     dp[i][m]=word1.length()-i;
        // }
        // for(int i=0;i<=m;i++){
        //     dp[n][i]=word2.length()-i;
        // }

        for(int i=n-1;i>=0;i--){
            nextDp[m] = n-i; 
            for(int j=m-1;j>=0;j--){
                if(word1.charAt(i)==word2.charAt(j)){
                    //dp[i][j] = dp[i+1][j+1];
                    nextDp[j] = dp[j+1];
                }else{
                    //dp[i][j] = Math.min(dp[i+1][j],dp[i][j+1]);
                    //dp[i][j] = 1+ Math.min(dp[i][j],dp[i+1][j+1]);
                    nextDp[j] = Math.min(dp[j],nextDp[j+1]);
                    nextDp[j] = Math.min(nextDp[j],dp[j+1])+1;
                }
            }
            dp = nextDp.clone();
        }
        return dp[0];
        // System.out.println(Arrays.deepToString(dp));
        // return dp[0][0];
    }

    public int dfs(String word1, String word2, int i, int j){
        if(j==word2.length()){
            return word1.length()-i;
        }
        if(i==word1.length()){
            return word2.length()-j;
        }

        if(memo[i][j]!=-1){
            return memo[i][j];
        }
    
        if(word1.charAt(i)==word2.charAt(j)){
           return memo[i][j]=dfs(word1,word2,i+1,j+1);
        }
        int res = Math.min(dfs(word1,word2,i+1,j),dfs(word1,word2,i,j+1));
        res = Math.min(res,dfs(word1,word2,i+1,j+1));
        return memo[i][j]=res+1;
    }
}
