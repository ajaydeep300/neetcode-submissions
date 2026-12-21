class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i = 0; i < board.length; i++){
            Set<Character> row = new HashSet<>();
            Set<Character> col = new HashSet<>();
            Set<Character> subgrid = new HashSet<>();

            for(int j = 0; j < board[0].length; j++){
                if(board[i][j] != '.' && row.contains(board[i][j])){
                    return false;
                }
                if(board[j][i] != '.' && col.contains(board[j][i])){
                    return false;
                }

                int subrow = 3 * (i/3) + (j/3);
                int subcol = 3 * (i%3) + (j%3);

                if(board[subrow][subcol] != '.' && subgrid.contains(board[subrow][subcol])){
                    return false;
                }

                row.add(board[i][j]);
                col.add(board[j][i]);
                subgrid.add(board[subrow][subcol]);
            }       
        }

        return true;

    }
}
