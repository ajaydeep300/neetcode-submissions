class Solution {
    public int lastStoneWeight(int[] stones) {
        if(stones.length == 0){
            return 0;
        }
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b) -> (b - a));
        for(int num : stones){
            maxHeap.offer(num);
        }

        while(maxHeap.size() > 1){
            int one = maxHeap.poll();
            int two = maxHeap.poll();

            if(one == two){
                continue;
            }
            else{
                maxHeap.offer(one - two);
            }
        }

        return maxHeap.size() == 0 ? 0 : maxHeap.poll();
    }
}
