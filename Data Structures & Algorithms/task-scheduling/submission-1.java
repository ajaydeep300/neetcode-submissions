class Solution {
    public int leastInterval(char[] tasks, int n) {
        PriorityQueue<Integer> maxheap = new PriorityQueue<>((a,b) -> (b - a));
        Map<Character, Integer> freq = new HashMap<>();

        for(char c : tasks){
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        maxheap.addAll(freq.values());

        Queue<int[]> que = new LinkedList<>();
        int time = 0;

        while(!maxheap.isEmpty() || !que.isEmpty()){
            time++;
            if(!maxheap.isEmpty()){
                int taskfreq = maxheap.poll() - 1;
                if(taskfreq > 0){
                    que.offer(new int[] {taskfreq, time + n});
                }
            }

            if(!que.isEmpty()){
                if(que.peek()[1] == time){
                    maxheap.offer(que.poll()[0]);
                }
            }
        }

        return time;

    }
}
