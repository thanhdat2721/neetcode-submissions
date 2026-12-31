class Solution {
    Integer[][] memo;
    public int lengthOfLIS(int[] nums) {
        memo = new Integer[nums.length][nums.length+1];
        int[] dp = new int[nums.length];
        Arrays.fill(dp,1);
        int res = 1;
        for(int i=nums.length-2;i>=0;i--){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]<nums[j])dp[i] = Math.max(dp[i],1+dp[j]);
            }
            res = Math.max(res,dp[i]);
        }
        return res;
        //return dfs(nums,0,-1);
    }

    public int dfs(int[] nums, int i, int j){
        if(i==nums.length)return 0;
        if(memo[i][j+1]!=null){
            return memo[i][j+1];
        }
        int lis = dfs(nums,i+1,j);
        if(j==-1 || nums[j]<nums[i]){
            lis = Math.max(lis,1+dfs(nums,i+1,i));
        }
        return memo[i][j+1] = lis;
    }
} 