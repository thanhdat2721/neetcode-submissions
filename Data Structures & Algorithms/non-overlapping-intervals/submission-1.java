class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        int res = 0;
        int prevEnd = intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            int start = intervals[i][0];
            int end = intervals[i][1];
            if(start>=prevEnd){
                prevEnd = end;
            }else{
                res++;
                prevEnd = Math.min(end,prevEnd);
            }
        }
        return res;
        // Arrays.sort(intervals,(a,b)->a[1]-b[1]);
        // int n = intervals.length;
        // int[] dp = new int[n];

        // for(int i=0;i<n;i++){
        //     dp[i]=1;
        //     for(int j=0;j<i;j++){
        //         if(intervals[j][1]<= intervals[i][0]){
        //             dp[i] = Math.max(dp[i],1+dp[j]);
        //         }
                
        //     }
        // }

        // int maxNonOverlapping = Arrays.stream(dp).max().getAsInt();
        // return n-maxNonOverlapping;
    }
}
