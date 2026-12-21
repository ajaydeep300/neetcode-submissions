class Solution {
    public int maxProduct(int[] nums) {
        // kadane's
        /*
        int result = 0;
        int curMax = 1;
        int curMin = 1;

        for(int i = 0; i < nums.length; i++){
            int temp = curMax * nums[i];
            curMax = Math.max(nums[i], Math.max(curMax * nums[i], curMin * nums[i]));
            curMin = Math.max(nums[i], Math.min(curMin * nums[i], temp));

            result = Math.max(curMax, result);
        }

        return result;

        */

        //prefix suffix makes more sense to understand

        int result = nums[0];
        int prefix = 0;
        int suffix = 0;

        for(int i = 0; i < nums.length; i++){
            prefix = nums[i] * ((prefix == 0) ? 1 : prefix);
            suffix = nums[nums.length - 1 - i] * ((suffix == 0) ? 1 : suffix);

            result = Math.max(result, Math.max(suffix, prefix));
        }

        return result;

    }
}
