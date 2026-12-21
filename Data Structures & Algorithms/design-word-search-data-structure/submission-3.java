class Trie{
    Map<Character, Trie> children;
    boolean end;

    public Trie(){
        this.children = new HashMap<>();
        this.end = false;
    }
}

class WordDictionary {
    
    Trie root;

    public WordDictionary() {
        this.root = new Trie();
    }

    public void addWord(String word) {
        Trie cur = root;
        for(char c : word.toCharArray()){
            cur.children.putIfAbsent(c, new Trie());
            cur = cur.children.get(c);
        }

        cur.end = true;
    }

    public boolean search(String word) {
        return dfs(root, word, 0);
    }

    public boolean dfs(Trie root, String word, int index){
        Trie cur = root;

        for(int i = index; i < word.length(); i++){
            char c = word.charAt(i);
            if( c != '.'){
                if(!cur.children.containsKey(c)){
                    return false;
                }
                cur = cur.children.get(c);
            }
            else{
                for(Map.Entry<Character, Trie> entry : cur.children.entrySet()){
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
