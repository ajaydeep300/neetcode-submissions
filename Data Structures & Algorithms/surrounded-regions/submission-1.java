class Solution {
    public void solve(char[][] board) {
        for(int i = 0; i < board.length; i++){
            dfs(board, i, 0);
            dfs(board, i, board[0].length - 1);
        }

        for(int j = 0; j < board[0].length; j++){
            dfs(board, 0, j);
            dfs(board, board.length - 1, j);
        }

        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                if(board[i][j] == 'O'){
                    board[i][j] = 'X';
                }
                if(board[i][j] == '!'){
                    board[i][j] = 'O';
                }
            }
        }
    }

    public final int[][] dirs = {{0,1}, {1,0}, {-1,0}, {0,-1}};

    public void dfs(char[][] board, int i, int j){

        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length || board[i][j] != 'O'){
            return;
        }

        board[i][j] = '!';

        for(int[] dir : dirs){
            dfs(board, dir[0] + i, dir[1] + j);
        }
    }
}
