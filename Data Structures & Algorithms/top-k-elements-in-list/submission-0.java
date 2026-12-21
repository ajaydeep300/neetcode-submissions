class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> hash = new HashMap<>();
        for(int i : nums){
            hash.put(i,hash.getOrDefault(i,0)+1);
        }
        int[] ret = new int[k];
        PriorityQueue<int[]> maxheap = new PriorityQueue<>((a,b) -> b[0] - a[0]);
        for(Map.Entry<Integer,Integer> x : hash.entrySet()){
            maxheap.add(new int[]{x.getValue(),x.getKey()});
        }
        int[] res = new int[k];
        for(int i = 0; i < k; i++){
            res[i] = maxheap.poll()[1];
        }

        return res;
    }
}
