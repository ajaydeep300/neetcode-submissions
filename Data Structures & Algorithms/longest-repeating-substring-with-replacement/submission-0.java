class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> hash = new HashMap<>();
        int maxfreq = 0;
        int left = 0;
        int ans = 0;
        for(int right  = 0; right < s.length(); right++){
            char x = s.charAt(right);
            hash.put(x,hash.getOrDefault(x,0)+ 1);
            maxfreq = Math.max(maxfreq,hash.get(x));

            while((right - left + 1) - maxfreq > k){
                hash.put(s.charAt(left),hash.get(s.charAt(left)) - 1);
                left++;
            }
            ans = Math.max(ans, right - left + 1);
        }
        return ans;
    }
}
