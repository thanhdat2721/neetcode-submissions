class Solution {
    Map<String,Integer> memo = new HashMap<>();
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        
        int sum = 0;
        for(int num : nums){
            sum+=num;
        }
        if((sum+target)%2!=0 || sum<Math.abs(target)){
            return 0;
        }
        int s1 = (sum+target)/2;

        // int[][] dp = new int[n+1][s1+1];
        // for(int i=0;i<=n;i++){
        //     dp[i][0]=1;
        // }
        int[] dp = new int[s1+1];
        dp[0]=1;
        for(int num : nums){
            for(int j=s1;j>=num;j--){
                dp[j]+=dp[j-num];
            }
        }
        return dp[s1];
        // for(int i=1;i<=n;i++){
        //     for(int j=0;j<=s1;j++){
        //         if(j>=nums[i-1]){
        //             dp[i][j] =dp[i-1][j] + dp[i-1][j-nums[i-1]];
        //         }else{
        //              dp[i][j] =dp[i-1][j];
        //         }
        //     }
        // }
        // return dp[n][s1];
        //return dfs(0,nums,target,0);
    }
    public int dfs(int idx, int[] nums, int target,int count){
        if(idx==nums.length){
            return count==target?1:0;
        }
        String key = idx + "" + count;
        if(memo.containsKey(key)){
            return memo.get(key);
        }
        int res = 0;
        
        res += dfs(idx+1,nums,target,count+nums[idx]);
        res += dfs(idx+1,nums,target,count-nums[idx]);
        memo.put(key,res);
        return res;
    }
}
