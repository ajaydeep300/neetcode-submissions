class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int right = 0;
        Map<Character, Integer> freq = new HashMap<>();
        
        int maxfreq = Integer.MIN_VALUE;
        int result = 0;

        while(right < s.length()){
            freq.put(s.charAt(right), freq.getOrDefault(s.charAt(right) , 0) + 1);
            maxfreq = Math.max(maxfreq, freq.get(s.charAt(right)));
            right++;
            while((right - left) - maxfreq > k){
                freq.put(s.charAt(left), freq.get(s.charAt(left)) - 1);
                left++;
            }

            result = Math.max(result, right - left);
        }

        return result;
    }
}
