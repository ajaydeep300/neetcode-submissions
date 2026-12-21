class Solution {
    public boolean isValidSudoku(char[][] board) {

        for(int i = 0 ; i < board.length; i++){
            Set<Character> rowCheck = new HashSet<>();
            Set<Character> colCheck = new HashSet<>();
            Set<Character> gridCheck = new HashSet<>();
            for(int j = 0 ; j < board[0].length; j++){
                if(board[i][j] != '.' && rowCheck.contains(board[i][j])){
                    return false;
                }
                if(board[j][i] != '.' && colCheck.contains(board[j][i])){
                    return false;
                }
                int subRow = 3 * (i / 3) + (j / 3);
                int subCol = 3 * (i % 3) + (j % 3);

                if(board[subRow][subCol] != '.' && gridCheck.contains(board[subRow][subCol])){
                    return false;
                } 

                rowCheck.add(board[i][j]);
                colCheck.add(board[j][i]);
                gridCheck.add(board[subRow][subCol]);
            }
        }
        return true;
    }
}
