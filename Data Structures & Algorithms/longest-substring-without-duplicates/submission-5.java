class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() <= 1){
            return s.length();
        }
        int start = 0;
        int end = 0;
        int max = 0;
        Set<Character> visit = new HashSet<>();
        while(end < s.length()){
            if(!visit.contains(s.charAt(end))){
                visit.add(s.charAt(end));
                end++;
            }
            else{
                max = Math.max(max, end - start);
                visit.remove(s.charAt(start));
                start++;
            }
            System.out.println(start);
            System.out.println(end);
        }
        max = Math.max(end - start, max);

        return max;
    }
}
