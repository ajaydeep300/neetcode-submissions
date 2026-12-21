class Solution {
    public int countSubstrings(String s) {
        int ret = 0;
        if(s.length() < 1){
            return 0;
        }
        for(int i = 0; i < s.length(); i++){
            int count1 = expandFromMiddle(s,i,i,0);
            int count2 = expandFromMiddle(s,i,i+1,0);
            ret += (count1+count2);
        }
        return ret;
        
    }
    public int expandFromMiddle(String s, int left, int right, int count){
        if( left > right || s == null){
            return 0;
        }
        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
            left--;
            right++;
            count++;
        }
        return count;
    }
}
