class Trie{
    Map<Character, Trie> children;
    boolean end;

    public Trie(){
        this.children = new HashMap<>();
        this.end = false;
    }
}
class Solution {
    Trie root;
    Set<String> result;

    public List<String> findWords(char[][] board, String[] words) {
        root = new Trie();
        result = new HashSet<>();

        for(String word : words){
            insert(word);
        }

        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                dfs(board, i, j, "", root);
            }
        }

        return new ArrayList<>(result);

    }

    public void insert(String word){
        Trie cur = root;

        for(char c : word.toCharArray()){
            cur.children.putIfAbsent(c, new Trie());
            cur = cur.children.get(c);
        }

        cur.end = true;
    }

    public void dfs(char[][] board, int i , int j, String sb, Trie root){
        Trie cur = root;

        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length || !cur.children.containsKey(board[i][j]) || board[i][j] == '.'){
            return;
        }

        char c = board[i][j];
        board[i][j] = '.';
        sb += c;
        cur = cur.children.get(c);

        if(cur.end){
            result.add(sb);
        }

        dfs(board, i + 1, j , sb, cur);
        dfs(board, i - 1, j , sb, cur);
        dfs(board, i, j + 1, sb, cur);
        dfs(board, i, j - 1, sb, cur);

        board[i][j] = c;
    }
}
