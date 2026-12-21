class Solution {
    public int[] productExceptSelf(int[] nums) {
        int max = 1; 
        int zeroes = 0;
        for(int i = 0 ; i < nums.length;i++){
            if(nums[i] == 0){
                zeroes++;
            }else{
                max *= nums[i];
            }
        }

        if(zeroes > 1){
            return new int[nums.length];
        }
        int[] ret = new int[nums.length];
        for(int i = 0 ; i < nums.length; i++){
            if(zeroes > 0){
                ret[i] = (nums[i] == 0) ? max : 0;
            }
            else{
                ret[i] = max / nums[i];
            }
        }
        return ret;
    }
}  
