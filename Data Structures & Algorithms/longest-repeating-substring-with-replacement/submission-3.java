class Solution {
    public int characterReplacement(String s, int k) {
        int start = 0;
        int end = 0;
        int maxFreq = 0;
        int longest = 0;
        Map<Character, Integer> freqMap = new HashMap<>();
        while(end < s.length()){
            char c = s.charAt(end);
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
            maxFreq = Math.max(maxFreq, freqMap.get(c));
            end++;
            while((end - start) - maxFreq > k){
                freqMap.put(s.charAt(start), freqMap.get(s.charAt(start)) - 1);
                start++;
            }

            longest = Math.max(longest, end - start);
        }

        return longest;
    }
}
