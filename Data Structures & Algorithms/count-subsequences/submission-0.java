class Solution {
    public int numDistinct(String s, String t) {
        if(s.length() < t.length() || t.length() == 0){
            return 0;
        }

        return dfs(s, t, 0 , 0);
    }

    public int dfs(String s, String t, int i , int j){
        if(j == t.length()){
            return 1;
        }
        if(i == s.length()){
            return 0;
        }

        if(s.charAt(i) == t.charAt(j)){
            return dfs(s,t,i+1,j+1) + dfs(s,t,i+1,j);
        }
        else{
            return dfs(s,t,i+1, j);
        }
    }
}
