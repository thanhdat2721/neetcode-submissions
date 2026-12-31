class Solution {
// #a#b#a#c#d#f#g#d#c#a#b#a#
// 0000000000000000000000000

// i=0 left=0 right=0
// 0000000000000000000000000
// i=1 left=0 right=0 p[i]=0
// 0100000000000000000000000
// i=2 left=0 right=2
// 0100000000000000000000000
// i=3 left=0;right=2
// 0103000000000000000000000
// i=4 left=0 right=6

    public int[] manacher(String s){
        StringBuilder t = new StringBuilder("#");
        for(char c : s.toCharArray()){
            t.append(c).append('#');
        }
        int n = t.length();
        int[] p = new int[n];
        int center = 0;
        int right = 0;
        for(int i=0;i<n;i++){
            int mirror = 2*center-i;
            if(i<right){
                p[i] = Math.min((right-i),p[mirror]);
            }
            //p[i] = (i<right && (2*left)-i>=0)? Math.min((right-i),p[2*left-i]) :0;
            while(i+p[i]+1<n && i-p[i]-1>=0 && t.charAt(i+p[i]+1)==t.charAt(i-p[i]-1)){
                p[i]++;
            }
            if(i+p[i]>right){
                right = i+p[i];
                center = i;
            }
            //System.out.println("i=" + i + " left=" + left + " right" + right);
            //System.out.println(Arrays.toString(p));
        }
        return p;
    }

    public int countSubstrings(String s){
        int res = 0;
        int[] p = manacher(s);
        for(int t : p){
            res+=(t+1)/2;
        }
        return res;
    }
    // public int countSubstrings(String s) {
    //     int n = s.length();
    //     int[][] dp = new int[n][n];
    //     int res = 0;
        
    //     for(int i=0;i<n;i++){
    //         dp[i][i] = 1;
    //         res++;
    //     }

    //     for(int i=0;i<n-1;i++){
    //         if(s.charAt(i)==s.charAt(i+1)){
    //             dp[i][i+1]=1;
    //             res++;
    //         }
    //     }

    //     for(int k=3;k<=n;k++){
    //         for(int i=0;i<n-k+1;i++){
    //             int j = i+k-1;
    //             if(s.charAt(i)==s.charAt(j) && dp[i+1][j-1]==1){
    //                 dp[i][j]=1;
    //                 res++;
    //             }
    //         }
    //     }
    //     return res;
    // }
}
