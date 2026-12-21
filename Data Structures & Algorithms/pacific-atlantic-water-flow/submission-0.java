class Solution {
    private int[][] dir = {{1,0},{0,1},{-1,0},{0,-1}};
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        boolean[][] pac = new boolean[heights.length][heights[0].length];
        boolean[][] atl = new boolean[heights.length][heights[0].length];

        for(int i = 0; i < heights.length; i++){
            dfs(i,0,pac,heights);
            dfs(i,heights[0].length - 1, atl, heights);
        }

        for(int j  = 0; j < heights[0].length; j++){
            dfs(0,j,pac,heights);
            dfs(heights.length - 1,j,atl,heights);
        }

        List<List<Integer>> ret = new ArrayList<>();

        for(int i = 0; i < heights.length; i++){
            for(int j = 0; j < heights[0].length; j++){
                if(pac[i][j] && atl[i][j]){
                    ret.add(Arrays.asList(i,j));
                }
            }
        }
        return ret;
    }

    public void dfs(int i, int j, boolean[][] check, int[][] heights){
        check[i][j] = true;
        for(int[] d : dir){
            int row = i + d[0];
            int col = j + d[1];
            if(row >= 0 && col >= 0 && row < heights.length && col < heights[0].length && !check[row][col] && heights[row][col] >= heights[i][j]){
                dfs(row,col,check,heights);
            }
        }
    }
}
