class Solution {
    public int rob(int[] nums) {
        if(nums.length == 1){
            return nums[0];
        }

        int max1 = houseRob(nums,0, nums.length - 2);
        int max2 = houseRob(nums, 1, nums.length - 1);

        return Math.max(max1, max2);
    }

    public int houseRob(int[] nums, int start, int end){
        int max = 0;
        int prevMax = 0;
        for(int i = start; i <= end; i++){
            int temp = max;
            max = Math.max(max, nums[i] + prevMax);
            prevMax = temp;
        }

        return max;
    }
}
