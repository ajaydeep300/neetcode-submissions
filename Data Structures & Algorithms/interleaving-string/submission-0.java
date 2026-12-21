class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        Map<String, Boolean> cache = new HashMap<>();
        return dfs(cache, s1, s2, s3, 0 ,0 , 0);
    }

    public boolean dfs(Map<String, Boolean> cache, String s1, String s2, String s3, int i1, int i2, int i3){
        if(i3 == s3.length()){
            return (i1 == s1.length() && i2 == s2.length());
        }

        String key = i1 + "+" + i2;
        if(cache.containsKey(key)){
            return cache.get(key);
        }

        if(i1 < s1.length() && s1.charAt(i1) == s3.charAt(i3) && dfs(cache, s1,s2,s3, i1+ 1, i2, i3 + 1)){
            return true;
        }
        if(i2 < s2.length() && s2.charAt(i2) == s3.charAt(i3) && dfs(cache, s1, s2, s3 , i1, i2+ 1, i3 + 1)){
            return true;
        }
        cache.put(key, false);

        return false;
    }
}
