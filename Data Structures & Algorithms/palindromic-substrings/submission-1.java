class Solution {
    public int countSubstrings(String s) {
        if(s.length() == 1){
            return 1;
        }

        int result = 0;

        for(int i = 0; i < s.length(); i++){
            int count1 = countSubstrings(s,i,i,0);
            int count2 = countSubstrings(s,i,i+1,0);

            result += (count1 + count2);
        }

        return result;
    }

    public int countSubstrings(String s, int left , int right, int count){

        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
            left--;
            right++;
            count++;
        }

        return count;
    }
}
