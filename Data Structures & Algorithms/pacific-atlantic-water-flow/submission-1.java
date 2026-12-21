class Solution {
    public final int[][] dirs = {{1,0}, {0,1}, {0,-1}, {-1,0}};
    boolean[][] pac;
    boolean[][] atl;
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();
        pac = new boolean[heights.length][heights[0].length];
        atl = new boolean[heights.length][heights[0].length];

        for(int i = 0 ; i < heights.length; i++){
            dfs(pac, i, 0, heights[i][0], heights);
            dfs(atl,i,heights[0].length - 1, heights[i][heights[0].length - 1], heights);
        }

        for(int j = 0; j < heights[0].length; j++){
            dfs(pac, 0, j, heights[0][j], heights);
            dfs(atl,heights.length - 1 , j, heights[heights.length - 1][j], heights);
        }

        for(int i = 0; i < heights.length; i++){
            for(int j = 0; j < heights[0].length; j++){
                if(pac[i][j] && atl[i][j]){
                    result.add(Arrays.asList(i,j));
                }
            }
        }

        return result;


    }

    public void dfs(boolean[][] visit,int i, int j, int height, int[][] heights){
        if(i < 0 || j < 0 || i >= visit.length || j >= visit[0].length || visit[i][j] || height > heights[i][j]){
            return;
        }
        visit[i][j] = true;

        for(int[] dir : dirs){
            int nr = i + dir[0];
            int nc = j + dir[1];
            dfs(visit, nr, nc, heights[i][j], heights);
        }
    }
}
