class Solution {
    // public int maxProduct(int[] nums) {
    //     int maxProd = nums[0];
    //     int maxDP = nums[0], minDP = nums[0];

    //     for(int i=1;i<nums.length;i++){
    //         int temp = maxDP;
    //         maxDP = Math.max(nums[i],Math.max(maxDP*nums[i],minDP*nums[i]));
    //         minDP = Math.min(nums[i],Math.min(temp*nums[i],minDP*nums[i]));
    //         maxProd = Math.max(maxProd,maxDP);
    //     }
    //     return maxProd;
    // }
    public int maxProduct(int[] nums) {
        int res = nums[0];
        int prefix = 0;
        int suffix = 0;
        for(int i=0;i<nums.length;i++){
            prefix = nums[i] * (prefix==0?1:prefix);
            suffix = nums[nums.length-i-1] * (suffix==0?1:suffix);
            res = Math.max(res,Math.max(prefix,suffix));
        }
        return res;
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