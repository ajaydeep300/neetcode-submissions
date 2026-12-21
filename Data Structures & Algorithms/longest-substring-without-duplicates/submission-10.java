class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() == 0){
            return 0;
        }
        Set<Character> set = new HashSet<>();
        int start = 0;
        int end = 0;
        int len = 0;
        while(end < s.length()){
            if(!set.contains(s.charAt(end))){
                set.add(s.charAt(end));
                end++;
            }
            else{
                len = Math.max(len, end - start);
                set.remove(s.charAt(start));
                start++;

            }
        }

        len = Math.max(len, end - start);

        return len;

    }
}
