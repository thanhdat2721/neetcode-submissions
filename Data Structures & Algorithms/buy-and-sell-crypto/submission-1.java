class Solution {
    public int maxProfit(int[] prices) {
        int res = 0;

        // for(int i=0;i<prices.length;i++){
        //     for(int j=i+1;j<prices.length;j++){
        //         res = Math.max(res,prices[j]-prices[i]);
        //     }
        // }

        int l = 0, r=1;
        while(r<prices.length){
            if(prices[l]<prices[r]){
                int profit = prices[r] - prices[l];
                res = Math.max(res,profit);
            }else l=r;
            r++;
        }
        return res;
    }
}
