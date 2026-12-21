class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ret = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(ret, new ArrayList<>(), candidates, target, 0);

        return ret;
    }

    public void backtrack(List<List<Integer>> ret, List<Integer> list, int[] cand, int target, int index){
        if(target < 0){
            return;
        }
        if(target == 0){
            ret.add(new ArrayList<>(list));
            return;
        }
        
        for(int i = index; i < cand.length; i++){
            if(i > index && cand[i] == cand[i-1]){
                continue;
            }
            list.add(cand[i]);
            backtrack(ret, list, cand, target - cand[i], i +1);
            list.remove(list.size() - 1);
        }
    }
}
