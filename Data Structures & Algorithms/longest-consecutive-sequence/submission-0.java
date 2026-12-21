class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int i : nums){
            set.add(i);
        }
        int ans = 0;

        for(int i = 0; i < nums.length; i++){
            if(!set.contains(nums[i] - 1)){
                int len = 1;
                while(set.contains(nums[i] + len)){
                    len++;
                }
                ans = Math.max(len,ans);
            }
        }
        return ans;
    }
}
