class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        if(s1.length() + s2.length() != s3.length()){
            return false;
        }

        boolean[][] dp = new boolean[s1.length() + 1][s2.length() + 1];
        int m = s1.length();
        int n = s2.length();
        
        dp[m][n] = true;

        for (int i = m - 1; i >= 0; i--) {
            dp[i][n] = s1.charAt(i) == s3.charAt(i + n) && dp[i + 1][n];
        }


        for (int j = n - 1; j >= 0; j--) {
            dp[m][j] = s2.charAt(j) == s3.charAt(m + j) && dp[m][j + 1];
        }

        for(int i = m - 1; i >= 0; i--){
            for(int j = n -1; j >= 0; j--){           
                if(i < s1.length() && s1.charAt(i) == s3.charAt(i + j) && dp[i + 1][j]){
                    dp[i][j] = true;
                }
                if(j < s2.length() && s2.charAt(j) == s3.charAt(i + j) && dp[i][j + 1]){
                    dp[i][j] = true;
                }             
            }
        }
        return dp[0][0];
    }
}
