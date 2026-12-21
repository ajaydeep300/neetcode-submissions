class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i = 0; i < board.length; i++){
            Set<Character> rowchk = new HashSet<>();
            Set<Character> colchk = new HashSet<>();
            Set<Character> subgridchk = new HashSet<>();
            for(int j = 0; j < board[0].length; j++){
                if(board[i][j] != '.' && rowchk.contains(board[i][j])){
                    return false;
                }
                if(board[j][i] != '.' && colchk.contains(board[j][i])){
                    return false;
                }

                int subrow = 3 * (i / 3) + (j / 3);
                int subcol = 3 * (i % 3) + (j % 3);

                if(board[subrow][subcol] != '.'  && subgridchk.contains(board[subrow][subcol])){
                    return false;
                }
                 rowchk.add(board[i][j]);
                 colchk.add(board[j][i]);
                 subgridchk.add(board[subrow][subcol]);
            }
        }

        return true;
    }
}
