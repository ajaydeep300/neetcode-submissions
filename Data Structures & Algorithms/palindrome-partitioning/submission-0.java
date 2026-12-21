class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), s, 0);
        return result;
    }

    public void backtrack(List<List<String>> result, List<String> list, String s, int ind){
        if(ind >= s.length()){
            result.add(new ArrayList<>(list));
            return;
        }
        for(int i = ind; i < s.length(); i++){
            if(isPalindrome(s,ind, i)){
                list.add(s.substring(ind, i+1));
                backtrack(result, list, s, i + 1);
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
