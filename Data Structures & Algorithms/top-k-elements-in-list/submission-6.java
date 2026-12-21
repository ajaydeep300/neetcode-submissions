class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for(int num : nums){
            freqMap.put(num, freqMap.getOrDefault(num ,0) + 1);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[0] - b[0]);

        for(Map.Entry<Integer, Integer> entry : freqMap.entrySet()){
            pq.offer(new int[] {entry.getValue(), entry.getKey()});

            if(pq.size() > k){
                pq.poll();
            }
        }

        int[] result = new int[k];
        int i = 0;
        for(int[] val : pq){
            result[i++] = val[1];
        }

        return result;
    }
}
