class Solution {
    public int orangesRotting(int[][] grid) {
        int min = 0;
        int total = 0;
        int rotten = 0;
        int r = grid.length;
        int c = grid[0].length;
        Queue<int[]> que = new LinkedList<>();
        final int[][] dirs = new int[][]{{0,1}, {1,0}, {0,-1}, {-1,0}};

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 2){
                    que.offer(new int[] {i,j});
                    total++;
                    rotten++;
                }
                if(grid[i][j] == 1){
                    total++;
                }
            }
        }

        if(rotten == total){
            return 0;
        }

        while(!que.isEmpty()){
            int size = que.size();
            min++;
            for(int i = 0; i < size; i++){
                int[] cord = que.poll();
                for(int[] dir : dirs){
                    int row = cord[0] + dir[0];
                    int col = cord[1] + dir[1];

                    if(row < 0 || col < 0 || row >= r || col >= c || grid[row][col] != 1){
                        continue;
                    }

                    grid[row][col] = 2;
                    rotten++;
                    que.offer(new int[] {row, col});
                }
            }
        }

        if(rotten != total){
            return -1;
        }

        return min - 1;
    }
}
