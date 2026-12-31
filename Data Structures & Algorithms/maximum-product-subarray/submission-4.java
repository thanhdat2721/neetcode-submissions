class Solution {
    public int maxProduct(int[] nums) {
        int maxProd = nums[0];
        int maxDP = nums[0], minDP = nums[0];

        for(int i=1;i<nums.length;i++){
            int temp = maxDP;
            maxDP = Math.max(nums[i],Math.max(maxDP*nums[i],minDP*nums[i]));
            minDP = Math.min(nums[i],Math.min(temp*nums[i],minDP*nums[i]));
            maxProd = Math.max(maxProd,maxDP);
        }
        return maxProd;
    }
    
}
//         [1,2,-3,4]
//     /       /    \     \
//     1      2    -3     4  
//   /        |     |  
//  2         -3     4
//  |          |
//  -3         4
//  |
//  4