class Solution {
    public int maxProfit(int[] prices) {
        int buy = prices[0];
        int ret = 0;
        for(int end = 1; end < prices.length; end++){
            if(prices[end] < buy){
                buy = prices[end];
            }
            else{
                ret = Math.max(ret, prices[end] - buy);
            }
        }

        return ret;
    }
}
