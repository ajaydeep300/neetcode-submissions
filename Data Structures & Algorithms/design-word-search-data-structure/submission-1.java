class TrieNode{
    Map<Character, TrieNode> children;
    boolean wordEnd;

    public TrieNode(){
        children = new HashMap<>();
        wordEnd = false;
    }
}
class WordDictionary {

    TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode cur = root;
        for(char c : word.toCharArray()){
            cur.children.putIfAbsent(c, new TrieNode());
            cur = cur.children.get(c);
        }
        cur.wordEnd = true;
    }

    public boolean search(String word) {
        return dfs(root, word, 0);
    }

    public boolean dfs(TrieNode root, String word, int index){
        TrieNode cur = root;
        for(int i = index; i < word.length(); i++){
            char c = word.charAt(i);
            if(c == '.'){
                for(Map.Entry<Character, TrieNode> entry : cur.children.entrySet()){
                    if(dfs(entry.getValue(), word, i + 1)){
                        return true;
                    }
                }
                return false;
            }
            else{
                if(!cur.children.containsKey(c)){
                    return false;
                }
                cur = cur.children.get(c);
            }
        }
        return cur.wordEnd;
    }
}
