class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> comb = new ArrayList<>();
        backtrack(comb,0,0,"", n);
        return comb;
    }

    public void backtrack(List<String> comb, int left, int right, String sb, int n){
        if(n*2 == sb.length()){
            comb.add(sb);
            return;
        }
        if(left < n){
            backtrack(comb, left+ 1, right, sb + "(", n);
        }
        if(right < left){
            backtrack(comb, left, right + 1, sb + ")", n);
        }

    }
}
