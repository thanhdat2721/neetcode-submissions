class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] newNums = new int[n+2];
        newNums[0] = newNums[n+1]=1;
        for(int i=0;i<n;i++){
            newNums[i+1] = nums[i];
        }
        int[][] dp = new int[newNums.length][newNums.length];
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= n; j++) {
                dp[i][j] = -1;
            }
        }
        return dfs(newNums,1,newNums.length-2,dp);
    }

    public int dfs(int[] nums, int l, int r, int[][] dp){
        if(l>r){return 0;}
        if(dp[l][r]!=-1){
            return dp[l][r];
        }
        dp[l][r]=0;
        for(int i=l;i<=r;i++){
            int coins = nums[l-1] * nums[i] * nums[r+1];
            coins+= dfs(nums,l,i-1,dp) + dfs(nums,i+1,r,dp);
            dp[l][r] = Math.max(dp[l][r],coins);
        }
        return dp[l][r];
    }

    public int dfs1(int[] nums){
        if(nums.length==2){
            return 0;
        }
        int maxCoin = 0;
        for(int i=1;i<nums.length-1;i++){
            int coins = nums[i-1] * nums[i] * nums[i+1];
            int[] newNums = new int[nums.length-1];
            for(int j=0,k=0;j<nums.length;j++){
                if(i!=j){
                    newNums[k++] = nums[j];
                }
            }
            coins+=dfs1(newNums);
            maxCoin = Math.max(maxCoin,coins);
        }
        return maxCoin;
    }
}
