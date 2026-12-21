class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() <= 1){
            return s.length();
        }
        int start = 0;
        int end = 0;
        int max = 0;
        Set<Character> set = new HashSet<>();
        while(end < s.length()){
            if(!set.contains(s.charAt(end))){
                set.add(s.charAt(end));
                end++;
            }
            else{
                max = Math.max(max, end - start);
                set.remove(s.charAt(start));
                start++;
            }
        }
        max = Math.max(max, end - start);

        return max;
    }
}
