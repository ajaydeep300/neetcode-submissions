class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length()){
            return "";
        }

        Map<Character, Integer> freq = new HashMap<>();
        for(char c : t.toCharArray()){
            freq.put(c , freq.getOrDefault(c, 0) + 1);
        }

        int total = freq.size();
        int min = Integer.MAX_VALUE;
        int left = 0;
        int right = 0;
        String ret = "";

        while(right < s.length()){
            char c = s.charAt(right);
            if(freq.containsKey(c)){
                freq.put(c, freq.get(c) - 1);
                if(freq.get(c) == 0){
                    total--;
                }
            }

            while(total == 0){
                if(right - left < min){
                    min = right - left;
                    ret = s.substring(left, right + 1);
                }
                char cc = s.charAt(left);
                if(freq.containsKey(cc)){
                    freq.put(cc, freq.get(cc) + 1);
                    if(freq.get(cc) > 0){
                        total++;
                    }
                }
                left++;
            }
            
            right++;
        }

        return ret;
    }
}
