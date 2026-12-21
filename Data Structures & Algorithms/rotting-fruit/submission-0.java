class Solution {
    public final int[][] dirs = {{1,0}, {0,1}, {-1,0}, {0,-1}};
    public int orangesRotting(int[][] grid) {
        Queue<int[]> rottenIndex = new LinkedList<>();
        int total = 0;
        int rotten = 0;
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] != 0){
                    total++;
                    if(grid[i][j] == 2){
                        rottenIndex.offer(new int[] {i,j});
                        rotten++;
                    }
                }
            }
        }

        if(total == rotten){
            return 0;
        }
        int time = 0;

        while(!rottenIndex.isEmpty()){
            int size = rottenIndex.size();
            for(int i = 0; i < size; i++){
                int[] point = rottenIndex.poll();
                int r = point[0];
                int c = point[1];
                for(int[] dir : dirs){
                    int row = r + dir[0];
                    int col = c + dir[1];
                    if(row < 0 || col < 0 || row >= grid.length || col >= grid[0].length || grid[row][col] == 0 || grid[row][col] == 2){
                        continue;
                    }
                    grid[row][col] = 2;
                    rotten++;
                    rottenIndex.offer(new int[] {row, col});
                }
            }
            time++;
        }

        if(rotten == total){
            return time - 1;
        }
        return -1;
    }
}
