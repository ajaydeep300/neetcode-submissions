class Solution {
    public int lengthOfLongestSubstring(String s) {
        int start = 0;
        int end = 1;
        if(s.length() == 0){
            return 0;
        }
        if(s.length() == 1){
            return 1;
        }
        int maxlen = 0;
        while(end < s.length()){
            char a = s.charAt(end);
            if(s.substring(start,end).indexOf(a) == -1){
                maxlen = Math.max(maxlen, end-start);
                end++;
            }else{
                start++;
            }
        }
        return maxlen + 1;
    }
}
