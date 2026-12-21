class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b) -> (b-a));

        for(int stone : stones){
            maxHeap.offer(stone);
        }

        while(maxHeap.size() > 1){
            int one = maxHeap.poll();
            int two = maxHeap.poll();

            if(one - two != 0){
                maxHeap.offer(one - two);
            }
        }

        return maxHeap.size() != 0 ? maxHeap.peek() : 0;
    }
}
