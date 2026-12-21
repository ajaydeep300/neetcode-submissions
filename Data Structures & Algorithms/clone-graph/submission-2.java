/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/
/*

            1------2
            |      |
            |      |
            |      |
            4------3
create an adjacency list that maps node.val to copy(node)
use recursion to revisit the nodes that have been added before




*/

class Solution {
    Map<Integer, Node> adjacency;
    public Node cloneGraph(Node node) {
        adjacency = new HashMap<>();
        return dfs(node);
    }

    public Node dfs(Node node){
        if(node == null){
            return null;
        }
        if(adjacency.containsKey(node.val)){
            return adjacency.get(node.val);
        }
        Node copy = new Node(node.val, new ArrayList<>());
        adjacency.put(node.val, copy);

        for(Node n : node.neighbors){
            copy.neighbors.add(dfs(n));
        }

        return copy;
    }
}