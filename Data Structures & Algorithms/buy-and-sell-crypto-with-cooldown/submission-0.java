class Solution {
    public int maxProfit(int[] prices) {
        Map<String, Integer> cache = new HashMap<>();
        return dfs(cache, 0, true, prices);
    }

    public int dfs(Map<String, Integer> cache, int ind, boolean buyOrSell, int[] prices){
        if(ind >= prices.length){
            return 0;
        }
        String key = ind + "-" + buyOrSell;

        if(cache.containsKey(key)){
            return cache.get(key);
        }

        int cooldown = dfs(cache, ind + 1, buyOrSell, prices);

        if(buyOrSell == true){
            int buy = dfs(cache, ind + 1, false, prices) - prices[ind];
            cache.put(key, Math.max(cooldown, buy));
        }else{
            int sell = dfs(cache, ind + 2, true, prices) + prices[ind];
            cache.put(key, Math.max(cooldown, sell));
        }

        return cache.get(key);
    }
}
