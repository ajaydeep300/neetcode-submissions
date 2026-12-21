class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> set = new HashSet<>();
        List<List<Integer>> result = new ArrayList<>();

        for(int i = 0; i < nums.length; i++){
            int j = nums.length - 1;
            int k = i + 1;
            while(k < j){
                int sum = nums[i] + nums[j] + nums[k];
                if(sum < 0){
                    k++;
                }
                else if(sum > 0){
                    j--;
                }
                else{
                    set.add(Arrays.asList(nums[i], nums[k], nums[j]));
                    k++;
                    j--;
                }
            }
        }
        result.addAll(set);

        return result;
    }
}
