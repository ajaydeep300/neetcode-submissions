class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length()){
            return "";
        }
        String result = "";
        Map<Character, Integer> freqMap = new HashMap<>();
        for(int i = 0; i < t.length(); i++){
            freqMap.put(t.charAt(i), freqMap.getOrDefault(t.charAt(i), 0) + 1);
        }

        int size = freqMap.size();
        int min = Integer.MAX_VALUE;
        int left = 0;
        int right = 0;

        while(right < s.length()){
            char c = s.charAt(right);
            if(freqMap.containsKey(c)){
                freqMap.put(c, freqMap.get(c) - 1);
                if(freqMap.get(c) == 0){
                    size--;
                }
            }

            while(size == 0){
                if(right - left < min){
                    min = right - left;
                    result = s.substring(left, right + 1);
                }
                char sc = s.charAt(left);
                if(freqMap.containsKey(sc)){
                    freqMap.put(sc, freqMap.get(sc) + 1);

                    if(freqMap.get(sc) > 0){
                        size++;
                    }
                }
                left++;
            }
            right++;
        }

        return result;
    }
}
