class Solution {
    int[] dp;
    public int rob(int[] nums) {
        dp = new int[nums.length];
        Arrays.fill(dp,-1);
        return dfs(0,nums);
    }

    public int dfs(int i, int[] nums){
        if(i>nums.length-1){
            return 0;
        }
        if(dp[i]!=-1)return dp[i];
        int ifRobThisHouse = dfs(i+2,nums)+nums[i];
        int ifNotRobThisHouse = dfs(i+1,nums);
        return dp[i] = Math.max(ifRobThisHouse,ifNotRobThisHouse);
    }
}
