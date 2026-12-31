class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        backtracking(0,res, new ArrayList<>(),candidates,target);
        return res;
    }

    public void backtracking(int start,  List<List<Integer>> res, List<Integer>combination,int[] nums,int remain){
        if(remain<0)return;
        else if(remain==0)res.add(new ArrayList<>(combination));
        else{
            for(int i=start;i<nums.length;i++){
                if(i>start && nums[i]==nums[i-1])continue;
                combination.add(nums[i]);
                backtracking(i+1,res,combination,nums,remain - nums[i]);
                combination.remove(combination.size()-1);
            }
        }
    }
}
