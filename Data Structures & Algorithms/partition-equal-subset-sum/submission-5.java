class Solution {
    Boolean[][] memo;
    public boolean canPartition(int[] nums) {
        int n = nums.length;
       
        int sum = 0;
        for(int num : nums){
            sum+=num;
        }
        if(sum%2!=0)return false;
        int target = sum/2;
        Set<Integer> dp = new HashSet<>();
        dp.add(0);
        for(int i=n-1;i>=0;i--){
            Set<Integer> nextDp = new HashSet<>();
            for(int t : dp){
                if(nums[i]+t==target){
                    return true;
                }
                nextDp.add(nums[i]+t);
                nextDp.add(t);
            }
            dp = nextDp;
        }
        return false;
        // boolean[][] dp = new boolean[n+1][target+1];
        // for(int i=0;i<=n;i++){
        //     dp[i][0] = true;
        // }

        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=target;j++){
        //         if(nums[i-1]<= j){
        //             dp[i][j] = dp[i-1][j] || dp[i-1][j-nums[i-1]];
        //         }
        //         else{
        //             dp[i][j] = dp[i-1][j];
        //         }
        //     }
        // }
        // return dp[n][target];
        // memo = new Boolean[n][target+1];
        // return dfs(nums,target,0);
    }
    
    public boolean dfs(int[] nums, int target, int i){
        if(i==nums.length){
            return target==0;
        }
        if(target<0){
            return false;
        }
        if(memo[i][target]!=null){
            return memo[i][target];
        }

        memo[i][target] = dfs(nums, target,i+1) || 
                            dfs(nums,target-nums[i],i+1);
        return memo[i][target];
    }   
}

//      ""    1    2    3      4
// 0    T
// 1    T
// 2    T
// 3    T
// 4    T
// 5    T
