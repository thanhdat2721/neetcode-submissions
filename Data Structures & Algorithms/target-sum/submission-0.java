class Solution {
    Map<String,Integer> memo = new HashMap<>();
    public int findTargetSumWays(int[] nums, int target) {
        return dfs(0,nums,target,0);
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
