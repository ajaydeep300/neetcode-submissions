class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ret = new ArrayList<>();
        backtrack(ret, new ArrayList<>(), nums, target, 0);

        return ret;
    }

    public void backtrack(List<List<Integer>> ret, List<Integer> list, int[] nums, int target, int idx){
        if(target < 0){
            return;
        }
        if(target == 0 && !ret.contains(list)){
            ret.add(new ArrayList<>(list));
            return;
        }

        for(int i = idx; i < nums.length; i++){
            list.add(nums[i]);
            backtrack(ret,list,nums,target - nums[i], i);
            list.remove(list.size() - 1);
        }
    }
}
