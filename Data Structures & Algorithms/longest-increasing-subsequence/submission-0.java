class Solution {
    public int lengthOfLIS(int[] nums) {
        return dfs(nums,0,-1);
    }

    public int dfs(int[] nums, int i, int j){
        if(i==nums.length)return 0;
        int lis = dfs(nums,i+1,j);
        if(j==-1 || nums[j]<nums[i]){
            lis = Math.max(lis,1+dfs(nums,i+1,i));
        }
        return lis;
    }
}   