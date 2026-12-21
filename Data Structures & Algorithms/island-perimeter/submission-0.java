class Solution {
    public int islandPerimeter(int[][] grid) {

        int ret = 0;
        
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 1){
                    ret = dfs(i,j,grid);
                }
            }
        }

        return ret;
    }


    public int dfs(int i, int j, int[][] grid){

        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] == 0){
            return 1;
        }
        if(grid[i][j] == 2){
            return 0;
        }

        grid[i][j] = 2;

        return dfs(i+1,j,grid) + dfs(i-1,j,grid) + dfs(i, j+1, grid) + dfs(i, j-1, grid);
    }
}