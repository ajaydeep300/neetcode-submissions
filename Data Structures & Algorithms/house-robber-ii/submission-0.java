class Solution {
    public int rob(int[] nums) {
        if(nums.length == 1){
            return nums[0];
        }

        int m1 = recurse(nums,0,nums.length - 2);
        int m2 = recurse(nums,1,nums.length-1);

        return Math.max(m1,m2);
    }

    public int recurse(int[] nums, int start , int end){
        if(nums.length == 1){
            return nums[0];
        }
        int prevMax = 0;
        int max = 0;
        for(int i = start; i <= end; i++){
            int temp = max;
            max = Math.max(max, nums[i] + prevMax);
            prevMax = temp;
        }

        return max;
    }
}
