class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] topK = new int[k];
        Map<Integer, Integer> freq = new HashMap<>();
        for(int num : nums){
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b) -> b[1] - a[1]);

        for(Map.Entry<Integer, Integer> entry : freq.entrySet()){
            maxHeap.offer(new int[]{entry.getKey(), entry.getValue()});
        }
        for(int i = 0; i < k; i++){
            topK[i] = maxHeap.poll()[0];
        }
        return topK;
    }
}
