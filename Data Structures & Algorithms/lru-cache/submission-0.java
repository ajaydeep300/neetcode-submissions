class Node{
    int key;
    int val;

    public Node(int key, int val){
        this.key = key;
        this.val = val;
    }
}
class LRUCache {

    Map<Integer, Node> cache;
    LinkedList<Node> lruList;
    int capacity;
    public LRUCache(int capacity) {
        cache = new HashMap<>();
        this.capacity = capacity;
        lruList = new LinkedList<>();
    }
    
    public int get(int key) {
        if(cache.containsKey(key)){
            Node n = cache.get(key);
            lruList.remove(n);
            lruList.addFirst(n);
            return n.val;
        }

        return -1;
        
    }
    
    public void put(int key, int value) {
        if(cache.containsKey(key)){
            Node n = cache.get(key);
            lruList.remove(n);
            n.val = value;
            lruList.addFirst(n);
        }
        else{
            if(cache.size() >= capacity){
                Node last = lruList.removeLast();
                cache.remove(last.key);
            }
            Node add = new Node(key, value);
            cache.put(key, add);
            lruList.addFirst(add);

        }
    }
}
