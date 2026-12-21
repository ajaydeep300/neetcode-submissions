class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ret = new ArrayList<>();
        backtrack(ret, new ArrayList<>(), s, 0);
        return ret;

    }

    public void backtrack(List<List<String>> ret, List<String> list, String s, int ind){

        if(ind >= s.length()){
            ret.add(new ArrayList<>(list));
            return;
        }

        for(int i = ind; i < s.length(); i++){
            if(isPalindrome(s, ind, i)){
                list.add(s.substring(ind, i+ 1));
                backtrack(ret, list, s, i + 1);
                list.remove(list.size() - 1);
            }
        }
    }

    public boolean isPalindrome(String s, int left, int right){
        while(left < right){
            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
