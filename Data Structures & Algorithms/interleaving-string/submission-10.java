class Solution {
    Map<String,Boolean> memo = new HashMap<>();
    public boolean isInterleave(String s1, String s2, String s3) {
        int n = s1.length();
        int m = s2.length();
        if(m+n!=s3.length())return false;
        if(n>m){
            return isInterleave(s2,s1,s3);
        }
        //boolean[][] dp = new boolean[n+1][m+1];
        boolean[] dp = new boolean[m+1];
        dp[m]=true;
        for(int i=n;i>=0;i--){
            boolean[] nextDp = new boolean[m+1];
            nextDp[m]=true;
            for(int j=m;j>=0;j--){
                if(i<n && s1.charAt(i)==s3.charAt(i+j) && dp[j]){
                    nextDp[j] = true;
                }
                if(j<m && s2.charAt(j)==s3.charAt(i+j) && nextDp[j+1]){
                    nextDp[j] = true;
                }
            }
            dp = nextDp;
        }
        return dp[0];
        //dp[n][m] = true;
        // for(int i=n;i>=0;i--){
        //     for(int j=m;j>=0;j--){
        //         if(i<n && s1.charAt(i)==s3.charAt(i+j) && dp[i+1][j]){
        //             dp[i][j]=true;
        //         }
        //         if( j<m && s2.charAt(j)==s3.charAt(i+j) && dp[i][j+1]){
        //             dp[i][j]=true;
        //         }
        //     }
        // }
        //return dp[0][0];
        //return dfs(s1,s2,s3,0,0,0);
    }

    public boolean dfs(String s1, String s2, String s3, int i, int j, int k){
        if(k==s3.length()){
            return s1.length()==i && s2.length()==j;
        }
        String key = i + "_" + j;
        if(memo.containsKey(key)){
            return memo.get(key);
        }
        // if((s1.length()<=i || s2.length()<=j) && k<s3.length()){
        //     return false;
        // }
        boolean res = false;
        if(i<s1.length() && s1.charAt(i)==s3.charAt(k)){
            res = dfs(s1,s2,s3,i+1,j,k+1);
        } 
        if(!res&&j<s2.length() && s2.charAt(j)==s3.charAt(k)){
            res = dfs(s1,s2,s3,i,j+1,k+1);
        // }else if(s1.charAt(i)==s2.charAt(j) && s1.charAt(i)==s3.charAt(k)){
        //     res = dfs(s1,s2,s3,i+1,j+1,k+1);
        }
        memo.put(key,res);
        return res;
    }
}
