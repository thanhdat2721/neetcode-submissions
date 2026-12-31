class Solution {
    public int maxProfit(int[] prices) {
        int min = prices[0];
        int maxProfit = Integer.MIN_VALUE;
        for(int p : prices){
            min = Math.min(p,min);
            maxProfit = Math.max(maxProfit,p-min);
        }
        return maxProfit;
    }
}
