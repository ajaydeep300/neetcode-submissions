class Solution {
    public int characterReplacement(String s, int k) {
        int start = 0;
        int end  = 0;
        int result = Integer.MIN_VALUE;
        int maxfreq = 0;
        Map<Character, Integer> map = new HashMap<>();
        while(end < s.length()){
            map.put(s.charAt(end), map.getOrDefault(s.charAt(end), 0) + 1);
            maxfreq = Math.max(maxfreq, map.get(s.charAt(end)));
            end++;

            while((end - start) - maxfreq > k){
                map.put(s.charAt(start), map.get(s.charAt(start)) - 1);
                start++;
            }

            result = Math.max(result, end - start);
        }

        return result;
    }
}
