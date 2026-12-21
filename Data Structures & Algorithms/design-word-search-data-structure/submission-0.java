public class TrieNode{
    TrieNode[] children;
    boolean endWord;

    public TrieNode(){
        children = new TrieNode[26];
        endWord = false;
    }

}

class WordDictionary {

    private TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode cur = root;
        for(char c : word.toCharArray()){
            if(cur.children[c - 'a'] == null){
                cur.children[c - 'a'] = new TrieNode();
            }
            cur = cur.children[c - 'a'];
        }
        cur.endWord = true;
    }

    public boolean search(String word) {
        return dfs(word,0,root);
    }

    public boolean dfs(String word, int ind, TrieNode root){
        TrieNode cur = root;
        for(int i = ind; i < word.length(); i++){
            char c = word.charAt(i);
            if(c == '.'){
                for(TrieNode child : cur.children){
                    if(child != null && dfs(word, i + 1, child)){
                        return true;
                    }
                }
                return false;
            }else{
                if(cur.children[c - 'a'] == null){
                    return false;
                }
                cur = cur.children[c - 'a'];
            }
        }

        return cur.endWord;
    }


}
