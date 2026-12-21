class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length()){
            return "";
        }
        String result = "";
        Map<Character, Integer> freqMap = new HashMap<>();

        for(char c : t.toCharArray()){
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }
        int size = freqMap.size();
        int start = 0;
        int end = 0;
        int min = Integer.MAX_VALUE;
        while(end < s.length()){
            char c = s.charAt(end);
            if(freqMap.containsKey(c)){
                freqMap.put(c, freqMap.get(c) - 1);
                if(freqMap.get(c) == 0){
                    size--;
                }
            }
            end++;
            while(size == 0){
                if(end - start < min){
                    min = Math.min(min, end - start);
                    result = s.substring(start , end);
                }
                char cc = s.charAt(start);
                if(freqMap.containsKey(cc)){
                    freqMap.put(cc, freqMap.get(cc) + 1);
                    if(freqMap.get(cc) > 0){
                        size++;
                    }
                }
                start++;
            }
        }

        return result;
    }
}
