class Solution {
    int[][] memo;
    public int maxSubArray(int[] nums) {
        // memo = new int[nums.length][2];
        // for(int[] row : memo){
        //     Arrays.fill(row,Integer.MIN_VALUE);
        // }
        // return dfs(nums,0,false);
        int maxSum = nums[0];
        int currSum = 0;

        for(int num : nums){
            if(currSum<0){
                currSum = 0;
            }
            currSum+=num;
            maxSum = Math.max(currSum,maxSum);
        }
        return maxSum;
    }

    public int dfs(int[] nums, int i, boolean flag){
        if(i==nums.length){
            return flag?0:(int)-1e6;
        }
        int f = flag ? 0 : 1;
        if(memo[i][f]!=Integer.MIN_VALUE){
            return memo[i][f];
        }
        if(flag){
            return memo[i][f] = Math.max(0,nums[i] + dfs(nums,i+1,true));
        }
        return memo[i][f] = Math.max( dfs(nums,i+1,false),nums[i] + dfs(nums,i+1,true));
    }
}
