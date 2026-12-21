class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> hash = new HashMap<>();
        for(int num : nums){
            hash.put(num, hash.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b) -> b[1] - a[1]);
        for(Map.Entry<Integer, Integer> entry : hash.entrySet()){
            maxHeap.add(new int[] {entry.getKey(), entry.getValue()});
        }
        int[] topK = new int[k];
        for(int i = 0 ; i < k ; i++){
            topK[i] = maxHeap.poll()[0];
        }

        return topK;
    
    }
}

