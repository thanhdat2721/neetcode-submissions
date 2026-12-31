class Solution {
    Map<Integer,Integer> memo = new HashMap<>();
    public int dfs(int[] coins, int amount) {
        if(amount == 0){
            return 0;
        }
        if(memo.containsKey(amount)){
            return memo.get(amount);
        }
        int res = (int)1e9;
        for(int i=0;i<coins.length;i++){
            if(amount-coins[i]>=0){
                res = Math.min(res,dfs(coins, amount-coins[i])+1);
            }
        }
        memo.put(amount,res);
        return res;
    }
    public int coinChange(int[] coins, int amount) {
        int count = dfs(coins,amount);
        return (count>=1e9)?-1:count;
    }
}

// [1,5,10] amount

//                     12
//                  /   |  \    
//                 1      5      10
//             /  | \   / | \    / | \
//             1   5 10 1 5  10  1 5  10