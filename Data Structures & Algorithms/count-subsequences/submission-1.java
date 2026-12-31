class Solution {
    int[][] memo;
    public int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();
        int[][] dp = new int[n+1][m+1];
        for(int i=0;i<=n;i++){
            dp[i][m]=1;
        }
        int[] currDp = new int[m+1];
        int[] nextDp = new int[m+1];
        currDp[m]=nextDp[m]=1;
        for(int i=n-1;i>=0;i--){
            for(int j=m-1;j>=0;j--){
                //dp[i][j] = dp[i+1][j];
                nextDp[j] = currDp[j];
                if(s.charAt(i)==t.charAt(j)){
                    //dp[i][j]+=dp[i+1][j+1];
                    nextDp[j] += currDp[j+1];
                }
            }
            currDp = nextDp.clone();
        }
        return currDp[0];
        //return dp[0][0];
        // memo = new int[s.length()+1][t.length()+1];
        // for(int[] tt : memo){
        //     Arrays.fill(tt,-1);
        // }
        // return dfs(s,t,0,0);
    }

    public int dfs(String s, String t, int i, int j){
        if(j==t.length()){
            return 1;
        }

        if(i==s.length()){
            return 0;
        }
        if(memo[i][j]!=-1){
            return memo[i][j];
        }
        int res = dfs(s,t,i+1,j);
        if(s.charAt(i)==t.charAt(j)){
            res+=dfs(s,t,i+1,j+1);
        }
        memo[i][j]=res;
        return res;
    }
}
