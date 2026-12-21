class Solution {
    public final int[][] dirs = {{0,1}, {1,0}, {-1,0}, {0,-1}};
    public final int inf = Integer.MAX_VALUE;
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> que = new LinkedList<>();

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 0){
                    que.offer(new int[]{i, j});
                }
            }
        }

        while(!que.isEmpty()){
            int size = que.size();
            for(int i = 0; i < size; i++){
                int[] cord = que.poll();
                int r = cord[0];
                int c = cord[1];
                for(int[] dir : dirs){
                    int row = r + dir[0];
                    int col = c + dir[1];

                    if(row < 0 || col < 0 || row >= grid.length || col >= grid[0].length || grid[row][col] != inf){
                        continue;
                    }

                    grid[row][col] = grid[r][c] + 1;
                    que.offer(new int[]{row, col});
                }
            }
        }

    }
}
