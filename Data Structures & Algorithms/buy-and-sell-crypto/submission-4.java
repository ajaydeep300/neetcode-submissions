class Solution {
    public int maxProfit(int[] prices) {
        if(prices.length == 1){
            return 0;
        }
        int buy = prices[0];
        int profit = 0;
        for(int end = 1; end < prices.length; end++){
            if(prices[end] < buy){
                buy = prices[end];
            }
            else{
                profit = Math.max(profit, prices[end] - buy);
            }
        }

        return profit;
    }
}
