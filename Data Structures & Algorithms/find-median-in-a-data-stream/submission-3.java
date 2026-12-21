class MedianFinder {
    private PriorityQueue<Integer> leftMaxHeap;
    private PriorityQueue<Integer> rightMinHeap;

    public MedianFinder() {
        leftMaxHeap = new PriorityQueue<>((a,b) -> (b - a));
        rightMinHeap = new PriorityQueue<>((a,b) -> (a - b));
    }
    
    public void addNum(int num) {
        leftMaxHeap.offer(num);
         
        rightMinHeap.offer(leftMaxHeap.poll());

        if(rightMinHeap.size() > leftMaxHeap.size()){
            leftMaxHeap.offer(rightMinHeap.poll());
        }
    }
    
    public double findMedian() {
        if(leftMaxHeap.size() == rightMinHeap.size()){
            return (double) ((leftMaxHeap.peek() + rightMinHeap.peek()) / 2.0);
        }

        else{
            return leftMaxHeap.peek();
        }
    }
}
