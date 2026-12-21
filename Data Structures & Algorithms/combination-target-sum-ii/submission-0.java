class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(result, new ArrayList<>(), candidates, target, 0);
        return result;
    }

    public void backtrack(List<List<Integer>> result, List<Integer> list, int[] candidates, int target, int index){
        if(target < 0){
            return;
        }
        if(target == 0){
            result.add(new ArrayList<>(list));
            return;
        }

        for(int i = index; i < candidates.length; i++){
            if(i > index && candidates[i] == candidates[i-1]){
                continue;
            }
            list.add(candidates[i]);
            backtrack(result,list,candidates,target - candidates[i],i + 1);
            list.remove(list.size() - 1);
        }
    }
}
