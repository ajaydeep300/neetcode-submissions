class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s2.length() < s1.length()){
            return false;
        }
        char[] arr = s1.toCharArray();
        Arrays.sort(arr);
        String anagram = new String(arr);
        int start = 0;
        int end = s1.length() - 1;
        while(end < s2.length()){
            char[] sortString = s2.substring(start, end + 1).toCharArray();
            Arrays.sort(sortString);
            String sortedStr = new String(sortString);
            System.out.println(sortedStr);
            if(anagram.equals(sortedStr)){
                return true;
            }
            end++;
            start++;
        }
        return false;
    }
}
