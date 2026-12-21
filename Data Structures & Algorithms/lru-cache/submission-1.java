class Node{
    int key;
    int val;
    Node next;
    Node prev;

    public Node(int key, int val){
        this.key = key;
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}
class LRUCache {

    int cap;
    Map<Integer, Node> cache;
    Node left;
    Node right;
    public LRUCache(int capacity) {
        this.cap = capacity;
        cache = new HashMap<>();
        left = new Node(0,0);
        right = new Node(0,0);
        left.next = this.right;
        right.prev = this.left;
    }

    public void remove(Node cur){
        Node previous = cur.prev;
        Node nextNode = cur.next;
        previous.next = nextNode;
        nextNode.prev = previous;
    }

    public void insert(Node cur){
        Node previous = right.prev;
        previous.next = cur;
        cur.prev = previous;
        cur.next = right;
        right.prev = cur;

    }
    
    public int get(int key) {
        if(cache.containsKey(key)){
            Node cur = cache.get(key);
            remove(cur);
            insert(cur);
            return cur.val;
        }

        return -1;
    }
    
    public void put(int key, int value) {
        if(cache.containsKey(key)){
            Node cur = cache.get(key);
            remove(cur);
        }
        Node newNode = new Node(key,value);
        cache.put(key, newNode);
        insert(newNode);

        if(cache.size() > cap){
            Node lru = this.left.next;
            remove(lru);
            cache.remove(lru.key);
        }
    }
}

