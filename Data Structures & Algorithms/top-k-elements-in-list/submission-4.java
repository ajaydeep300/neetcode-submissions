class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<int[]> que = new PriorityQueue<>((a,b) -> a[1] - b[1]);
        Map<Integer, Integer> hash = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            hash.put(nums[i], hash.getOrDefault(nums[i], 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry : hash.entrySet()){
            int[] val = new int[] {entry.getKey(), entry.getValue()};
            que.offer(val);

            if(que.size() > k){
                que.poll();
            }
        }

        int[] result = new int[k];
        for(int i = 0; i < k; i++){
            result[i] = que.poll()[0];
        }

        return result;

    }
}
 

 