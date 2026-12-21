class Solution {
    public int lengthOfLongestSubstring(String s) {
        int start = 0;
        int end = 0;
        Set<Character> set = new HashSet<>();
        int maxLen = 0;
        while(end < s.length()){
            if(!set.contains(s.charAt(end))){
                set.add(s.charAt(end));
                end++;
            }else{
                maxLen = Math.max(maxLen, end - start);
                set.remove(s.charAt(start));
                start++;
            }
        }
        maxLen = Math.max(maxLen, end - start);
        return maxLen;
    }
}
