class Trie{
    Map<Character, Trie> children;
    boolean end;

    public Trie(){
        this.children = new HashMap<>();
        this.end = false;
    }
}
class PrefixTree {
    Trie root;
    public PrefixTree() {
         root = new Trie();
    }

    public void insert(String word) {
        Trie cur = root;
        for(char c : word.toCharArray()){
            cur.children.putIfAbsent(c, new Trie());
            cur = cur.children.get(c);
        }
        cur.end = true;
    }

    public boolean search(String word) {
        Trie cur = root;
        for(char c : word.toCharArray()){
            if(!cur.children.containsKey(c)){
                return false;
            }
            cur = cur.children.get(c);
        }
        return cur.end;
    }

    public boolean startsWith(String prefix) {
        Trie cur = root;
        for(char c : prefix.toCharArray()){
            if(!cur.children.containsKey(c)){
                return false;
            }
            cur = cur.children.get(c);
        }
        return true;
    }
}
