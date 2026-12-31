class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        int start = 0;
        int max = 1;

        for(int i=0;i<n;i++){
            dp[i][i]=1;
        }

        for(int i=0;i<n-1;i++){
            if(s.charAt(i)==s.charAt(i+1)){
                dp[i][i+1]=1;
                start = i;
                max=2;
            }
        }

        for(int k=3;k<=n;k++){
            for(int i=0;i<n-k+1;i++){
                int j = i+k-1;
                if(s.charAt(i)==s.charAt(j) && dp[i+1][j-1]==1){
                    dp[i][j]=1;
                    if(k>max){
                        start = i;
                        max = k;
                    }
                }
            }
        }
        return s.substring(start,start+max);
    }
}
//     "" a b a b d
// ""  1  1 1 1 1 1
// a   1  1 
// b   1    1  
// a   1      1 
// b   1        1      
// d   1          1

// dp[1][2] = "ab"