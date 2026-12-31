class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        backtracking(nums,res,new ArrayList<>());
        return res;
    }

    public void backtracking(int[] nums,List<List<Integer>> res, List<Integer>permutation){
        if(permutation.size()==nums.length){
            res.add(new ArrayList<>(permutation));
        }

        for(int i=0;i<nums.length;i++){
            if(permutation.contains(nums[i]))continue;
            permutation.add(nums[i]);
            backtracking(nums,res,permutation);
            permutation.remove(permutation.size()-1);
        }
    }
}   
