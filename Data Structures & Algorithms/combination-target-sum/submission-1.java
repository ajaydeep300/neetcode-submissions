class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), nums, target, 0);
        return result;
    }

    public void backtrack(List<List<Integer>> result, List<Integer> list, int[] nums, int target, int index){
        if(target < 0){
            return;
        }
        if(target == 0 && !result.contains(list)){
            result.add(new ArrayList<>(list));
            return;
        }
        for(int i = index; i < nums.length; i++){
            list.add(nums[i]);
            backtrack(result,list, nums,target - nums[i], i);
            list.remove(list.size() - 1);

        }
    }
}
