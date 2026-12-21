class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> map = new HashMap<>();

        for(char c: tasks){
            map.put(c, map.getOrDefault(c,0) + 1);
        }
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b) -> (b - a));
        Queue<int[]> waiting = new LinkedList<>();
        // [freq , time at which it will be available]

        maxHeap.addAll(map.values());
        int time = 0;

        while(!maxHeap.isEmpty() || !waiting.isEmpty()){
            time++;

            if(!maxHeap.isEmpty()){
                int freq = maxHeap.poll() - 1;
                if(freq != 0){
                    waiting.offer(new int[] {freq, time + n});
                }
            }
            if(!waiting.isEmpty()){
                if(waiting.peek()[1] == time){
                    maxHeap.offer(waiting.poll()[0]);
                }
            }
        }

        return time;
    }
}
