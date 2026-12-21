class KthLargest {
    PriorityQueue<Integer> heap = new PriorityQueue<>((a,b) -> (a - b));
    int K; 
    public KthLargest(int k, int[] nums) {
        K = k;
        for(int num : nums){
            add(num);
        }
    }
    
    public int add(int val) {
        heap.offer(val);
        if(heap.size() > K){
            heap.poll();
        }

        return heap.peek();
    }
}
