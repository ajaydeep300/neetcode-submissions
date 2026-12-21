class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ret = new ArrayList<>();
        backtrack(ret, "", 0 , 0 , n);

        return ret;
    }

    public void backtrack(List<String> ret,String sb, int left, int right, int n){

        if(sb.length() == 2*n){
            ret.add(new String(sb));
            return;
        }

        if(left < n){
            backtrack(ret, sb + "(", left + 1, right, n);
        }
        if(right < left){
            backtrack(ret, sb + ")" , left, right + 1, n);
        }
    }
}
