class Solution {
    Map<String,Integer> memo = new HashMap<>();
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int[] dp = new int[amount+1];

        dp[0]=1;
        for(int coin : coins){
            for(int j=coin;j<=amount;j++){
                dp[j]+=dp[j-coin];
            }
        }
        return dp[amount];
        // int[][] dp = new int[n+1][amount+1];
        // for(int i=0;i<=n;i++){
        //     dp[i][0]=1;
        // }

        // for(int i=1;i<=n;i++){
        //     for(int j=0;j<=amount;j++){
        //         dp[i][j] = dp[i-1][j];
        //         if(j>=coins[i-1]){
        //             dp[i][j]+=dp[i][j-coins[i-1]];
        //         }
        //     }
        // }
        // return dp[n][amount];
        //return dfs(0,coins,amount);
    }

    public int dfs(int idx, int[] coins, int target){
        if(idx>=coins.length){
            return 0;
        }
        if(target==0)return 1;

        if(target<0){
            return 0;
        }
        String key = idx + "" +target;
        if(memo.containsKey(key)){
            return memo.get(key);
        }
        int res = 0;
        for(int i=idx;i<coins.length;i++){
            res+= dfs(i,coins,target-coins[i]);
        }
        memo.put(key,res);
        return res;
    }
}
