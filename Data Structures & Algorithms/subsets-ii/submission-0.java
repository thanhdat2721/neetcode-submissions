class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        backtracking(nums,res,new ArrayList<>(),0);
        return res;
    }

    public void backtracking(int[] nums,List<List<Integer>> res, List<Integer>subset, int index){

        res.add(new ArrayList<>(subset));

        for(int i=index;i<nums.length;i++){
            if(i>index && nums[i]==nums[i-1])continue;
            subset.add(nums[i]);
            backtracking(nums,res,subset,i+1);
            subset.remove(subset.size()-1);
        }

    }
}
