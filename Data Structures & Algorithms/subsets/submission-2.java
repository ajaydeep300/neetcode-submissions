class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ret = new ArrayList<>();
        backtrack(ret, new ArrayList<>(), nums, 0);

        return ret;
    }

    public void backtrack(List<List<Integer>> ret, List<Integer> list, int[] nums, int index){

        ret.add(new ArrayList<>(list));

        for(int i = index; i < nums.length; i++){
            list.add(nums[i]);
            backtrack(ret, list, nums, i + 1);
            list.remove(list.size() - 1);
        }
    }
}
