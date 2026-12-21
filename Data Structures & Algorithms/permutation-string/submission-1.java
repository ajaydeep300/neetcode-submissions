class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()){
            return false;
        }
        Map<Character, Integer> counts1 = new HashMap<>();
        for(char c : s1.toCharArray()){
            counts1.put(c, counts1.getOrDefault(c, 0) + 1);
        }
        int need = counts1.size();

        for(int i = 0; i < s2.length(); i++){
            Map<Character, Integer> counts2 = new HashMap<>();
            int cur = 0;
            for(int j = i; j < s2.length(); j++){
                char c = s2.charAt(j);
                counts2.put(c, counts2.getOrDefault(c, 0) + 1);
                if(counts1.getOrDefault(c, 0) < counts2.get(c)){
                    break;
                }

                if(counts1.get(c) == counts2.get(c)){
                    cur++;
                }

                if(cur == need){
                    return true;
                }
            }
        }
        return false;
    }
}
