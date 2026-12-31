class Solution {
    Boolean[][] dp;
    public boolean isMatch(String s, String p) {
        int n = s.length(),m=p.length();
        dp=new Boolean[n+1][m+1];
        return dfs(s,p,0,0);
    }

    public boolean dfs(String s, String p, int i, int j){
        if(j==p.length()){
            return i==s.length();
        }
        if(dp[i][j]!=null){
            return dp[i][j];
        }
        boolean isFirstMatch = (i<s.length() && 
                        (s.charAt(i)==p.charAt(j) || p.charAt(j)=='.'));
        if(j+1<p.length() && p.charAt(j+1)=='*'){
            dp[i][j] = dfs(s,p,i,j+2) || (isFirstMatch && dfs(s,p,i+1,j));
            return dp[i][j];
        }
        dp[i][j]=isFirstMatch && dfs(s,p,i+1,j+1);
        return  dp[i][j];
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
