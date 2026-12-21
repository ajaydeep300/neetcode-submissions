class Solution {
    public int findKthLargest(int[] nums, int k) {
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>((a,b) -> (a-b));

        for(int num : nums){
            minHeap.offer(num);

            if(minHeap.size() > k){
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }
}
