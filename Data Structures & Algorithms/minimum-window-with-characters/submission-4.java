class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length()){
            return "";
        }
        Map<Character, Integer> freqMap = new HashMap<>();
        for(char c : t.toCharArray()){
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }
        String result = "";
        int min = Integer.MAX_VALUE;
        int size = freqMap.size();
        int start = 0;
        int end = 0;
        while(end < s.length()){
            char c = s.charAt(end);
            if(freqMap.containsKey(c)){
                freqMap.put(c, freqMap.get(c) - 1);
                if(freqMap.get(c) == 0){
                    size--;
                }
            }

            while(size == 0){
                if(end - start < min){
                    min = end - start;
                    result = s.substring(start, end + 1);
                }
                char sc = s.charAt(start);
                if(freqMap.containsKey(sc)){
                    freqMap.put(sc, freqMap.get(sc) + 1);
                    if(freqMap.get(sc) > 0){
                        size++;
                    }
                }
                start++;
            }
            end++;
        }


        return result;
    }
}



