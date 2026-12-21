class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        Map<String, Integer> cache = new HashMap<>();
        return dfs(cache, nums,0,target, 0);
    }

    public int dfs(Map<String, Integer> cache, int[] nums, int sum ,int target, int ind){
        if(nums.length == ind){
            if(target == sum){
                return 1;
            }
            else{
                return 0;
            }
        }

        String key = ind + "-" + sum;
        if(cache.containsKey(key)){
            return cache.get(key);
        }

        cache.put(key, dfs(cache, nums, sum + nums[ind], target, ind + 1) + dfs(cache,nums,sum - nums[ind], target, ind + 1));

        return cache.get(key);
    }
}
