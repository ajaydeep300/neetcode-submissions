class TrieNode{
    Map<Character, TrieNode> children;
    boolean end;

    public TrieNode(){
        children = new HashMap<>();
        end = false;
    }
}
class WordDictionary {

    TrieNode root;
    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode cur  = root;
        for(char c : word.toCharArray()){
            cur.children.putIfAbsent(c, new TrieNode());
            cur = cur.children.get(c);
        }

        cur.end = true;
    }

    public boolean search(String word) {
        return dfs(root, word, 0);
    }

    public boolean dfs(TrieNode root, String word, int index){
        TrieNode cur = root;

        for(int i = index; i < word.length(); i++){
            char c = word.charAt(i);
            if(c != '.'){
                if(!cur.children.containsKey(c)){
                    return false;
                }
                cur = cur.children.get(c);
            }
            else{

                for(Map.Entry<Character, TrieNode> entry : cur.children.entrySet()){
                    if(dfs(entry.getValue(), word, i + 1)){
                        return true;
                    }
                }

                return false;
            }
        }

        return cur.end;
    }
}
