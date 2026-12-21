class KthLargest {
    private PriorityQueue<Integer> q;
    private int k;
    public KthLargest(int k, int[] nums) {
        this.q = new PriorityQueue<>((a,b) -> (a - b));
        this.k = k;
        for(int num : nums){
            q.offer(num);
        }
        while(q.size() > k){
            q.poll();
        }
    }
    
    public int add(int val) {
        q.offer(val);
        if(q.size() > k){
            q.poll();
        }

        return q.peek();
    }
}
