class Solution {
    public final int[][] dirs = {{1,0}, {0,1}, {-1,0}, {0,-1}};
    public int uniquePaths(int m, int n) {
        int[][] matrix = new int[m][n];
        matrix[0][0] = 1;
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[0].length; j++){
                for(int[] dir : dirs){
                    matrix[i][j] += getPath(matrix, i + dir[0], j + dir[1]);
                }
            }
        }

        return matrix[m-1][n-1];
    }

    public int getPath(int[][] matrix, int row, int col){
        if(row < 0 || col < 0 || row >= matrix.length || col >= matrix[0].length){
            return 0;
        }
        return matrix[row][col];
    }
}
