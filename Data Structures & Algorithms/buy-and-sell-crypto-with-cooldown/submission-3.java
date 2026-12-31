class Solution {
    Map<String,Integer> memo;
    public int maxProfit(int[] prices) {
        memo = new HashMap<>();
        return dfs(0,true,prices);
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
