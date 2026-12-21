class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0){
            return 0;
        }
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        int maxStreak = 0;
        int element = nums[0];
        for(int num : nums){
            if(!set.contains(num - 1)){
                int streak = 1;
                while(set.contains(num + streak)){
                    streak++;
                }
                maxStreak = Math.max(maxStreak, streak);
            }
        }
        return maxStreak;
    }
}
