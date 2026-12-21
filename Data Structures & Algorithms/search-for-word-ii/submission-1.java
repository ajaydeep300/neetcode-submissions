class TrieNode{
    Map<Character, TrieNode> children;
    boolean wordEnd;

    public TrieNode(){
        children = new HashMap<>();
        wordEnd = false;
    }
}
class Solution {
    TrieNode root;
    Set<String> result;

    public List<String> findWords(char[][] board, String[] words) {
        result = new HashSet<>();
        root = new TrieNode();

        for(String word : words){
            insert(word);
        }

        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                dfs(board, i , j, "", root);
            }
        }

        return new ArrayList<>(result);
    }

    public void insert(String word){
        TrieNode cur = root;
        for(char c : word.toCharArray()){
            cur.children.putIfAbsent(c, new TrieNode());
            cur = cur.children.get(c);
        }

        cur.wordEnd = true;
    }

    public void dfs(char[][] board, int i, int j, String word, TrieNode root){
        TrieNode cur = root;
        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length || !cur.children.containsKey(board[i][j]) || board[i][j] == '!'){
            return;
        }
        char c = board[i][j];
        board[i][j] = '!';
        word += c;
        cur= cur.children.get(c);

        if(cur.wordEnd){
            result.add(word);
        }

        dfs(board, i + 1, j, word, cur);
        dfs(board, i - 1, j , word, cur);
        dfs(board, i, j + 1, word, cur);
        dfs(board, i , j - 1, word, cur);

        board[i][j] = c;

    }
}
