class Solution {
    public int orangesRotting(int[][] grid) {
        int time = 0;
        int total = 0;
        int rotten = 0;
        Queue<int[]> positions= new LinkedList<>();
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] != 0){
                    if(grid[i][j] == 2){
                        rotten++;
                        positions.offer(new int[] {i,j});
                    }
                    total++;
                }
            }
        }

        if(rotten == total){
            return 0;
        }

        int[][] dirs = new int[][]{{0,1}, {1,0}, {-1,0}, {0,-1}};

        while(!positions.isEmpty()){
            int size = positions.size();
            for(int i = 0; i < size; i++){
                int[] pos = positions.poll();
                int r = pos[0];
                int c = pos[1];
                for(int[] dir : dirs){
                    int row = r + dir[0];
                    int col = c + dir[1];

                    if( row < 0 || col < 0 || row >= grid.length || col >= grid[0].length || grid[row][col] != 1){
                        continue;
                    }

                    grid[row][col] = 2;
                    rotten++;
                    positions.offer(new int[]{row, col});
                }
            }
            time++;
        }



        return rotten != total ? -1 : time - 1;
    }
}
