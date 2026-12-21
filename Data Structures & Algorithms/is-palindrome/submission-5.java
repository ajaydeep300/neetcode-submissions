class Solution {
    public boolean isPalindrome(String s) {
        int start = 0;
        int end = s.length() - 1;
        while(start <= end){
            char one = s.charAt(start);
            char two = s.charAt(end);
            if(!Character.isLetterOrDigit(one)){
                start++;
                continue;
            }
            if(!Character.isLetterOrDigit(two)){
                end--;
                continue;
            }
            if(Character.toLowerCase(one) != Character.toLowerCase(two)){
                return false;
            }

            start++;
            end--;
        }

        return true;
    }
}
