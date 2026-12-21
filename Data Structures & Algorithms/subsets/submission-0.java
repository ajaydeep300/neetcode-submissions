class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), nums);
        return result;
    }

    public void backtrack(List<List<Integer>> result, ArrayList<Integer> list, int[] nums){

        result.add(new ArrayList<>(list));

        for(int i = 0; i < nums.length; i++){
            if(list.contains(nums[i])){
               return; 
            }
            list.add(nums[i]);
            backtrack(result, list, nums);
            list.remove(list.size() - 1);

        }
    }
}
