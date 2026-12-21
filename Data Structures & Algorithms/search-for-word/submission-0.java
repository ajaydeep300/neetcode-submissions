class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                if(dfs(board,word,i,j,0)){
                        return true;
                }
            }
        }
        return false;
    }

    public boolean dfs(char[][] board, String word, int i , int j, int k){
        if(word.length() == k){
            return true;
        }
        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length || word.charAt(k) != board[i][j] || board[i][j] == '!'){
            return false;
        }
        char c = board[i][j];
        board[i][j] = '!';
        k++;
        boolean ret = dfs(board,word,i+1,j,k) || dfs(board,word,i-1,j,k) || dfs(board,word,i,j+1,k) || dfs(board,word,i,j-1,k);
        board[i][j] = c;
        return ret;

    }
}
