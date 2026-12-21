class Solution {
    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        List<List<String>> ret = new ArrayList<>();
        for(int i = 0;i < n; i++){
            for(int j = 0; j < n; j++){
                board[i][j] = '.';
            }
        }
        backtrack(ret, board, n, 0);

        return ret;
    }


    public void backtrack(List<List<String>> ret, char[][] board, int n, int row){
        if(row == board.length){
            List<String> list = new ArrayList<>();
            for(int i = 0; i < board.length; i++){
                list.add(new String(board[i]));
            }

            ret.add(new ArrayList<>(list));
            return;
        }

        for(int col = 0; col < board[0].length; col++){
            if(isSafe(board, row, col)){
                board[row][col] = 'Q';
                backtrack(ret, board, n, row + 1);
                board[row][col] = '.';
            }
        }
    }

    public boolean isSafe(char[][] board, int row, int col){
        //vertical check(column has a queen or not)
        for(int i = row - 1; i >= 0 ; i--){
            if(board[i][col] == 'Q'){
                return false;
            }
        }
        //diagonal check (negative)
        for(int i = row - 1 , j = col - 1; i >= 0 && j >= 0; i--, j--){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        //diagonal check (positive)
        
        for(int i = row - 1 , j = col + 1; i >= 0  && j < board[0].length; i--, j++){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        return true;

    }
}
