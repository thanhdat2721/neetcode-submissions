class Solution {

    public int[] manacher(String s){
        StringBuilder sb = new StringBuilder("#");
        for(char c:s.toCharArray()){
            sb.append(c).append('#');
        }
        int n = sb.length();
        int[] p = new int[n];
        int left = 0;
        int right = 0;
        for(int i=0;i<n;i++){
            //p[i] = (i<right) ? Math.min((right-i),(p[left+(right-i)])):0;
            p[i] = (i < right && (2 * left - i) >= 0) ? Math.min(right - i, p[2 * left - i]) : 0;
            while(i+p[i]+1<n && i-p[i]-1>=0 && sb.charAt(i+p[i]+1)== sb.charAt(i-p[i]-1)){
                p[i]++;
            }

            if(i+p[i]>right){
                left = i -p[i];
                right = i+p[i];
            }
        }
        return p;
    }

    public String longestPalindrome(String s) {
        int[] p = manacher(s);
        int centerIdx = 0;
        int resLength = 0;

        for(int i=0;i<p.length;i++){
            if(p[i]>resLength){
                resLength = p[i];
                centerIdx = i;
            }
        }
        int resIdx = (centerIdx-resLength)/2;
        return s.substring(resIdx,resIdx + resLength);
    }
}
    /**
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
**/

//     "" a b a b d
// ""  1  1 1 1 1 1
// a   1  1 
// b   1    1  
// a   1      1 
// b   1        1      
// d   1          1

// dp[1][2] = "ab"