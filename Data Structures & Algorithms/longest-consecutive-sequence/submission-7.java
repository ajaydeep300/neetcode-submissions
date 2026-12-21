class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0){
            return 0;
        }
        Set<Integer> numbs = new HashSet<>();
        for(int num : nums){
            numbs.add(num);
        }
        int ret = 0;
        for(int i = 0; i < nums.length; i++){
            if(!numbs.contains(nums[i] - 1)){
                int streak = 1;
                while(numbs.contains(nums[i] + streak)){
                    streak++;
                }

                ret = Math.max(ret, streak);
            }
        }
        return ret;
    }
}
