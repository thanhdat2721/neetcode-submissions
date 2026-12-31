class Solution {
    Boolean[][] memo;
    public boolean isMatch(String s, String p) {
        int n = s.length(),m=p.length();
        memo=new Boolean[n+1][m+1];
        //return dfs(s,p,0,0);

        boolean[][]dp = new boolean[n+1][m+1];
        dp[n][m]=true;
        boolean[] opitimizeDp = new boolean[m+1];
        opitimizeDp[m] = true;

        for(int i=n;i>=0;i--){
            boolean[] nextOpDp = new boolean[m+1];
            nextOpDp[m] = i==n;
            for(int j=m-1;j>=0;j--){
                boolean isMatch = i<n && (s.charAt(i)==p.charAt(j) || p.charAt(j)=='.');
                if(j+1<p.length() && p.charAt(j+1)=='*'){
                    nextOpDp[j]=nextOpDp[j+2] || isMatch && opitimizeDp[j];
                    //dp[i][j] = dp[i][j+2] || isMatch && dp[i+1][j];
                }else{
                    nextOpDp[j] = isMatch && opitimizeDp[j+1];
                    //dp[i][j] = isMatch && dp[i+1][j+1];
                }
            }
            opitimizeDp = nextOpDp.clone();
        }
        return opitimizeDp[0];
        //return dp[0][0];
    }

    public boolean dfs(String s, String p, int i, int j){
        if(j==p.length()){
            return i==s.length();
        }
        if(memo[i][j]!=null){
            return memo[i][j];
        }
        boolean isFirstMatch = (i<s.length() && 
                        (s.charAt(i)==p.charAt(j) || p.charAt(j)=='.'));
        if(j+1<p.length() && p.charAt(j+1)=='*'){
            memo[i][j] = dfs(s,p,i,j+2) || (isFirstMatch && dfs(s,p,i+1,j));
            return memo[i][j];
        }
        memo[i][j]=isFirstMatch && dfs(s,p,i+1,j+1);
        return  memo[i][j];
        // int count = 0;
        // if(j>0 && p.charAt(j)=='*'){
        //     char prevC = p.charAt(j-1);
        //     if(s.charAt(i)!=prevC){
        //         return false;
        //     }
        //     while(i< s.length() && s.charAt(i)==prevC){
        //         count++;
        //     }
        // }
        // return dfs(s,p,i+count,j+1);
    }
}
