class Solution {
    public boolean hasDuplicate(int[] nums) {
        /*
            [1,2,3,3] -> true
            [1,2,3,4] -> false
            [1] -> false
        */

        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            if(set.contains(num)){
                return true;
            }
            set.add(num);
        }

        return false;
    }
}