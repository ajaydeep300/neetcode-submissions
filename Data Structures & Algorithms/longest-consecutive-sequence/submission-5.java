class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length <= 1){
            return nums.length;
        }
        Set<Integer> numbs = new HashSet<>();

        for(int num : nums){
            numbs.add(num);
        }
        int max = 0;
        
        for(int i = 0; i < nums.length; i++){
            if(!numbs.contains(nums[i] - 1)){
                int streak = 1;
                while(numbs.contains(nums[i] + streak)){
                    streak++;
                }
                max = Math.max(max, streak);
            }
        }

        return max;
    }
}
