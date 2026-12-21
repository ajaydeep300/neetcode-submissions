class Solution {

    int[][] dirs = {{1,0}, {-1,0}, {0,1}, {0,-1}};

    public int longestIncreasingPath(int[][] matrix) {
        int[][] dp = new int[matrix.length][matrix[0].length];
        for(int i = 0; i < dp.length; i++){
            for(int j = 0; j < dp[0].length; j++){
                dp[i][j] = -1;
            }
        }

        int result = 0;
        for(int i = 0; i < dp.length; i++){
            for(int j = 0; j < dp[0].length; j++){
                result = Math.max(result, dfs(dp, matrix, i, j, -1));
            }
        }
        
        return result;
    }

    public int dfs(int[][] dp, int[][] matrix, int i, int j, int prev){
        if(i < 0 || j < 0 || i >= matrix.length || j >= matrix[0].length || matrix[i][j] <= prev){
            return 0;
        }

        if(dp[i][j] != -1){
            return dp[i][j];
        }
        int result = 1;

        for(int[] dir : dirs){
            result = Math.max(result, 1 + dfs(dp, matrix, i + dir[0], j + dir[1], matrix[i][j]));
        }
        dp[i][j] = result;
        return result;
    }

}
