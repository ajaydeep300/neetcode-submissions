class Solution {
    public int numDistinct(String s, String t) {
        if(s.length() < t.length() || t.length() == 0){
            return 0;
        }
        Map<String, Integer> cache = new HashMap<>();

        return dfs(cache, s, t, 0 , 0);
    }

    public int dfs(Map<String, Integer> cache,String s, String t, int i , int j){
        if(j == t.length()){
            return 1;
        }
        if(i == s.length()){
            return 0;
        }
        String key = i + "+" + j;
        if(cache.containsKey(key)){
            return cache.get(key);
        }

        if(s.charAt(i) == t.charAt(j)){
            cache.put(key , dfs(cache,s,t,i+1,j+1) + dfs(cache,s,t,i+1,j));
        }
        else{
            cache.put(key, dfs(cache, s,t,i+1, j));
        }

        return cache.get(key);
    }
}
