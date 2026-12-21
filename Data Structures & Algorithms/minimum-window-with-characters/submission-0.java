class Solution {
    public String minWindow(String s, String t) {
        if(s.length() < t.length()){
            return "";
        }
        Map<Character,Integer> freq = new HashMap<>();
        for(int i = 0; i < t.length(); i++){
            freq.put(t.charAt(i), freq.getOrDefault(t.charAt(i), 0) + 1);
        }
        int l = 0;
        int r = 0;
        int size = freq.size();
        int min = Integer.MAX_VALUE;
        String ans = "";
        while(r < s.length()){
            if(freq.containsKey(s.charAt(r))){
                freq.put(s.charAt(r), freq.get(s.charAt(r)) - 1);
                if(freq.get(s.charAt(r)) == 0){
                    size--;
                }
            }
            r++;

            while(size == 0){
                char a = s.charAt(l);
                if(freq.containsKey(a)){
                    freq.put(a,freq.get(a) + 1);
                    if(freq.get(a) > 0){
                        size++;
                    }
                }

                if(r - l < min){
                    min = (r-l);
                    ans = s.substring(l,r);
                }
                l++;
            }
        }

        return ans;
    }
}
