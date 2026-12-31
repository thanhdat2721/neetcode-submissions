class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
         List<List<Integer>> res = new ArrayList<>();
         backtracking(0,res, new ArrayList<>(),nums,target);
         return res;
    }

    public void backtracking(int start,  List<List<Integer>> res, List<Integer>combination,int[] nums,int remain){
        if(remain<0)return;
        else if(remain==0)res.add(new ArrayList<>(combination));
        else{
            for(int i=start;i<nums.length;i++){
                combination.add(nums[i]);
                backtracking(i,res,combination,nums,remain - nums[i]);
                combination.remove(combination.size()-1);
            }
        }
    }
}
