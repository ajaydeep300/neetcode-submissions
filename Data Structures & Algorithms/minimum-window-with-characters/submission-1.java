class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length()){
            return "";
        }
        Map<Character, Integer> freq = new HashMap<>();
        for(char c : t.toCharArray()){
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        String ret = "";
        int minLen = Integer.MAX_VALUE;
        int start = 0;
        int end = 0;
        int size = freq.size();
        while(end < s.length()){
            char ch = s.charAt(end);
            if(freq.containsKey(ch)){
                freq.put(ch, freq.get(ch) - 1);
                if(freq.get(ch) == 0){
                    size--;
                }
            }
            end++;
            while(size == 0){
                char c = s.charAt(start);
                if(freq.containsKey(c)){
                    freq.put(c, freq.get(c) + 1);
                    if(freq.get(c) > 0){
                        size++;
                    }
                }
                if(end - start < minLen){
                    minLen = end - start;
                    ret = s.substring(start, end);
                }
                start++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : ret;
    }
}

