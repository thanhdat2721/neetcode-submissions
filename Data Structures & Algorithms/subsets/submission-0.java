class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();

        backtracking(nums, res, new ArrayList<>(),0);
        return res;
    }

    public void backtracking(int[] nums,List<List<Integer>> res, List<Integer>subset, int index){
        if(index>= nums.length){
            res.add(new ArrayList<>(subset));
            return;
        }
        subset.add(nums[index]);
        backtracking(nums,res,subset,index+1);
        subset.remove(subset.size()-1);
        backtracking(nums,res,subset,index+1);
    }
}
