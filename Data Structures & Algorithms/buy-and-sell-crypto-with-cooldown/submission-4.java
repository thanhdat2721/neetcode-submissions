class Solution {
    Map<String,Integer> memo;
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[prices.length+1][2];
        for(int i=n-1;i>=0;i--){
            for(int buying=1;buying>=0;buying--){
                if(buying==1){
                    int buy = dp[i+1][0] - prices[i];
                    int cooldown = dp[i+1][1];
                    dp[i][buying] = Math.max(buy,cooldown);
                }else{
                    int sell = i+2<=n ? dp[i+2][1] + prices[i] :prices[i];
                    int cooldown = dp[i+1][0];
                    dp[i][buying] = Math.max(sell,cooldown); 
                }
            }
        }
        return dp[0][1];
        // memo = new HashMap<>();
        // return dfs(0,true,prices);
    }

    public int dfs(int idx, boolean isBuying, int[] prices){
        if(idx>=prices.length){
            return 0;
        }
        String key = idx +""+isBuying;
        if(memo.containsKey(key)){
            return memo.get(key);
        }
        int cooldown = dfs(idx+1,isBuying,prices);
        if(isBuying){
            int buy = dfs(idx+1,false,prices)-prices[idx];
            memo.put(key,Math.max(buy,cooldown));
        }else{
            int sell = dfs(idx+2,true,prices)+prices[idx];
            memo.put(key,Math.max(sell,cooldown));
            //return Math.max(cooldown,sell);
        }
        return memo.get(key);
    }
}
