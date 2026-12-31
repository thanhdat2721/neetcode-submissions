class Solution {
    Map<String,Integer> memo = new HashMap<>();
    public int change(int amount, int[] coins) {
        return dfs(0,coins,amount);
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
