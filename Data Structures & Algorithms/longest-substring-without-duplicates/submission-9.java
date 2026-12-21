class Solution {
    public int lengthOfLongestSubstring(String s) {
        int result = 0;
        Set<Character> set = new HashSet<>();
        int left = 0;
        int right = 0;
        while(right < s.length()){
            if(set.contains(s.charAt(right))){
                result = Math.max(result, right - left);
                set.remove(s.charAt(left));
                left++;
            }
            else{
                set.add(s.charAt(right));
                right++;
            }
        }

        result = Math.max(result, right - left);

        return result;
    }
}
