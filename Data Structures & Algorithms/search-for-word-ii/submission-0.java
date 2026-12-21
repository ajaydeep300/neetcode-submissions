public class TrieNode{
    Map<Character, TrieNode> children;
    boolean end;

    public TrieNode(){
        children = new HashMap<>();
        end = false;
    }
}
class Solution {
    TrieNode root;
    Set<String> ret;
    public List<String> findWords(char[][] board, String[] words) {
        root = new TrieNode();
        ret = new HashSet<>();
        for(String word : words){
            add(word);
        }

        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                dfs(board,"",i,j,root);
            }
        }

    return new ArrayList<>(ret);
    }
    public void add( String word){
        TrieNode cur = root;
        for(char c : word.toCharArray()){
            cur.children.putIfAbsent(c, new TrieNode());
            cur = cur.children.get(c);
        }
        cur.end = true;
    }

    public void dfs(char[][] board, String word, int i, int j, TrieNode root){
        TrieNode cur = root;
        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length || !cur.children.containsKey(board[i][j]) || board[i][j] == '!'){
            return;
        }
        char c = board[i][j];
        board[i][j] = '!';
        word += c;
        cur = cur.children.get(c);
        if(cur.end){
            ret.add(word);
        }
        dfs(board, word, i + 1, j, cur);
        dfs(board, word, i - 1, j, cur);
        dfs(board, word, i, j + 1, cur);
        dfs(board, word, i, j - 1, cur);

        board[i][j] = c;
    }
}
