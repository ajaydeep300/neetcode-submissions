class Solution {
    /*

        a,ab,aba,abab,abad
        b,ba,bab,babd
        a,ab,abd
        b,bd
        d



        a,b,a,b,d



    */
    public String longestPalindrome(String s) {
        if(s.length() == 1){
            return s;
        }

        int end = 0;
        int start = 0;
        for(int i = 0; i < s.length(); i++){
            int lenOdd = checkPalindromeLength(s,i,i);
            int lenEven = checkPalindromeLength(s,i,i+1);

            int maxLen = Math.max(lenOdd, lenEven);

            if(maxLen > end - start){
                start = i - ((maxLen - 1) / 2);
                end = i + (maxLen / 2);
            }
        }

        return s.substring(start, end + 1);
    }

    public int checkPalindromeLength(String s, int left , int right){
        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
            left--;
            right++;
        }

        return right - left - 1;
    }
}
