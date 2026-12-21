class Node{
    int val;
    Node next;
    int min;

    public Node(int val, Node next, int min){
        this.val = val;
        this.next = next;
        this.min = min;
    }
}
class MinStack {
    Node head;
    public MinStack() {
        head = null;
    }
    
    public void push(int val) {
        if(head == null){
            head = new Node(val, null, val);
        }
        else{
            head = new Node(val, head, Math.min(val, head.min));
        }
    }
    
    public void pop() {
        head = head.next;
    }
    
    public int top() {
        return head.val;
    }
    
    public int getMin() {
        return head.min;
        
    }
}
